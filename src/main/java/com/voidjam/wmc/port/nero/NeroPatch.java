package com.voidjam.wmc.port.nero;
import com.voidjam.wmc.port.epicfight.LegacyShootingAnimations;
import com.voidjam.wmc.port.epicfight.solar.RedQueenSolarSpecial;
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
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.*;
/** Native weapon and EF clip execution with server-owned NPC tactics. */
public final class NeroPatch extends HumanoidMobPatch<NeroEntity> {
 private AnimationAccessor<? extends StaticAnimation> current;
 private int recovery,combo,gunCombo,airPlan,defenseCooldown,targetId=-1;
 private DevilBringer bringer;
 public NeroPatch(){super(Factions.UNDEAD);}
 @Override protected void initAnimator(Animator animator){super.initAnimator(animator);commonAggresiveMobAnimatorInit(animator);}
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
  boolean allowed=original.isAlive()&&original.holdingSword()&&bringer==null&&(!getEntityState().inaction()||current==Animations.LONGSWORD_GUARD||current==Animations.LONGSWORD_GUARD_HIT||current==Animations.LONGSWORD_GUARD_ACTIVE_HIT1)&&source.getEntity()!=original;
  boolean blockable=source.getEntity()!=null&&!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)&&!source.is(DamageTypeTags.IS_FIRE)&&!source.is(DamageTypeTags.IS_EXPLOSION)&&!source.is(DamageTypeTags.BYPASSES_ARMOR);
  double facing=position==null?-1:position.subtract(original.position()).normalize().dot(original.getViewVector(1));
  var result=original.combat().defend(original.tickCount,amount,blockable,facing,allowed);
  if(result==NeroCombatState.Defense.NONE)return Block.NONE;
  if(result==NeroCombatState.Defense.BREAK){play(Animations.BIPED_HIT_LONG);recovery=20;return Block.NONE;}
  play(result==NeroCombatState.Defense.PARRY?Animations.LONGSWORD_GUARD_ACTIVE_HIT1:Animations.LONGSWORD_GUARD_HIT);
  playSound(SoundEvents.ANVIL_LAND,.5F,result==NeroCombatState.Defense.PARRY?1.5F:1F);
  server.sendParticles(ParticleTypes.CRIT,original.getX(),original.getY()+1,original.getZ(),12,.3,.3,.3,.1);
  return result==NeroCombatState.Defense.PARRY?Block.PARRY:Block.GUARD;
 }
 private void play(AnimationAccessor<? extends StaticAnimation> animation){current=animation;original.getNavigation().stop();playAnimationSynchronized(animation,0);}
 public void clearSequence(){if(bringer!=null)bringer.cancel();bringer=null;current=null;original.combat().clearGuard();combo=0;airPlan=0;}
 public boolean busy(){return bringer!=null||original.combat().guarding(original.tickCount)||current!=null||recovery>0;}
 public boolean requestStep(int direction){
  if(!original.combat().step(original.onGround()&&!original.isPassenger()&&!original.isInWaterOrBubble()&&!original.isInLava()&&!busy()&&!getEntityState().inaction()))return false;
  play(switch(direction){case 0->Animations.BIPED_STEP_FORWARD;case 1->Animations.BIPED_STEP_BACKWARD;case 2->Animations.BIPED_STEP_LEFT;default->Animations.BIPED_STEP_RIGHT;});return true;
 }
 public boolean requestGuard(){if(!original.combat().startGuard(original.tickCount,original.holdingSword()&&current==null&&bringer==null&&!getEntityState().inaction()))return false;play(Animations.LONGSWORD_GUARD);return true;}
 public boolean requestPhantomAscent(){
  if(!original.combat().ascent(original.onGround(),original.getDeltaMovement().y<0,!getEntityState().inaction()&&!busy()&&!original.isPassenger()&&!original.isInWaterOrBubble()&&!original.isInLava()))return false;
  original.launchAscent();play(Animations.BIPED_PHANTOM_ASCENT_FORWARD);return true;
 }
 public boolean requestBringer(LivingEntity target){
  boolean allowed=!busy()&&!getEntityState().inaction()&&target==original.getTarget()&&DevilBringer.canStart(original,this,target);
  if(!original.combat().beginBringer(allowed))return false;
  if(target.getId()!=targetId){setAttakTargetSync(target);targetId=target.getId();}
  bringer=new DevilBringer(original,this,target);original.getNavigation().stop();return true;
 }
 @Override protected void serverTick(LivingEvent.LivingTickEvent event){
  super.serverTick(event);if(recovery>0)--recovery;if(defenseCooldown>0)--defenseCooldown;
  var target=original.getTarget();int next=target==null?-1:target.getId();if(next!=targetId){setAttakTargetSync(target);targetId=next;clearSequence();}
  if(!original.isAlive()||target==null||!target.isAlive()||target.isRemoved()){clearSequence();return;}
  if(bringer!=null){if(getEntityState().inaction()){bringer.cancel();bringer=null;recovery=8;return;}original.getNavigation().stop();if(!bringer.tick()){bringer=null;recovery=8;}return;}
  if(current==Animations.LONGSWORD_GUARD&&!original.combat().guarding(original.tickCount)){current=null;playAnimationSynchronized(Animations.BIPED_IDLE,0);recovery=8;}
  if(current!=null&&current!=Animations.LONGSWORD_GUARD){var player=getAnimator().getPlayerFor(current);boolean same=player.getRealAnimation().equals(current);
   if(player.isEnd()||!same){
    if(!same&&!player.getRealAnimation().equals(Animations.EMPTY_ANIMATION)){original.combat().clearGuard();airPlan=0;}
    current=null;recovery=8;
    if(original.combat().guarding(original.tickCount)&&original.holdingSword()){play(Animations.LONGSWORD_GUARD);recovery=0;}
   }
  }
  if(airPlan>0){--airPlan;if(!original.onGround()&&original.getDeltaMovement().y<=0&&current==null&&requestPhantomAscent())airPlan=0;}
  if(defenseCooldown==0&&!busy()&&original.distanceToSqr(target)<36&&original.hasLineOfSight(target)){
   var attacker=EpicFightCapabilities.getEntityPatch(target,LivingEntityPatch.class);
   if(attacker!=null&&attacker.getEntityState().getLevel()>0&&attacker.getEntityState().getLevel()<3){defenseCooldown=15;if(original.holdingSword()&&original.getRandom().nextInt(3)!=0)requestGuard();else requestStep(1+original.getRandom().nextInt(3));}
  }
 }
 public void chooseAttack(LivingEntity target){
  if(busy()||getEntityState().inaction()||!original.hasLineOfSight(target))return;
  if(target.getId()!=targetId){setAttakTargetSync(target);targetId=target.getId();}
  // Grab can be used with either weapon. A missed reach still spends its cooldown.
  if(requestBringer(target))return;
  var selected=original.combat().select(original.weapon(),original.distanceToSqr(target),false);
  if(selected!=original.weapon()){original.equip(selected);combo=0;recovery=8;return;}
  if(airPlan>0)return;
  if(original.onGround()&&original.getRandom().nextInt(12)==0){original.combatJump();airPlan=30;return;}
  if(selected==NeroCombatState.Weapon.BLUE_ROSE){
   if(original.distanceToSqr(target)>256)return;
   if(!original.onGround())play(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT);
   else play(gunCombo++%2==0?LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT:LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1);
   return;
  }
  if(original.distanceToSqr(target)>16)return;
  if(!original.onGround()){play(NeroMoves.air());return;}
  if(original.distanceToSqr(target)>9){play(NeroMoves.dash());return;}
  if(original.getRandom().nextInt(8)==0&&original.combat().solar(true)){play(RedQueenSolarSpecial.BRASERO);return;}
  var attacks=NeroMoves.ground();play(attacks.get(combo++%attacks.size()));
 }
}
