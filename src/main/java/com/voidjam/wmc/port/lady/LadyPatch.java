package com.voidjam.wmc.port.lady;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.event.entity.living.LivingEvent;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.LivingMotions;
import reascer.wom.gameasset.animations.weapons.AnimsNapoleon;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.*;
/** Native weapon and EF clip execution with server-owned NPC tactics. */
public final class LadyPatch extends HumanoidMobPatch<LadyEntity> {
 private AnimationAccessor<? extends StaticAnimation> current;
 private int recovery,combo,defenseCooldown,targetId=-1;
 public LadyPatch(){super(Factions.UNDEAD);}
 @Override protected void initAnimator(Animator animator){super.initAnimator(animator);commonAggresiveMobAnimatorInit(animator);
  animator.addLivingAnimation(LivingMotions.IDLE,AnimsNapoleon.NAPOLEON_IDLE);
  animator.addLivingAnimation(LivingMotions.WALK,AnimsNapoleon.NAPOLEON_WALK);
  animator.addLivingAnimation(LivingMotions.CHASE,AnimsNapoleon.NAPOLEON_RUN);
  animator.addLivingAnimation(LivingMotions.RUN,AnimsNapoleon.NAPOLEON_RUN);
 }
 @Override public void modifyLivingMotionByCurrentItem(boolean tracking){ /* Always uses the native Napoleon living motions above. */ }
 @Override public void updateMotion(boolean inaction){commonAggressiveMobUpdateMotion(inaction);}
 @Override public void setAIAsInfantry(boolean ranged){}
 @Override public void setAIAsMounted(Entity riding){}
 public enum Block { NONE, GUARD, PARRY; public boolean blocked(){return this!=NONE;} }
 @Override public AttackResult tryHurt(DamageSource source,float amount){
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(original,source,amount);
        // END NEUTRAL BOSS PROVOCATION
var defense=defend(source,amount);return defense==Block.PARRY?AttackResult.missed(0):defense==Block.GUARD?AttackResult.blocked(0):super.tryHurt(source,amount);}
 public Block defend(DamageSource source,float amount){
  if(!(original.level() instanceof ServerLevel server))return Block.NONE;
  Vec3 position=source.getSourcePosition();
  boolean allowed=original.isAlive()&&(!getEntityState().inaction()||current==Animations.LONGSWORD_GUARD||current==Animations.LONGSWORD_GUARD_HIT||current==Animations.LONGSWORD_GUARD_ACTIVE_HIT1)&&source.getEntity()!=original;
  boolean blockable=source.getEntity()!=null&&!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)&&!source.is(DamageTypeTags.IS_FIRE)&&!source.is(DamageTypeTags.IS_EXPLOSION)&&!source.is(DamageTypeTags.BYPASSES_ARMOR);
  double facing=position==null?-1:position.subtract(original.position()).normalize().dot(original.getViewVector(1));
  var result=original.combat().defend(original.tickCount,amount,blockable,facing,allowed);
  if(result==LadyCombatState.Defense.NONE)return Block.NONE;
  if(result==LadyCombatState.Defense.BREAK){play(Animations.BIPED_HIT_LONG);recovery=20;return Block.NONE;}
  play(result==LadyCombatState.Defense.PARRY?Animations.LONGSWORD_GUARD_ACTIVE_HIT1:Animations.LONGSWORD_GUARD_HIT);
  playSound(SoundEvents.ANVIL_LAND,.5F,result==LadyCombatState.Defense.PARRY?1.5F:1F);
  server.sendParticles(ParticleTypes.CRIT,original.getX(),original.getY()+1,original.getZ(),12,.3,.3,.3,.1);
  return result==LadyCombatState.Defense.PARRY?Block.PARRY:Block.GUARD;
 }
 private void play(AnimationAccessor<? extends StaticAnimation> animation){current=animation;original.getNavigation().stop();playAnimationSynchronized(animation,0);}
 public void clearSequence(){current=null;original.combat().clearGuard();combo=0;}
 public boolean busy(){return original.combat().guarding(original.tickCount)||current!=null||recovery>0;}
 public boolean requestDodge(int direction){
  var dodge=original.combat().dodge(original.onGround()&&!original.isPassenger()&&!original.isInWaterOrBubble()&&!original.isInLava()&&!busy()&&!getEntityState().inaction());
  if(dodge==LadyCombatState.Dodge.NONE)return false;
  if(dodge==LadyCombatState.Dodge.ROLL)play(direction==0?Animations.BIPED_ROLL_FORWARD:Animations.BIPED_ROLL_BACKWARD);
  else play(switch(direction){case 0->Animations.BIPED_STEP_FORWARD;case 1->Animations.BIPED_STEP_BACKWARD;case 2->Animations.BIPED_STEP_LEFT;default->Animations.BIPED_STEP_RIGHT;});return true;
 }
 public boolean requestGuard(){if(!original.combat().startGuard(original.tickCount,current==null&&!getEntityState().inaction()))return false;play(Animations.LONGSWORD_GUARD);return true;}
 @Override protected void serverTick(LivingEvent.LivingTickEvent event){
  super.serverTick(event);if(recovery>0)--recovery;if(defenseCooldown>0)--defenseCooldown;
  var target=original.getTarget();int next=target==null?-1:target.getId();if(next!=targetId){setAttakTargetSync(target);targetId=next;clearSequence();}
  if(!original.isAlive()||target==null||!target.isAlive()||target.isRemoved()){clearSequence();return;}
  if(current==Animations.LONGSWORD_GUARD&&!original.combat().guarding(original.tickCount)){current=null;playAnimationSynchronized(Animations.BIPED_IDLE,0);recovery=8;}
  if(current!=null&&current!=Animations.LONGSWORD_GUARD){var player=getAnimator().getPlayerFor(current);boolean same=player.getRealAnimation().equals(current);
   if(player.isEnd()||!same){
    if(!same&&!player.getRealAnimation().equals(Animations.EMPTY_ANIMATION)){original.combat().clearGuard();}
    current=null;recovery=8;
    if(original.combat().guarding(original.tickCount)){play(Animations.LONGSWORD_GUARD);recovery=0;}
   }
  }
  if(defenseCooldown==0&&!busy()&&original.distanceToSqr(target)<36&&original.hasLineOfSight(target)){
   var attacker=EpicFightCapabilities.getEntityPatch(target,LivingEntityPatch.class);
   if(attacker!=null&&attacker.getEntityState().getLevel()>0&&attacker.getEntityState().getLevel()<3){defenseCooldown=15;if(original.getRandom().nextInt(3)!=0)requestGuard();else requestDodge(1+original.getRandom().nextInt(3));}
  }
 }
 public void chooseAttack(LivingEntity target){
  if(busy()||getEntityState().inaction()||!original.hasLineOfSight(target))return;
  if(target.getId()!=targetId){setAttakTargetSync(target);targetId=target.getId();}
  if(original.distanceToSqr(target)>16)return;
  if(!original.onGround()){play(LadyMoves.air());return;}
  if(original.distanceToSqr(target)>9){play(LadyMoves.dash());return;}
  var attacks=LadyMoves.ground();play(attacks.get(combo++%attacks.size()));
 }
}
