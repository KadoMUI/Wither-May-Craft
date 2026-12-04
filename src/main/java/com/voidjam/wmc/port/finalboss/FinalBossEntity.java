package com.voidjam.wmc.port.finalboss;

import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.FirearmHits;
import com.voidjam.wmc.port.boss.BossProvocation;
import com.voidjam.wmc.port.boss.ProvokedPlayerGoal;
import com.voidjam.wmc.port.deviltrigger.DevilTrigger;
import com.hm.efn.registries.EFNItem;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.damagesource.StunType;

public final class FinalBossEntity extends Monster {
    private static final EntityDataAccessor<Integer> PHASE = SynchedEntityData.defineId(FinalBossEntity.class, EntityDataSerializers.INT);
    private static final DustParticleOptions PURPLE = new DustParticleOptions(new Vector3f(.65F,.15F,1F), 2F);
    private static final DustParticleOptions CRIMSON = new DustParticleOptions(new Vector3f(1F,.06F,.08F), 1.2F);
    private final ServerBossEvent bar = new ServerBossEvent(Component.empty(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS);
    private int stunTicks, attackCooldown, transitionTicks, slamTicks, meleeDelay;
    private float gunDamage;
    private enum ArgosaxMode { RANGED, CHARGE, COMBO, RETREAT }
    private ArgosaxMode argosaxMode = ArgosaxMode.RANGED;
    private int argosaxTicks;
    private Vec3 retreatDirection = Vec3.ZERO;
    private boolean successorPending, slamNext;

    public FinalBossEntity(EntityType<? extends FinalBossEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        xpReward = 0;
    }

    public static AttributeSupplier.Builder attributes(int hp) {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,hp)
            .add(Attributes.MOVEMENT_SPEED,.28).add(Attributes.ATTACK_DAMAGE,8)
            .add(Attributes.FOLLOW_RANGE,64).add(Attributes.KNOCKBACK_RESISTANCE,1);
    }

    @Override protected void defineSynchedData() { super.defineSynchedData(); entityData.define(PHASE,1); }
    public int phase() { return entityData.get(PHASE); }
    public boolean arius() { return getType() == FinalBossEntities.ARIUS.get(); }
    public boolean mundus() { return getType() == FinalBossEntities.MUNDUS.get(); }
    public boolean argosax() { return getType() == FinalBossEntities.ARGOSAX.get(); }
    public boolean argosaxComboActive() { return argosax() && argosaxMode == ArgosaxMode.COMBO; }

