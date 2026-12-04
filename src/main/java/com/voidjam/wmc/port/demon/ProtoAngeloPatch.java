package com.voidjam.wmc.port.demon;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.entitypatch.Factions;
import yesman.epicfight.world.capabilities.entitypatch.HumanoidMobPatch;
import java.util.List;

public final class ProtoAngeloPatch extends HumanoidMobPatch<ProtoAngeloEntity> {
    private static final float SCALE=2.8F/1.95F;
    private int combo,targetId=-1,readyAt;
    private AnimationAccessor<? extends StaticAnimation> current;
    public ProtoAngeloPatch(){super(Factions.UNDEAD);}
    @Override protected void initAnimator(Animator animator){
        super.initAnimator(animator);
        commonAggresiveMobAnimatorInit(animator);
        animator.addLivingAnimation(LivingMotions.IDLE,Animations.BIPED_HOLD_LONGSWORD);
        animator.addLivingAnimation(LivingMotions.WALK,Animations.BIPED_WALK_LONGSWORD);
        animator.addLivingAnimation(LivingMotions.CHASE,Animations.BIPED_WALK_LONGSWORD);
        animator.addLivingAnimation(LivingMotions.RUN,Animations.BIPED_WALK_LONGSWORD);
    }
    @Override public OpenMatrix4f getModelMatrix(float partialTicks){
        return super.getModelMatrix(partialTicks).scale(new Vec3f(SCALE,SCALE,SCALE));
    }
    @Override public void modifyLivingMotionByCurrentItem(boolean tracking){}
    @Override public void updateMotion(boolean inaction){commonAggressiveMobUpdateMotion(inaction);}
    @Override public void setAIAsInfantry(boolean ranged){}
    @Override public void setAIAsMounted(Entity riding){}

    public void duel(LivingEntity target){
        if (targetId!=target.getId()){targetId=target.getId();setAttakTargetSync(target);}
        if (current!=null) {
            var player=getAnimator().getPlayerFor(current);
            if (player.getRealAnimation().equals(current) && !player.isEnd()) return;
            current=null;
            readyAt=original.tickCount+(combo%3==0?20:5);
        }
        if (getEntityState().inaction()) return;
        double distance=original.distanceTo(target);
        original.getLookControl().setLookAt(target,30,30);
        if (distance>5.5 || !original.hasLineOfSight(target)) {
            original.getNavigation().moveTo(target,1.1);return;
        }
        if (original.tickCount<readyAt) {original.getNavigation().stop();return;}
        if (distance>4.0) current=Animations.LONGSWORD_DASH;
        else {
            var attacks=List.<AnimationAccessor<? extends StaticAnimation>>of(
                Animations.LONGSWORD_AUTO1,Animations.LONGSWORD_AUTO2,Animations.LONGSWORD_AUTO3);
            current=attacks.get(combo++%attacks.size());
        }
        original.getNavigation().stop();
        playAnimationSynchronized(current,0);
    }
}
