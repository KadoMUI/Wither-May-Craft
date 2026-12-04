package com.voidjam.wmc.port.epicfight.animation;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.MoveCoordFunctions;
import yesman.epicfight.api.animation.types.ActionAnimation;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.property.AnimationProperty.ActionAnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.MobPatch;

/** The inherited EF 18.5.26 phase boundaries and strike dispatch. */
public abstract class LegacyAttackAnimation extends AttackAnimation {
    protected LegacyAttackAnimation(float transition, AnimationAccessor<? extends AttackAnimation> accessor,
                                    AssetAccessor<? extends Armature> armature, Phase... phases) {
        super(transition, accessor, armature, phases);
        this.addProperty(ActionAnimationProperty.COORD_GET, LegacyAttackSupport.DIFF_FROM_PREV_COORD);
        this.addProperty(ActionAnimationProperty.COORD_SET_BEGIN, LegacyAttackSupport.TRACE_LOC_TARGET);
        this.addProperty(ActionAnimationProperty.COORD_SET_TICK, LegacyAttackSupport.TRACE_LOC_TARGET);
    }

    @Override
    public LegacyDamageSource getEpicFightDamageSource(LivingEntityPatch<?> patch, Entity target, Phase phase) {
        return new LegacyDamageSource(super.getEpicFightDamageSource(patch, target, phase));
    }

    @Override
    protected Vec3 getCoordVector(LivingEntityPatch<?> patch, AssetAccessor<? extends DynamicAnimation> accessor) {
        DynamicAnimation animation = accessor.get();
        AnimationPlayer player = patch.getAnimator().getPlayerFor(accessor);
        TimePairList updateTime = this.getProperty(ActionAnimationProperty.COORD_UPDATE_TIME).orElse(null);
        boolean update = updateTime == null || updateTime.isTimeInPairs(player.getElapsedTime());
        var setter = update ? this.getProperty(ActionAnimationProperty.COORD_SET_TICK).orElse(null) : MoveCoordFunctions.RAW_COORD;
        TransformSheet shared = patch.getAnimator().getVariables().getOrDefaultSharedVariable(ActionAnimation.ACTION_ANIMATION_COORD);
        TransformSheet root = animation.isLinkAnimation() ? animation.getCoord() : shared;
        if (setter != null) setter.set(animation, patch, root);
        boolean noGravity = patch.getOriginal().isNoGravity();
        boolean vertical = this.getProperty(ActionAnimationProperty.MOVE_VERTICAL).orElse(this.getProperty(ActionAnimationProperty.COORD).isPresent());
        var getter = update ? this.getProperty(ActionAnimationProperty.COORD_GET).orElse(LegacyAttackSupport.DIFF_FROM_PREV_COORD) : LegacyAttackSupport.DIFF_FROM_PREV_COORD;
        Vec3f move = getter.get(animation, patch, root, player.getPrevElapsedTime(), player.getElapsedTime());
        LivingEntity entity = patch.getOriginal();
        Vec3 motion = entity.getDeltaMovement();
        this.getProperty(ActionAnimationProperty.NO_GRAVITY_TIME).ifPresentOrElse(times -> {
            if (times.isTimeInPairs(animation.isLinkAnimation() ? 0.0F : player.getElapsedTime())) {
                entity.setDeltaMovement(motion.x, 0.0D, motion.z);
            } else {
                move.y = 0.0F;
            }
        }, () -> {
            if (vertical && move.y > 0.0F && !noGravity) {
                double gravity = entity.getAttribute(ForgeMod.ENTITY_GRAVITY.get()).getValue();
                entity.setDeltaMovement(motion.x, motion.y <= 0.0D ? motion.y + gravity : motion.y, motion.z);
            }
        });
        return move.toDoubleVector();
    }

    @Override
    protected void bindPhaseState(Phase phase) {
        float preDelay = phase.preDelay;
        if (preDelay == 0.0F) preDelay += 0.01F;
        this.stateSpectrumBlueprint
            .newTimePair(phase.start, preDelay).addState(EntityState.PHASE_LEVEL, 1)
            .newTimePair(phase.start, phase.contact + 0.01F).addState(EntityState.CAN_SKILL_EXECUTION, false)
            .newTimePair(phase.start, phase.recovery).addState(EntityState.MOVEMENT_LOCKED, true)
            .addState(EntityState.UPDATE_LIVING_MOTION, false).addState(EntityState.CAN_BASIC_ATTACK, false)
            .newTimePair(phase.start, phase.end).addState(EntityState.INACTION, true)
            .newTimePair(phase.antic, phase.end).addState(EntityState.TURNING_LOCKED, true)
            .newTimePair(preDelay, phase.contact + 0.01F).addState(EntityState.ATTACKING, true)
            .addState(EntityState.PHASE_LEVEL, 2)
            .newTimePair(phase.contact + 0.01F, phase.end).addState(EntityState.PHASE_LEVEL, 3);
    }

    @Override
    protected void attackTick(LivingEntityPatch<?> patch, AssetAccessor<? extends DynamicAnimation> animation) {
        AnimationPlayer player = patch.getAnimator().getPlayerFor(this.getAccessor());
        float elapsed = player.getElapsedTime();
        float previous = player.getPrevElapsedTime();
        EntityState state = this.getState(patch, elapsed);
        if (state.getLevel() == 1 && !state.turningLocked() && patch instanceof MobPatch<?> mobPatch) {
            Mob mob = mobPatch.getOriginal();
            mob.getNavigation().stop();
            mob.attackAnim = 2.0F;
            LivingEntity target = patch.getTarget();
            if (target != null) patch.rotateTo(target, patch.getYRotLimit(), false);
        }
        // In 18.5.26 linkTick only tracked the target; strikes started in tick.
        if (animation.get().isLinkAnimation()) return;
        EntityState prevState = this.getState(patch, previous);
        Phase phase = this.getPhaseByTime(elapsed);
        if (prevState.attacking() || state.attacking() || prevState.getLevel() < 2 && state.getLevel() > 2) {
            if (!prevState.attacking() || phase != this.getPhaseByTime(previous)
                    && (state.attacking() || prevState.getLevel() < 2 && state.getLevel() > 2)) {
                patch.playSound(this.getSwingSound(patch, phase), 0.0F, 0.0F);
                patch.removeHurtEntities();
            }
            this.hurtCollidingEntities(patch, previous, elapsed, prevState, state, phase);
        }
    }
}