    public void onFireballHit(Player player) {
        if (!(level() instanceof ServerLevel) || !argosax() || !isAlive() || !player.isAlive()
            || player.isCreative() || player.isSpectator() || argosaxMode != ArgosaxMode.RANGED) return;
        BossProvocation.challenge(this, player);
        argosaxMode = ArgosaxMode.CHARGE;
        argosaxTicks = 0;
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0,new FloatGoal(this));
        targetSelector.addGoal(1,new ProvokedPlayerGoal(this));
    }
    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean causeFallDamage(float distance,float multiplier,DamageSource source) {
        return arius() && super.causeFallDamage(distance,multiplier,source);
    }

    public void equip() {
        if (!arius() || level().isClientSide) return;
        setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(ariusSwordChanging() || phase()==1 ? WMCContentPort.FORCE_EDGE.get() : WMCContentPort.SPARDA.get()));
        setItemSlot(EquipmentSlot.OFFHAND,ItemStack.EMPTY);
        setDropChance(EquipmentSlot.MAINHAND,0);
        setDropChance(EquipmentSlot.OFFHAND,0);
    }

    private boolean ariusSwordChanging() {
        return arius() && phase()==2 && !successorPending
            && transitionTicks>FinalBossRules.ARIUS_SWORD_SWAP_TICKS;
    }

    private void swordTransformationParticles(ServerLevel server) {
        var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
        if (patch==null) return;
        Vec3 position=position();
        OpenMatrix4f transform=patch.getArmature().getBoundTransformFor(
            patch.getAnimator().getPose(1F),Armatures.BIPED.get().toolR)
            .mulFront(OpenMatrix4f.createTranslation((float)position.x,(float)position.y,(float)position.z)
                .mulBack(OpenMatrix4f.createRotatorDeg(180F,Vec3f.Y_AXIS).mulBack(patch.getModelMatrix(1F))));
        for (int i=0;i<=7;i++) {
            Vec3 point=OpenMatrix4f.transform(transform,new Vec3f(0,0,-i*.22F).toDoubleVector());
            server.sendParticles(CRIMSON,point.x,point.y,point.z,
                transitionTicks==FinalBossRules.ARIUS_SWORD_SWAP_TICKS ? 10 : 3,.12,.12,.12,0);
        }
    }

    private void burningParticles(ServerLevel server) {
        server.sendParticles(ParticleTypes.FLAME,getX(),getY()+getBbHeight()*.5,getZ(),
            24,getBbWidth()*.35,getBbHeight()*.4,getBbWidth()*.35,.06);
        server.sendParticles(ParticleTypes.LARGE_SMOKE,getX(),getY()+getBbHeight()*.6,getZ(),
            7,getBbWidth()*.3,getBbHeight()*.3,getBbWidth()*.3,.03);
    }

    private int phaseHealth() {
        return arius() ? FinalBossRules.ariusHealth(phase()) : mundus() ? FinalBossRules.mundusHealth(phase()) : 1200;
    }
    private void advancePhase() {
        entityData.set(PHASE,phase()+1);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(phaseHealth());
        setHealth(getMaxHealth());
        deathTime=0;
        gunDamage=0;
        stunTicks=0;
        slamTicks=0;
        meleeDelay=0;
        slamNext=false;
        transitionTicks=FinalBossRules.PHASE_TRANSITION_TICKS;
        attackCooldown=40;
        getNavigation().stop();
        equip();
        var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
        if (patch!=null) patch.playAnimationSynchronized(yesman.epicfight.gameasset.Animations.BIPED_IDLE,0);
    }

    private boolean divineSword(Player player) {
        ItemStack hand=player.getMainHandItem();
        return hand.is(WMCContentPort.SPARDA.get()) || hand.is(WMCContentPort.DEVIL_SWORD_DANTE.get()) || hand.is(EFNItem.YAMATO_DMC.get());
    }

    public boolean allowsDamage(DamageSource source) {
        if (source.is(DamageTypes.GENERIC_KILL)) return true;
        if (transitionTicks>0 || successorPending) return false;
        if (!mundus()) return true;
        boolean dt=source.getEntity() instanceof ServerPlayer p && DevilTrigger.meter(p).active();
        boolean sword=source.getEntity() instanceof Player p && divineSword(p);
        return FinalBossRules.allowsMundusDamage(phase(),stunTicks>0,FirearmHits.isFirearmHit(source),dt,sword);
    }

    @Override public boolean hurt(DamageSource source,float amount) {
        if (level().isClientSide) return super.hurt(source,amount);
        BossProvocation.hit(this,source,amount);
        if (source.is(DamageTypes.GENERIC_KILL)) return super.hurt(source,amount);
        if (!allowsDamage(source)) return false;
        boolean gun=FirearmHits.isFirearmHit(source);
        float oldHealth=getHealth();
        int oldPhase=phase();
        boolean accepted=super.hurt(source,amount);
        if (mundus() && accepted && isAlive() && phase()==oldPhase && phase()<3 && stunTicks==0 && gun) {
            gunDamage+=Math.max(0,oldHealth-getHealth());
            if (gunDamage>=30) {
                gunDamage=0;
                stunTicks=FinalBossRules.gunStunTicks(phase());
                getNavigation().stop();
                setNoGravity(false);
                setDeltaMovement(Vec3.ZERO);
                var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
                if (patch!=null) patch.applyStun(StunType.HOLD,stunTicks/20F);
            }
        }
        return accepted;
    }

    @Override public void die(DamageSource source) {
        if (!level().isClientSide && !source.is(DamageTypes.GENERIC_KILL)) {
            if ((arius() && phase()==1) || (mundus() && phase()<3)) { advancePhase(); return; }
            if (arius() && phase()==2) {
                successorPending=true;
                transitionTicks=FinalBossRules.ARIUS_DEATH_TICKS;
                getNavigation().stop();
                setDeltaMovement(Vec3.ZERO);
                setHealth(1);
                deathTime=0;
                var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
                if (patch!=null) patch.playAnimationSynchronized(yesman.epicfight.gameasset.Animations.BIPED_IDLE,0);
                return;
            }
        }
        bar.removeAllPlayers();
        super.die(source);
    }

    private void summonSuccessor(ServerLevel server) {
        var next=FinalBossEntities.ARGOSAX.get().create(server);
        if (next==null) return;
        boolean clear=false;
        for (int rise=2;rise<=16;rise+=2) {
            next.moveTo(getX(),getY()+rise,getZ(),getYRot(),0);
            if (next.getBoundingBox().maxY<server.getMaxBuildHeight()
                && server.getWorldBorder().isWithinBounds(next.getBoundingBox())
                && server.noCollision(next.getBoundingBox())) {
                clear=true;
                break;
            }
        }
        if (!clear) { next.discard(); return; }
        if (getPersistentData().contains("OCCProvokedPlayers"))
            next.getPersistentData().put("OCCProvokedPlayers",getPersistentData().get("OCCProvokedPlayers").copy());
        next.setNoGravity(true);
        next.transitionTicks=FinalBossRules.ARGOSAX_EMERGENCE_TICKS;
        next.attackCooldown=FinalBossRules.ARGOSAX_EMERGENCE_TICKS+10;
        if (server.addFreshEntity(next)) {
            if (getTarget() instanceof Player player) BossProvocation.challenge(next,player);
            Vec3 origin=position();
            bar.removeAllPlayers();
            discard();
            // Native TNT power, including entity damage and knockback. No fire blocks or terrain damage.
            server.explode(next,origin.x,origin.y+.5,origin.z,FinalBossRules.ARGOSAX_EMERGENCE_POWER,
                false,Level.ExplosionInteraction.NONE);
            server.sendParticles(ParticleTypes.FLAME,origin.x,origin.y+1,origin.z,180,1.1,1.2,1.1,.25);
            server.sendParticles(ParticleTypes.LARGE_SMOKE,origin.x,origin.y+1,origin.z,50,.9,1,.9,.12);
            next.burningParticles(server);
        } else next.discard();
    }

    @Override public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel server) || !isAlive()) return;
        bar.setName(Component.literal(getName().getString()+(argosax()?"":" • Phase "+phase())));
        bar.setProgress(Math.max(0,getHealth()/getMaxHealth()));
        if (successorPending) {
            getNavigation().stop();
            setDeltaMovement(0,getDeltaMovement().y,0);
            burningParticles(server);
            if (transitionTicks>0) --transitionTicks;
            if (transitionTicks==0) summonSuccessor(server);
            return;
        }
        if (attackCooldown>0) --attackCooldown;
        if (transitionTicks>0) {
            --transitionTicks;
            getNavigation().stop();
            if (arius()) {
                setDeltaMovement(0,getDeltaMovement().y,0);
                if (transitionTicks==FinalBossRules.ARIUS_SWORD_SWAP_TICKS) equip();
                swordTransformationParticles(server);
            } else if (argosax()) {
                setNoGravity(true);
                setDeltaMovement(0,transitionTicks>0 ? .12 : 0,0);
                if (transitionTicks%2==0) burningParticles(server);
            }
            return;
        }
        if (arius() && !getMainHandItem().is(phase()==1?WMCContentPort.FORCE_EDGE.get():WMCContentPort.SPARDA.get())) equip();
        if (stunTicks>0) {
            --stunTicks;
            getNavigation().stop();
            setNoGravity(false);
            setDeltaMovement(0,getDeltaMovement().y,0);
            server.sendParticles(ParticleTypes.CRIT,getX(),getY()+getBbHeight(),getZ(),2,.3,.1,.3,.02);
            return;
        }
        var target=getTarget();
        if (target==null || !target.isAlive()) {
            getNavigation().stop();
            if (!arius()) { setNoGravity(false); setDeltaMovement(0,getDeltaMovement().y,0); }
            slamTicks=0; meleeDelay=0;
            if (argosaxMode != ArgosaxMode.RANGED) {
                stopArgosaxAnimation();
                argosaxMode=ArgosaxMode.RANGED;
                argosaxTicks=0;
            }
            return;
        }
        getLookControl().setLookAt(target,30,30);
        if (arius()) {
            var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
            if (patch!=null) patch.attack(target);
            return;
        }
        if (argosax()) {
            tickArgosax(server,target);
            return;
        }
        if (mundus() && phase()==1) {
            setNoGravity(false);
            Vec3 away=position().subtract(target.position()).multiply(1,0,1);
            double retreatRange=7 + (getBbWidth()-3.34F)*.5;
            if (away.lengthSqr()<retreatRange*retreatRange) {
                Vec3 destination=position().add(away.normalize().scale(6));
                getNavigation().moveTo(destination.x,destination.y,destination.z,1);
            } else getNavigation().stop();
        } else {
            getNavigation().stop();
            if (mundus() && phase()==3 && slam(server,target)) return;
            flyAround(target);
        }
        if (attackCooldown==0 && hasLineOfSight(target) && distanceToSqr(target)<1600) {
            beam(server,target);
            attackCooldown=35;
            if (phase()==3) slamNext=true;
        }
    }

    private void tickArgosax(ServerLevel server, LivingEntity target) {
        getNavigation().stop();
        setNoGravity(true);
        Vec3 toward=target.position().subtract(position());
        switch (argosaxMode) {
            case RANGED -> {
                if (distanceToSqr(target) <= FinalBossRules.ARGOSAX_TRIGGER_RANGE * FinalBossRules.ARGOSAX_TRIGGER_RANGE
                    && hasLineOfSight(target)) {
                    argosaxMode=ArgosaxMode.CHARGE;
                    argosaxTicks=0;
                    return;
                }
                flyAround(target);
                if (attackCooldown==0 && hasLineOfSight(target) && distanceToSqr(target)<1600) {
                    fireball(server,target);
                    attackCooldown=30;
                }
            }
            case CHARGE -> {
                // Descend to the target's foot level and close the gap before beginning the sword combo.
                if (toward.horizontalDistance() <= FinalBossRules.ARGOSAX_MELEE_RANGE
                    && Math.abs(toward.y) <= 1.25 * FinalBossRules.ARGOSAX_SCALE && hasLineOfSight(target)) {
                    var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
                    if (patch!=null) {
                        setDeltaMovement(Vec3.ZERO);
                        faceTarget(target);
                        argosaxTicks=0;
                        argosaxMode=ArgosaxMode.COMBO;
                        patch.startArgosaxCombo(target);
                        return;
                    }
                }
                if (++argosaxTicks>60) { beginArgosaxRetreat(target); return; }
                setDeltaMovement(toward.normalize().scale(Math.min(.95,toward.length())));
                hurtMarked=true;
            }
            case COMBO -> {
                // All ten contacts are executed by the EF attack animation, not by vanilla hurt calls.
                setDeltaMovement(Vec3.ZERO);
                if (++argosaxTicks >= FinalBossRules.ARGOSAX_COMBO_TICKS) {
                    stopArgosaxAnimation();
                    beginArgosaxRetreat(target);
                }
            }
            case RETREAT -> {
                setDeltaMovement(retreatDirection.scale(.85).add(0,.38,0));
                hurtMarked=true;
                if (++argosaxTicks>=FinalBossRules.ARGOSAX_RETREAT_TICKS) {
                    argosaxMode=ArgosaxMode.RANGED;
                    argosaxTicks=0;
                    attackCooldown=8;
                }
            }
        }
    }

    private void faceTarget(LivingEntity target) {
        Vec3 direction=target.position().subtract(position());
        if (direction.horizontalDistanceSqr() < 1e-6) return;
        float yaw=(float)Math.toDegrees(Math.atan2(-direction.x,direction.z));
        setYRot(yaw);
        setYHeadRot(yaw);
        setYBodyRot(yaw);
    }

    private void beginArgosaxRetreat(LivingEntity target) {
        retreatDirection=position().subtract(target.position()).multiply(1,0,1).normalize();
        if (retreatDirection.lengthSqr()<1e-6) retreatDirection=getViewVector(1).multiply(-1,0,-1).normalize();
        argosaxMode=ArgosaxMode.RETREAT;
        argosaxTicks=0;
        setDeltaMovement(retreatDirection.scale(.85).add(0,.55,0));
        hurtMarked=true;
    }

    private void stopArgosaxAnimation() {
        var patch=EpicFightCapabilities.getEntityPatch(this,FinalBossPatch.class);
        if (patch!=null) patch.stopArgosaxCombo();
    }

    private void flyAround(LivingEntity target) {
        setNoGravity(true);
        double angle=tickCount*.025;
        double originalWidth=argosax() ? 3.90 : 3.34;
        double radius=9+(getBbWidth()-originalWidth)*.5;
        Vec3 destination=target.position().add(Math.cos(angle)*radius,5,Math.sin(angle)*radius);
        Vec3 delta=destination.subtract(position());
        setDeltaMovement(delta.scale(.15).normalize().scale(Math.min(.42,delta.length()*.15)));
        hurtMarked=true;
    }

    private void fireball(ServerLevel server,LivingEntity target) {
        Vec3 center=position().add(0,getBbHeight()*.7,0);
        Vec3 direction=target.getEyePosition().subtract(center).normalize();
        var ball=FinalBossEntities.FIREBALL.get().create(server);
        if (ball==null) return;
        Vec3 start=center.add(direction.scale(getBbWidth()*.5+.7));
        ball.setPos(start.x,start.y,start.z);
        ball.setOwner(this);
        ball.setDeltaMovement(direction.scale(.75));
        server.addFreshEntity(ball);
    }

    private void beam(ServerLevel server,LivingEntity target) {
        Vec3 start=position().add(0,getBbHeight()*.85,0);
        Vec3 end=target.getEyePosition();
        Vec3 offset=end.subtract(start);
        int samples=Math.max(1,(int)Math.ceil(offset.length()*4));
        for (int i=0;i<=samples;i++) {
            Vec3 p=start.add(offset.scale((double)i/samples));
            server.sendParticles(PURPLE,p.x,p.y,p.z,1,0,0,0,0);
        }
        target.hurt(damageSources().indirectMagic(this,this),12F);
    }

    /** Phase 3 alternates a descent, landing impact and follow-up melee. */
    private boolean slam(ServerLevel server,LivingEntity target) {
        if (meleeDelay>0) {
            setDeltaMovement(Vec3.ZERO);
            if (--meleeDelay==0) {
                if (distanceToSqr(target)<=64 && hasLineOfSight(target)) {
                    swing(net.minecraft.world.InteractionHand.MAIN_HAND);
                    target.hurt(damageSources().mobAttack(this),18F);
                }
                attackCooldown=50;
            }
            return true;
        }
        if (slamTicks==0 && attackCooldown==0 && slamNext) { slamTicks=1; slamNext=false; }
        if (slamTicks==0) return false;
        setNoGravity(false);
        Vec3 toward=target.position().subtract(position()).multiply(1,0,1);
        Vec3 horizontal=toward.normalize().scale(Math.min(.8,toward.length()*.2));
        setDeltaMovement(horizontal.x,-.9,horizontal.z);
        if (onGround() && slamTicks>1) {
            slamTicks=0;
            setDeltaMovement(Vec3.ZERO);
            server.sendParticles(ParticleTypes.EXPLOSION,getX(),getY()+.15,getZ(),40,3,.1,3,0);
            for (Player player:server.getEntitiesOfClass(Player.class,getBoundingBox().inflate(8,2,8),
                    p->p.isAlive()&&!p.isSpectator()&&!p.isCreative())) {
                if (player.position().subtract(position()).multiply(1,0,1).lengthSqr()>64 || Math.abs(player.getY()-getY())>3) continue;
                player.hurt(damageSources().mobAttack(this),12F);
                var patch=EpicFightCapabilities.getEntityPatch(player,LivingEntityPatch.class);
                if (patch!=null) patch.applyStun(StunType.HOLD,2F);
            }
            meleeDelay=12;
        } else if (++slamTicks>100) { slamTicks=0; attackCooldown=40; }
        return true;
    }

    @Override public void startSeenByPlayer(ServerPlayer player) { super.startSeenByPlayer(player); bar.addPlayer(player); }
    @Override public void stopSeenByPlayer(ServerPlayer player) { super.stopSeenByPlayer(player); bar.removePlayer(player); }
    @Override public void remove(RemovalReason reason) { bar.removeAllPlayers(); super.remove(reason); }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BossPhase",phase()); tag.putInt("GunStun",stunTicks);
        tag.putFloat("GunDamage",gunDamage); tag.putInt("AttackCooldown",attackCooldown);
        tag.putInt("TransitionTicks",transitionTicks); tag.putBoolean("SuccessorPending",successorPending);
        tag.putBoolean("SlamNext",slamNext);
    }
    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(PHASE,Math.max(1,Math.min(mundus()?3:arius()?2:1,tag.getInt("BossPhase"))));
        // Migrate saved Phase 3 encounters from the previous 400 HP bar,
        // preserving damage already dealt while raising their maximum to 650.
        float loadedHealth=getHealth();
        double loadedMaximum=getAttribute(Attributes.MAX_HEALTH).getBaseValue();
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(phaseHealth());
        if (mundus() && phase()==3 && loadedMaximum==400 && loadedHealth>0)
            loadedHealth+=250;
        setHealth(Math.min(loadedHealth,getMaxHealth()));
        stunTicks=Math.max(0,Math.min(FinalBossRules.gunStunTicks(phase()),tag.getInt("GunStun")));
        gunDamage=Math.max(0,Math.min(29.999F,tag.getFloat("GunDamage")));
        attackCooldown=Math.max(0,tag.getInt("AttackCooldown"));
        transitionTicks=Math.max(0,tag.getInt("TransitionTicks"));
        successorPending=arius()&&phase()==2&&tag.getBoolean("SuccessorPending");
        slamNext=tag.getBoolean("SlamNext");
        equip();
    }
}
