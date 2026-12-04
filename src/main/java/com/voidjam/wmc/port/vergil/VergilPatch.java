package com.voidjam.wmc.port.vergil;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import com.hm.efn.entity.effect.BlastSummonedSwordEntity;
import com.hm.efn.entity.effect.HeavyRainSwordEntity;
import com.hm.efn.entity.effect.DamoclesSwordEntity;
import com.hm.efn.entity.effect.SummonedSwordEntity_In;
import com.hm.efn.entity.effect.SummonedSwordEntity_Out;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import com.hm.efn.client.sound.EFNSounds;
import yesman.epicfight.world.effect.EpicFightMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import com.hm.efn.registries.EFNMobEffectRegistry;
import com.hm.efn.gameasset.animations.EFNYamatoAnimations;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.Factions;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

/** Uses Nightfall's registered animations directly, including colliders and events.
 * AI selection/cadence belongs to WMC; this does not pretend a mob has a player skill container.
 */
public final class VergilPatch extends HumanoidMobPatch<VergilEntity> {
    private YamatoRepertoire.Move move, pendingEchoMove;
    private String previousNode = "Yamato_root";
    private int chainLength, ultimateCooldown, chargeReleaseTicks;
    private float lastTime = -1;
    private final Set<YamatoRepertoire.Event> fired = new HashSet<>();
    // NPC tactical resource. Combo-node stamina deltas retain their native values.
    private float stamina = 20;

    private AnimationAccessor<? extends StaticAnimation> current;
    private AnimationAccessor<? extends StaticAnimation> pendingEcho;
    private int echoDelay, recoveryTicks, swordCooldown;
    private int lastSyncedTarget = -1;
    private boolean finishVoicePlayed;
    private int airPlanTicks, pendingGroundJump, defenseDecisionCooldown;

