package com.voidjam.wmc.port.finalboss;

import com.voidjam.wmc.port.epicfight.LegacyCombatAnimations;
import com.voidjam.wmc.port.epicfight.SwordAnimations;
import com.voidjam.wmc.port.epicfight.RebellionAnimations;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.world.capabilities.entitypatch.Factions;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;

public final class FinalBossPatch extends HumanoidMobPatch<FinalBossEntity> {
    private int combo, targetId = -1, previousPhase;
    private AnimationAccessor<? extends StaticAnimation> current;
    public FinalBossPatch() { super(Factions.UNDEAD); }
    @Override protected void initAnimator(Animator animator) {
        super.initAnimator(animator);
        commonAggresiveMobAnimatorInit(animator);
    }
    @Override public OpenMatrix4f getModelMatrix(float partialTicks) {
        // Scale the entire animated rig, including Epic Fight's joint-based attack colliders.
        float scale = original.argosax() ? FinalBossRules.ARGOSAX_SCALE
            : original.mundus() ? FinalBossRules.MUNDUS_SCALE : 1F;
        return super.getModelMatrix(partialTicks).scale(new Vec3f(scale, scale, scale));
    }

    @Override public void modifyLivingMotionByCurrentItem(boolean tracking) {}
    @Override public void updateMotion(boolean inaction) { commonAggressiveMobUpdateMotion(inaction); }
    @Override public void setAIAsInfantry(boolean ranged) {}
    @Override public void setAIAsMounted(Entity riding) {}

    @Override public yesman.epicfight.api.utils.AttackResult tryHurt(net.minecraft.world.damagesource.DamageSource source,float amount) {
        com.voidjam.wmc.port.boss.BossProvocation.hit(original,source,amount);
        if (!original.level().isClientSide && !original.allowsDamage(source))
            return yesman.epicfight.api.utils.AttackResult.blocked(0);
        return super.tryHurt(source,amount);
    }

    public void startArgosaxCombo(LivingEntity target) {
        setAttakTargetSync(target);
        playAnimationSynchronized(ArgosaxAnimations.SWORD_FRENZY,0);
    }

    public void stopArgosaxCombo() {
        playAnimationSynchronized(Animations.BIPED_IDLE,0);
    }

    @Override public boolean applyStun(yesman.epicfight.world.damagesource.StunType type,float time) {
        // Blocking and parrying still resolve on the defender. The boss finishes its queued strikes.
        if (original!=null && original.argosaxComboActive()) return false;
        return super.applyStun(type,time);
    }

    public void attack(LivingEntity target) {
        if (previousPhase != original.phase()) { combo = 0; current = null; previousPhase = original.phase(); }
        if (targetId != target.getId()) { targetId = target.getId(); setAttakTargetSync(target); }
        if (current != null) {
            var player = getAnimator().getPlayerFor(current);
            if (player.getRealAnimation().equals(current) && !player.isEnd()) return;
            current = null;
        }
        if (getEntityState().inaction()) return;
        if (original.distanceToSqr(target) > 9 || !original.hasLineOfSight(target)) {
            original.getNavigation().moveTo(target, 1.15);
            return;
        }
        original.getNavigation().stop();
        List<AnimationAccessor<? extends StaticAnimation>> attacks = original.phase() == 1
            ? List.of(Animations.LONGSWORD_AUTO1, Animations.LONGSWORD_AUTO2, LegacyCombatAnimations.RUINE_AUTO_2,
                RebellionAnimations.AGONY_AUTO_4, RebellionAnimations.RUINE_AUTO_4)
            : List.of(Animations.TACHI_AUTO1, Animations.TACHI_AUTO2, LegacyCombatAnimations.RUINE_AUTO_2,
                LegacyCombatAnimations.RUINE_AUTO_3, SwordAnimations.TORMENT_AUTO_4);
        current = attacks.get(combo++ % attacks.size());
        playAnimationSynchronized(current, 0);
    }
}