    public VergilPatch() { super(Factions.UNDEAD); }
    public String diagnosticMove() { return move == null ? "none" : move.id(); }
    @Override protected void initAnimator(Animator animator) {
        super.initAnimator(animator); commonAggresiveMobAnimatorInit(animator);
        animator.addLivingAnimation(LivingMotions.IDLE, EFNYamatoAnimations.YAMATO_IDLE);
        animator.addLivingAnimation(LivingMotions.WALK, EFNYamatoAnimations.YAMATO_WALK);
        animator.addLivingAnimation(LivingMotions.CHASE, EFNYamatoAnimations.YAMATO_RUN);
        animator.addLivingAnimation(LivingMotions.RUN, EFNYamatoAnimations.YAMATO_RUN);
        animator.addLivingAnimation(LivingMotions.JUMP, EFNYamatoAnimations.YAMATO_JUMP);
        animator.addLivingAnimation(LivingMotions.KNEEL, EFNYamatoAnimations.YAMATO_KNEEL);
        animator.addLivingAnimation(LivingMotions.SNEAK, EFNYamatoAnimations.YAMATO_SNEAK);
    }
    @Override public void updateMotion(boolean considerInaction) { commonAggressiveMobUpdateMotion(considerInaction); }
    @Override public void setAIAsInfantry(boolean ranged) { /* WMC's goal owns selection. */ }
    @Override public void setAIAsMounted(Entity riding) { /* This encounter has no mounted moves. */ }
    @Override public void modifyLivingMotionByCurrentItem(boolean tracking) { /* Fixed Yamato living motions above. */ }
    @Override public AttackResult tryHurt(DamageSource source, float amount) {
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(original,source,amount);
        // END NEUTRAL BOSS PROVOCATION

        if (tryParry(source, amount)) return AttackResult.missed(0);
        return super.tryHurt(source, amount);
    }
    public boolean tryParry(DamageSource source, float amount) {
        if (!(original.level() instanceof ServerLevel server)) return false;
        // Native protection's Forge listener consumes incoming attacks before
        // the player parry listener. Do not refresh it from our earlier mob entry.
        if (original.hasEffect(EFNMobEffectRegistry.INVINCIBILITY_EFFECT.get())) return false;
        Vec3 view = original.getViewVector(1);
        Vec3 position = source.getSourcePosition();
        Entity direct = source.getDirectEntity();
        Vec3 incoming = position != null ? position.subtract(original.position()).normalize()
            : direct instanceof LivingEntity ? direct.position().subtract(original.position()).normalize() : view;
        boolean blockable = !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && !source.is(DamageTypeTags.IS_FIRE);
        boolean ultimate = getAnimator().getPlayerFor(null).getRealAnimation().equals(com.hm.efn.gameasset.EFNAnimations.DMC5_V_JC);
        if (!original.abilities().parry(amount, getEntityState().getLevel(), ultimate, blockable,
                incoming.dot(view), !original.isEcho() && !original.isTransitioning()
                    && source.getEntity() != original && !(source.getEntity() instanceof VergilEntity))) return false;
        playSound(EFNSounds.PARRY.get(), 1, 1);
        original.addEffect(new MobEffectInstance(EFNMobEffectRegistry.INVINCIBILITY_EFFECT.get(), 30, 1, false, false, false));
        if (direct instanceof LivingEntity attacker) {
            attacker.removeEffect(EFNMobEffectRegistry.SIN_STUN_IMMUNITY.get());
            attacker.removeEffect(EpicFightMobEffects.STUN_IMMUNITY.get());
        }
        var minecraftServer = server.getServer();
        if (com.hm.efn.EFNCommonConfig.ENABLE_YAMATO_PARRY_TIMESLOWDOWN.get() && !minecraftServer.isDedicatedServer()) {
            original.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 11, 5, false, false, false));
            if (minecraftServer.getPlayerCount() <= 1) {
                int begin = com.hm.efn.EFNCommonConfig.YAMATO_PARRY_TIMESLOW_DELAY_BEGIN.get();
                int end = com.hm.efn.EFNCommonConfig.YAMATO_PARRY_TIMESLOW_DELAY_END.get();
                int rate = com.hm.efn.EFNCommonConfig.YAMATO_PARRY_TIMESLOW_AMPLIFIER.get();
                com.hm.efn.EFN.queueServerWork(begin, () -> com.hm.efn.event.TickChange.requestChange((float) rate));
                com.hm.efn.EFN.queueServerWork(end, () -> com.hm.efn.event.TickChange.requestChange(20F));
            }
        }
        server.sendParticles(ParticleTypes.END_ROD, original.getX(), original.getY() + 1.5, original.getZ(), 15, .3, .5, .3, .5);
        for (int i = 0; i < 12; ++i) {
            double angle = Math.toRadians(i * 30);
            server.sendParticles(ParticleTypes.WAX_OFF, original.getX() + Math.sin(angle) * 1.5,
                original.getY() + 1.5 + Math.cos(angle) * .3, original.getZ() + Math.cos(angle) * 1.5, 2, 0, 0, 0, 1);
        }
        return true;
    }
    public boolean requestStep(VergilAbilityState.Step direction) {
        float cost = com.hm.efn.gameasset.EFNSkills.YAMATO_DODGE.getConsumption();
        var animation = getAnimator().getPlayerFor(null).getRealAnimation().get();
        boolean ordinaryWindow = getEntityState().canUseSkill() && !original.isUsingItem() && !original.isPassenger();
        // YamatoPassive's SkillCastEvent override permits cancellation from an
        // ActionAnimation even when the ordinary skill window is locked.
        boolean allowed = VergilAbilityState.canStep(ordinaryWindow,
            animation instanceof yesman.epicfight.api.animation.types.ActionAnimation,
            animation instanceof yesman.epicfight.api.animation.types.DodgeAnimation);
        if (original.isTransitioning() || !allowed || stamina < cost) return false;
        if (!play(YamatoRepertoire.get("step_" + direction.name().toLowerCase(java.util.Locale.ROOT)))) return false;
        stamina -= cost; return true;
    }
    public boolean requestPhantomAscent(boolean backward) {
        if (original.isTransitioning() || getEntityState().inaction() || original.isUsingItem()
                || original.isPassenger() || original.isInWaterOrBubble() || original.isInLava()) return false;
        return play(YamatoRepertoire.get(backward ? "phantom_backward" : "phantom_forward"));
    }
    private YamatoRepertoire.Move prepareMobility(YamatoRepertoire.Move selected) {
        if (selected.id().startsWith("phantom_")) {
            if (!original.abilities().phantomAscent(original.onGround(), original.getDeltaMovement().y < 0,
                    !original.isTransitioning() && !original.isPassenger() && !getEntityState().inaction())) return null;
            original.launchPhantomAscent();
        } else if (selected.id().startsWith("step_")) {
            var requested = VergilAbilityState.Step.valueOf(selected.id().substring(5).toUpperCase(java.util.Locale.ROOT));
            var actual = original.abilities().step(requested, original.onGround());
            if (!original.onGround() && actual == VergilAbilityState.Step.U) {
                Vec3 velocity = original.getDeltaMovement();
                original.setDeltaMovement(velocity.x, 0, velocity.z);
            }
            // Vertical displacement and dodge immunity belong to Nightfall's clip.
            selected = YamatoRepertoire.get("step_" + actual.name().toLowerCase(java.util.Locale.ROOT));
            playSound(net.minecraft.sounds.SoundEvents.ENDERMAN_TELEPORT, 1, 1);
        }
        return selected;
    }
    @Override public AttackResult attack(EpicFightDamageSource source, Entity target, InteractionHand hand) {
        if (target instanceof VergilEntity) return AttackResult.missed(0);
        AttackResult result = super.attack(source, target, hand);
        if (result.resultType.dealtDamage() && move != null && move.id().equals("v20")
                && target instanceof LivingEntity victim) {
            summonIn(victim);
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 2));
        }
        // Native innate's hit listener: releasing Demon before Killer Bee hits
        // selects the bounce follow-up; it must never run on a miss.
        if (!original.isEcho() && result.resultType.dealtDamage() && move != null && move.id().equals("v16")
                && original.getRandom().nextBoolean()) {
            stamina = Math.min(20, stamina + 6);
            play(YamatoRepertoire.get("killerbee_hit"));
        }
        return result;
    }
    @Override protected void serverTick(LivingEvent.LivingTickEvent event) {
        super.serverTick(event);
        LivingEntity target = original.getTarget();
        int targetId = target == null ? -1 : target.getId();
        if (targetId != lastSyncedTarget) { setAttakTargetSync(target); lastSyncedTarget = targetId; }
        if (recoveryTicks > 0) --recoveryTicks;
        if (swordCooldown > 0) --swordCooldown;
        if (ultimateCooldown > 0) --ultimateCooldown;
        if (defenseDecisionCooldown > 0) --defenseDecisionCooldown;
        if (original.isEcho() && pendingGroundJump > 0 && --pendingGroundJump == 0) original.combatJump();
        if (!original.isEcho() && airPlanTicks > 0) {
            --airPlanTicks;
            if (!original.isTransitioning() && target != null && target.isAlive() && original.hasLineOfSight(target)
                    && !original.onGround() && original.getDeltaMovement().y <= 0 && current == null
                    && requestPhantomAscent(false)) airPlanTicks = 0;
        }
        if (current == null) stamina = Math.min(20, stamina + .1F);
        else stamina = Math.min(20, stamina + 20 * .04F / 20); // Native passive's combat regen.
        if (original.isEcho() && pendingEcho != null && --echoDelay <= 0) {
            var owner = ((VergilDoppelgangerEntity) original).owner();
            if (owner != null && owner.isAlive() && owner.phase() == 4 && original.getTarget() != null) {
                original.getNavigation().stop();
                var selected = prepareMobility(pendingEchoMove);
                if (selected != null) {
                    move = selected; current = YamatoNativeAnimations.resolve(selected);
                    fired.clear(); lastTime = -1;
                    playAnimationSynchronized(current, move.convert());
                }
            }
            pendingEcho = null;
        }
        if (current != null) {
            var player = getAnimator().getPlayerFor(current);
            if (!finishVoicePlayed && !original.isEcho() && player.getElapsedTime() >= .7F
                    && (current == EFNYamatoAnimations.YAMATO_NORMAL_AUTO3 || current == EFNYamatoAnimations.YAMATO_DIVORCE_AUTO3)) {
                voice(VergilSounds.VERGIL_FINISH.get()); finishVoicePlayed = true;
            }
            // Interrupts cancel unfired events. Check before dispatching to prevent ghost swords.
            if (!player.getRealAnimation().equals(current)) { clearSequence(); recoveryTicks = 12; return; }
            float now = player.getElapsedTime();
            if (tickMove(now)) return;
            if (player.isEnd()) {
                previousNode = move.id(); current = null;
                if (++chainLength >= 6) { previousNode = "Yamato_root"; chainLength = 0; recoveryTicks = 12; }
            }
        }
        // Observe an opponent's startup; requestStep applies the native ordinary
        // window plus YamatoPassive's ActionAnimation override. Frequency is AI tuning.
        if (!original.isEcho() && !original.isTransitioning() && target != null
                && target.isAlive() && original.hasLineOfSight(target) && original.distanceToSqr(target) < 16
                && defenseDecisionCooldown == 0) {
            var attacker = EpicFightCapabilities.getEntityPatch(target, yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch.class);
            if (attacker != null && attacker.getEntityState().getLevel() > 0 && attacker.getEntityState().getLevel() < 3) {
                defenseDecisionCooldown = 12;
                if (original.getRandom().nextInt(3) == 0) {
                    var directions = new VergilAbilityState.Step[] {VergilAbilityState.Step.B, VergilAbilityState.Step.L, VergilAbilityState.Step.R};
                    requestStep(directions[original.getRandom().nextInt(directions.length)]);
                }
            }
        }
    }
    public void chooseAttack(LivingEntity target) {
        if (original.isEcho() || original.isTransitioning() || current != null || recoveryTicks > 0) return;
        if (!original.hasLineOfSight(target)) { clearSequence(); return; }
        double distance = original.distanceToSqr(target);
        if (VergilEncounterState.useSummonedSwords(distance)) {
            previousNode = "Yamato_root"; chainLength = 0;
            if (swordCooldown == 0) {
                // Ranged tactics choose among Nightfall's complete native formations.
                int formation = original.getRandom().nextInt(5);
                if (formation == 0) BlastSummonedSwordEntity.summon(original.level(), original);
                else if (formation == 1) HeavyRainSwordEntity.summon(original.level(), original, target);
                else if (formation == 2) DamoclesSwordEntity.summon(original.level(), original, target);
                else if (formation == 3) summonOut();
                else summonIn(target);
                swordCooldown = 80;
            }
            return;
        }
        // AI jump input: ordinary first jump, then Phantom Ascent at the apex.
        // Selection weights are boss tactics; ability limits remain separate.
        if (original.onGround() && airPlanTicks == 0 && original.getRandom().nextInt(12) == 0) {
            original.getNavigation().stop(); original.combatJump(); airPlanTicks = 30;
            var echo = original.echo();
            if (echo != null) {
                var patch = EpicFightCapabilities.getEntityPatch(echo, VergilPatch.class);
                if (patch != null) patch.pendingGroundJump = 4;
            }
            return;
        }
        if (airPlanTicks > 0) return;
        if (ultimateCooldown == 0 && original.onGround() && original.getRandom().nextInt(20) == 0) {
            play(YamatoRepertoire.get("judgement_cut_end")); ultimateCooldown = 1200; return;
        }
        if (original.getRandom().nextInt(12) == 0) {
            var steps = VergilAbilityState.Step.values();
            // Down is the airborne backward request; ground neutral selects Up.
            var direction = steps[original.getRandom().nextInt(original.onGround() ? 5 : 6)];
            if (requestStep(direction)) return;
        }
        if (distance > 9) {
            List<String> gapMoves = original.phase() >= 3
                ? List.of("mob_cut", "mob_rapid", "Judgement_Cut") : List.of("mob_cut", "Judgement_Cut");
            play(YamatoRepertoire.get(gapMoves.get(original.getRandom().nextInt(gapMoves.size())))); return;
        }
        // Native graph key links decide the next combo. Key choice and reserved
        // directional/hold inputs are the boss AI's decisions, not omitted moves.
        int input = original.getRandom().nextInt(8);
        String key = input < 5 ? "key1" : input < 7 ? "key3" : "key1_3";
        var choices = YamatoRepertoire.choices(previousNode, key, original.phase(), original.onGround());
        if (choices.isEmpty()) choices = YamatoRepertoire.choices("Yamato_root", key, original.phase(), original.onGround());
        if (original.phase() >= 2 && original.onGround() && key.equals("key3") && original.getRandom().nextInt(5) == 0) {
            play(YamatoRepertoire.get("volcano_full")); return;
        }
        if (original.phase() >= 3 && original.onGround() && key.equals("key3") && original.getRandom().nextInt(5) == 0) {
            play(YamatoRepertoire.get("flare_rapid")); return;
        }
        choices = choices.stream().filter(this::hasStamina).toList();
        if (choices.isEmpty()) { previousNode = "Yamato_root"; recoveryTicks = 12; return; }
        var selected = choices.get(original.getRandom().nextInt(choices.size()));
        if (selected.id().equals("v18") && original.getRandom().nextBoolean()) selected = YamatoRepertoire.get("mob_drive");
        play(selected);
    }
    private void summonIn(LivingEntity target) {
        // The public helper takes ServerPlayerPatch; its actual entity constructor
        // accepts LivingEntity. Retain its native target waist offset and scale.
        var swords = new SummonedSwordEntity_In(original, target, 1.6F, Vec3.ZERO);
        swords.setPos(target.position().add(0, target.getBbHeight() * .7, 0));
        swords.setYRot(target.getYRot()); swords.setXRot(0);
        original.level().addFreshEntity(swords);
    }
    private void summonOut() {
        if (original.level() instanceof net.minecraft.server.level.ServerLevel server) {
            var data = original.getPersistentData();
            if (data.hasUUID("OCCVergilOutFormation") && server.getEntity(data.getUUID("OCCVergilOutFormation")) instanceof SummonedSwordEntity_Out existing
                    && existing.isAlive()) return;
            var swords = new SummonedSwordEntity_Out(original, 1.6F, Vec3.ZERO);
            swords.setPos(original.position().add(0, original.getBbHeight() * .6, 0));
            swords.setYRot(original.getYRot()); swords.setXRot(0);
            if (server.addFreshEntity(swords)) data.putUUID("OCCVergilOutFormation", swords.getUUID());
        }
    }
    private boolean hasStamina(YamatoRepertoire.Move candidate) {
        return candidate.events().stream().noneMatch(e -> e.kind().equals("timeConsumeStamina") && e.value() > stamina);
    }
    private boolean tickMove(float now) {
        if (move == null) return false;
        if (original.getTarget() == null || !original.getTarget().isAlive()) { clearSequence(); return true; }
        if (!original.isEcho() && move.id().equals("Judgement_Cut") && --chargeReleaseTicks <= 0) {
            // Native releaseAttack boundaries: <=7 quick, 8..13 just, >13 charged.
            String release = YamatoRepertoire.cutRelease(chargeDuration);
            stamina = chargeDuration <= 7 ? Math.max(0, stamina - 2)
                : chargeDuration <= 13 ? Math.min(20, stamina + 10) : Math.min(20, stamina + 6);
            play(YamatoRepertoire.get(release)); return true;
        }
        for (var event : move.events()) {
            if (fired.contains(event) || !YamatoRepertoire.crossed(lastTime, now, event.time())) continue;
            fired.add(event);
            switch (event.kind()) {
                case "summonBlastSwordLite" -> BlastSummonedSwordEntity.summon(original.level(), original, 4, 5, 2, 1);
                case "summonBlastSwordMid" -> BlastSummonedSwordEntity.summon(original.level(), original, 5, 5, 2, 2);
                case "summonHeavyRainLite" -> {
                    if (original.getTarget() != null) HeavyRainSwordEntity.summonCustom(original.level(), original,
                        original.getTarget(), 7, 1, 5, new double[][] {{1, 0}, {3, .8}, {4, 1.6}, {3, 2.5}});
                }
                case "summonDamoclesSword" -> {
                    if (original.getTarget() != null) DamoclesSwordEntity.summon(original.level(), original, original.getTarget());
                }
                case "timeConsumeStamina" -> stamina = Math.max(0, Math.min(20, stamina - event.value()));
                case "applyEffectAtTime" -> original.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, (int) event.value(), 1));
                case "TimeSimulationComboNodeEvent", "TimePeriodSimulationComboNodeEvent" -> {
                    if (!original.isEcho() && chainLength < 6 && original.getRandom().nextInt(4) == 0) {
                        var branches = YamatoRepertoire.group(event.target(), original.phase(), original.onGround());
                        branches = branches.stream().filter(this::hasStamina).toList();
                        if (!branches.isEmpty()) { ++chainLength; play(branches.get(original.getRandom().nextInt(branches.size()))); return true; }
                    }
                }
                default -> throw new IllegalStateException("Unhandled native Yamato event: " + event.kind());
            }
        }
        lastTime = now; return false;
    }
    private int chargeDuration;
    private boolean play(YamatoRepertoire.Move selected) {
        selected = prepareMobility(selected);
        if (selected == null) return false;
        move = selected;
        AnimationAccessor<? extends StaticAnimation> animation = YamatoNativeAnimations.resolve(selected);
        current = animation; fired.clear(); lastTime = -1;
        if (selected.id().equals("Judgement_Cut")) {
            int[] releases = {7, 10, 14}; chargeDuration = releases[original.getRandom().nextInt(releases.length)];
            chargeReleaseTicks = chargeDuration;
        }
        if (selected.id().equals("v15") || selected.id().equals("v16")) {
            original.removeEffect(MobEffects.SLOW_FALLING);
            original.removeEffect(EFNMobEffectRegistry.VERTICALSTOP.get());
        }
        finishVoicePlayed = false;
        if (animation == EFNYamatoAnimations.YAMATO_NORMAL_AUTO1 || animation == EFNYamatoAnimations.YAMATO_DIVORCE_AUTO1) voice(VergilSounds.VERGIL_1.get());
        else if (animation == EFNYamatoAnimations.YAMATO_NORMAL_AUTO2 || animation == EFNYamatoAnimations.YAMATO_DIVORCE_AUTO2) voice(VergilSounds.VERGIL_2.get());
        else if (selected.animation().contains("JUDEMENCUT")) voice(VergilSounds.VERGIL_CUT1.get());
        else if (selected.animation().contains("REPAIDSLASH")) voice(VergilSounds.VERGIL_RAPID.get());
        playAnimationSynchronized(animation, selected.convert());
        var echo = original.echo();
        if (echo != null) {
            var patch = EpicFightCapabilities.getEntityPatch(echo, VergilPatch.class);
            if (patch != null) { patch.pendingEcho = animation; patch.pendingEchoMove = selected; patch.echoDelay = 4; }
        }
        return true;
    }
    private void voice(net.minecraft.sounds.SoundEvent sound) {
        if (!original.isEcho()) original.level().playSound(null, original.blockPosition(), sound, net.minecraft.sounds.SoundSource.MASTER, .4F, 1);
    }
    public void clearSequence() {
        current = null; move = null; fired.clear(); lastTime = -1;
        previousNode = "Yamato_root"; chainLength = 0;
    }
    @Override public float getModifiedBaseDamage(float baseDamage) {
        return super.getModifiedBaseDamage(baseDamage) * (move == null ? 1 : move.damage());
    }
    public void resetCombat() {
        clearSequence(); pendingEcho = null; pendingEchoMove = null; recoveryTicks = 40; stamina = 20;
        airPlanTicks = 0; pendingGroundJump = 0; defenseDecisionCooldown = 0;
        var data = original.getPersistentData();
        if (original.level() instanceof net.minecraft.server.level.ServerLevel server && data.hasUUID("OCCVergilOutFormation")) {
            if (server.getEntity(data.getUUID("OCCVergilOutFormation")) instanceof SummonedSwordEntity_Out swords) swords.markForRemoval();
            data.remove("OCCVergilOutFormation");
        }
        playAnimationSynchronized(Animations.BIPED_IDLE, 0);
    }
}
