package com.voidjam.wmc.port.dante;
import com.voidjam.wmc.port.epicfight.*;
import com.voidjam.wmc.port.epicfight.heartpiercer.*;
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
import reascer.wom.gameasset.WOMAnimations;
/** NPC decisions use the actual registered WMC/WOM/EF animations and colliders. */
public final class DantePatch extends HumanoidMobPatch<DanteEntity> {
 private AnimationAccessor<? extends StaticAnimation> current;
 private int recovery,combo,gunCombo,airPlan,defenseCooldown;
 private int clawCombo,roarCooldown;
 private boolean clawCounter;
 private boolean dodgeTaunted;
 private int targetId=-1,demonGround,demonAir;
 private String demonMove;
 private boolean demonCharge;
 private int sdtStrikes,sdtGroundChoices,landingTicks;
 private boolean sdtCounterPending,sdtCounterAttack;
 public DantePatch(){super(Factions.UNDEAD);}
 @Override protected void initAnimator(Animator animator){super.initAnimator(animator);commonAggresiveMobAnimatorInit(animator);}
 @Override public void updateMotion(boolean inaction){commonAggressiveMobUpdateMotion(inaction);}
 @Override public void setAIAsInfantry(boolean ranged){}
 @Override public void setAIAsMounted(Entity riding){}
 @Override public AttackResult tryHurt(DamageSource source,float amount){
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(original,source,amount);
        // END NEUTRAL BOSS PROVOCATION
        if(tryDodge(source,amount)||tryParry(source,amount))return AttackResult.missed(0);
        return super.tryHurt(source,amount);
 }
 /** Only a rejected incoming attack during the actual native Ender Step is a dodge success. */
 public boolean tryDodge(DamageSource source,float amount){
  if(!(original.level() instanceof ServerLevel)||!original.isAlive()||original.isTransitioning()||!(amount>0)
   ||source.getEntity()==null||source.getEntity()==original)return false;
  if(current==null)return false;
  if(current!=WOMAnimations.ENDERSTEP_FORWARD&&current!=WOMAnimations.ENDERSTEP_BACKWARD
   &&current!=WOMAnimations.ENDERSTEP_LEFT&&current!=WOMAnimations.ENDERSTEP_RIGHT)return false;
  var player=getAnimator().getPlayerFor(current);
  if(!player.getRealAnimation().equals(current)||player.isEnd()
   ||getEntityState().attackResult(source)!=AttackResult.ResultType.MISSED)return false;
  if(!dodgeTaunted){
   dodgeTaunted=true;
   original.say(DanteSounds.COME_AND_GET_ME.get());
  }
  return true;
 }
 public boolean tryParry(DamageSource source,float amount){
  if(!(original.level() instanceof ServerLevel server))return false;
  Vec3 position=source.getSourcePosition();
  boolean allowed=!sdtCounterAttack&&!sdtCounterPending&&original.isAlive()&&!original.isTransitioning()&&(original.phase()>=3||original.holdingSword())&&(!getEntityState().inaction()||(original.phase()>=3&&getEntityState().getLevel()==1))&&source.getEntity()!=original;
  boolean blockable=source.getEntity()!=null&&!source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)&&!source.is(DamageTypeTags.IS_FIRE)&&!source.is(DamageTypeTags.IS_EXPLOSION);
  double facing=position==null?-1:position.subtract(original.position()).normalize().dot(original.getViewVector(1));
  if(!original.combat().parry(amount,blockable,facing,allowed))return false;
  play(original.holdingSword()?Animations.LONGSWORD_GUARD_ACTIVE_HIT1:Animations.SWORD_GUARD_ACTIVE_HIT1);
  if(original.phase()==4){
   sdtCounterPending=true;
   original.setDeltaMovement(Vec3.ZERO);
  }
  playSound(SoundEvents.ANVIL_LAND,.5F,1.5F);
  original.say(DanteSounds.ROYAL_GUARD.get());
  server.sendParticles(ParticleTypes.CRIT,original.getX(),original.getY()+1,original.getZ(),12,.3,.3,.3,.1);
  return true;
 }
 private void play(AnimationAccessor<? extends StaticAnimation> animation){play(animation,0);}
 private void play(AnimationAccessor<? extends StaticAnimation> animation,float convert){
  demonMove=null;current=animation;original.getNavigation().stop();
  if(animation.get() instanceof yesman.epicfight.api.animation.types.AttackAnimation)original.combat().attackStarted(original.weapon());
  playAnimationSynchronized(animation,convert);
 }
 public void resetForTransformation(){clearSequence();sdtStrikes=0;sdtGroundChoices=0;landingTicks=0;recovery=40;defenseCooldown=0;playAnimationSynchronized(Animations.BIPED_IDLE,0);}
 public void clearSequence(){demonMove=null;current=null;original.combat().cancelStabs();combo=0;airPlan=0;clawCounter=false;sdtCounterPending=false;sdtCounterAttack=false;landingTicks=0;}
 public boolean canLoopStabs(){return original.combat().loopStabs(original.tickCount,original.isAlive()&&original.getTarget()!=null&&original.getTarget().isAlive()
  &&original.onGround()&&original.holdingSword()&&current==HeartpiercerAnimations.HEARTPIERCER);}
 public boolean requestEnderStep(int direction){
  boolean airborneSdt=original.phase()==4&&original.canSdtFly();
  if(!original.combat().step((original.onGround()||airborneSdt)&&!original.isTransitioning()
   &&!original.isPassenger()&&!original.isInWaterOrBubble()&&!original.isInLava()
   &&!getEntityState().inaction()&&(original.phase()!=4||current==null)))return false;
  var animation=switch(direction){case 0->WOMAnimations.ENDERSTEP_FORWARD;case 1->WOMAnimations.ENDERSTEP_BACKWARD;case 2->WOMAnimations.ENDERSTEP_LEFT;default->WOMAnimations.ENDERSTEP_RIGHT;};
  if(airborneSdt)original.setDeltaMovement(Vec3.ZERO);
  play(animation);dodgeTaunted=false;clawCounter=original.weapon()==DanteCombatState.Weapon.CLAWS;playSound(SoundEvents.ENDERMAN_TELEPORT,2,1);
  if(original.level() instanceof ServerLevel server)server.sendParticles(ParticleTypes.PORTAL,original.getX(),original.getY()+original.getBbHeight()*.5,original.getZ(),60,original.getBbWidth()/2,original.getBbHeight()*.5,original.getBbWidth()/2,.1);
  return true;
 }
 public boolean requestPhantomAscent(){
  if(!original.combat().ascent(original.onGround(),original.getDeltaMovement().y<0,!getEntityState().inaction()&&!original.isTransitioning()&&!original.isPassenger()&&!original.isInWaterOrBubble()&&!original.isInLava()))return false;
  original.launchAscent();play(Animations.BIPED_PHANTOM_ASCENT_FORWARD);return true;
 }
 @Override protected void serverTick(LivingEvent.LivingTickEvent event){
  super.serverTick(event);if(roarCooldown>0)--roarCooldown;if(recovery>0)--recovery;if(defenseCooldown>0)--defenseCooldown;
  var target=original.getTarget();int next=target==null?-1:target.getId();if(next!=targetId){setAttakTargetSync(target);targetId=next;}
  if(original.isTransitioning()){original.getNavigation().stop();return;}
  if(!original.isAlive()||target==null||!target.isAlive()){clearSequence();return;}
  if(current!=null){var player=getAnimator().getPlayerFor(current);
   boolean same=player.getRealAnimation().equals(current);
   if(same&&demonMove!=null){var follow=com.voidjam.wmc.port.vergil.DanteDemonRepertoire.continuation(demonMove,player.getElapsedTime(),demonCharge);
    if(follow!=null){playDemon(follow);return;}}
   // ServerAnimator puts EMPTY on its one shared player when a clip finishes;
   // getPlayerFor(current) is not a retained player for that finished clip.
   if(DantePhaseRules.attackEnded(same,player.getRealAnimation().equals(Animations.EMPTY_ANIMATION),player.isEnd())){
    sdtCounterAttack=false;
    original.combat().cancelStabs();demonMove=null;current=null;recovery=DantePhaseRules.recovery(original.phase());
   }else if(!same){clearSequence();recovery=original.phase()==4?0:10;}
  }
  if(original.phase()==4){
   // A dodge never cancels an attack windup here. A defensive dodge commits
   // Dante to an immediate counter instead of another evasive animation.
   if(defenseCooldown==0&&current==null&&!getEntityState().inaction()
      &&original.distanceToSqr(target)<16&&original.hasLineOfSight(target)){
    var attacker=EpicFightCapabilities.getEntityPatch(target,LivingEntityPatch.class);
    boolean windup=attacker!=null&&attacker.getEntityState().getLevel()==1;
    defenseCooldown=DantePhaseRules.defenseDecision(4);
    if(DantePhaseRules.sdtDefenseStep(true,sdtCounterPending,windup)
       &&requestEnderStep(2+original.getRandom().nextInt(2)))sdtCounterPending=true;
   }
   return;
  }
  if(airPlan>0){--airPlan;if(!original.onGround()&&original.getDeltaMovement().y<=0&&current==null&&requestPhantomAscent())airPlan=0;}
  if(defenseCooldown==0&&(current==null||(original.phase()==4&&current.get() instanceof yesman.epicfight.api.animation.types.AttackAnimation&&getEntityState().getLevel()==1))&&original.distanceToSqr(target)<16&&original.hasLineOfSight(target)){
   var attacker=EpicFightCapabilities.getEntityPatch(target,LivingEntityPatch.class);
   if(attacker!=null&&attacker.getEntityState().getLevel()>0&&attacker.getEntityState().getLevel()<3){defenseCooldown=DantePhaseRules.defenseDecision(original.phase());
    if(original.getRandom().nextInt(original.phase()>=3?1:original.phase()==2?2:3)==0)requestEnderStep(1+original.getRandom().nextInt(3));}
  }
 }
 public void chooseAttack(LivingEntity target){
  if(original.isTransitioning()||current!=null||recovery>0||getEntityState().inaction()||!original.hasLineOfSight(target))return;
  if(original.phase()==4){chooseSinDevilAttack(target);return;}
  var held=original.weapon();var selected=original.combat().select(held,original.distanceToSqr(target),false);
  if(held!=selected){original.equip(selected);combo=0;recovery=DantePhaseRules.recovery(original.phase());return;}
  if(airPlan>0)return;
  // In DT, reposition between attacks instead of standing still at pistol range.
  if(original.phase()>=2&&original.onGround()&&original.getRandom().nextInt(original.phase()>=3?3:5)==0){if(requestEnderStep(original.getRandom().nextInt(4)))return;}
  if(original.onGround()&&original.getRandom().nextInt(DantePhaseRules.jumpChance(original.phase()))==0){original.combatJump();airPlan=30;return;}
  if(selected==DanteCombatState.Weapon.PISTOLS){
   if(original.distanceToSqr(target)<=144&&original.getRandom().nextInt(4)==0)original.say(DanteSounds.JACKPOT.get());
   // Native server shooting emits LegacyEnderBullet; no vanilla hitscan fallback.
   if(!original.onGround())play(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT);
   else {var shots=java.util.List.of(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_2,LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_3,LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO);play(shots.get(gunCombo++%shots.size()));}
   return;
  }
  if(selected==DanteCombatState.Weapon.CLAWS){chooseClawAttack(target);return;}
  if(original.distanceToSqr(target)>9){if(original.getRandom().nextInt(3)==0)requestEnderStep(0);return;}
  if(original.onGround()&&original.getRandom().nextInt(original.phase()>=2?3:5)==0&&original.combat().beginStabs(original.tickCount)){play(HeartpiercerAnimations.HEARTPIERCER);return;}
  var swings=java.util.List.of(Animations.TACHI_AUTO1,Animations.GREATSWORD_AUTO2,LegacyCombatAnimations.TORMENT_AUTO_1,Animations.TACHI_AUTO1,
   LegacyCombatAnimations.RUINE_AUTO_2,RebellionAnimations.AGONY_AUTO_4,RebellionAnimations.RUINE_AUTO_4,LegacyCombatAnimations.AGONY_CLAWSTRIKE,LegacyCombatAnimations.HERRSCHER_AUSROTTUNG);
  play(swings.get(combo++%swings.size()));
 }
 /** Phase 4 has its own pursuit loop. Native attacks still own their motion and collision. */
 public void pursueSinDevil(LivingEntity target){
  if(!original.canSdtFly()){
   original.stopSdtFlight();
   if(current==null&&!getEntityState().inaction())original.getNavigation().moveTo(target,1.4);
   chooseAttack(target);return;
  }
  if(current!=null||getEntityState().inaction()){original.getNavigation().stop();return;}
  Vec3 offset=target.position().subtract(original.position());
  original.getLookControl().setLookAt(target,60,60);
  if(offset.horizontalDistanceSqr()>1e-6){
   float yaw=(float)Math.toDegrees(Math.atan2(-offset.x,offset.z));
   original.setYRot(yaw);original.setYBodyRot(yaw);original.setYHeadRot(yaw);
  }
  boolean aerial=!target.onGround()||DantePhaseRules.sdtAirPreferred(sdtStrikes);
  if(!aerial&&original.onGround()){
   original.stopSdtFlight();
   if(original.distanceToSqr(target)>9||!original.hasLineOfSight(target)){
    original.getNavigation().moveTo(target,1.45);
    // An unreachable ground path should turn into a flight approach.
    if(original.getNavigation().isDone())aerial=true;
   }
  }
  if(aerial||!original.onGround()){
   original.getNavigation().stop();
   original.setNoGravity(true);
   Vec3 horizontal=offset.multiply(1,0,1);
   double approach=Math.max(0,horizontal.length()-1.65);
   double altitude=target.getY()+(aerial?1.5:0);
   Vec3 desired=horizontal.normalize().scale(approach).add(0,altitude-original.getY(),0);
   Vec3 motion=desired.normalize().scale(DantePhaseRules.sdtFlightSpeed(desired.length()));
   if(!aerial&&Math.abs(altitude-original.getY())<=.25){
    // Gravity establishes real grounded contact for native ground-only clips.
    original.stopSdtFlight();
    motion=motion.add(0,-.12,0);
   }
   // Downward collision is desirable while landing; vanilla movement clips it to the floor.
   Vec3 probe=!aerial&&motion.y<0?motion.multiply(1,0,1):motion;
   if(!original.level().noCollision(original,original.getBoundingBox().move(probe))){
    Vec3 up=new Vec3(0,.32,0);
    Vec3 side=new Vec3(-motion.z,0,motion.x);
    if(original.level().noCollision(original,original.getBoundingBox().move(up)))motion=up;
    else if(original.level().noCollision(original,original.getBoundingBox().move(side)))motion=side;
    else if(original.level().noCollision(original,original.getBoundingBox().move(side.scale(-1))))motion=side.scale(-1);
    else motion=Vec3.ZERO;
   }
   original.setDeltaMovement(motion);original.hasImpulse=true;original.hurtMarked=true;
  }
  if(aerial&&original.onGround()&&original.getDeltaMovement().y>.05)return;
  if(!aerial&&!original.onGround()&&++landingTicks<16)return;
  landingTicks=0;
  chooseAttack(target);
 }

 private void chooseSinDevilAttack(LivingEntity target){
  double distance=original.distanceToSqr(target);
  if(distance>9){
   // Only occasional long-range gap closing; flight supplies ordinary pursuit.
   if(!sdtCounterPending&&DantePhaseRules.sdtClosingStep(distance)&&requestEnderStep(0))
    sdtCounterPending=true;
   return;
  }
  original.setDeltaMovement(Vec3.ZERO);
  boolean counter=sdtCounterPending;
  sdtCounterPending=false;
  sdtCounterAttack=counter;
  ++sdtStrikes;
  if(!original.onGround()){
   playDemon(com.voidjam.wmc.port.vergil.DanteDemonRepertoire.air(demonAir++));return;
  }
  if(sdtGroundChoices++%4==3){
   if(sdtGroundChoices%8==4&&original.combat().beginStabs(original.tickCount)){play(HeartpiercerAnimations.HEARTPIERCER);return;}
   var regular=java.util.List.of(Animations.TACHI_AUTO1,Animations.GREATSWORD_AUTO2,
     LegacyCombatAnimations.TORMENT_AUTO_1,LegacyCombatAnimations.RUINE_AUTO_2,
     RebellionAnimations.AGONY_AUTO_4,RebellionAnimations.RUINE_AUTO_4);
   play(regular.get(combo++%regular.size()));return;
  }
  playDemon(com.voidjam.wmc.port.vergil.DanteDemonRepertoire.ground(demonGround++));
 }
 private void playDemon(String id){play(com.voidjam.wmc.port.vergil.DanteDemonStyle.animation(id),com.voidjam.wmc.port.vergil.DanteDemonStyle.convert(id));demonMove=id;demonCharge=original.getRandom().nextBoolean();}
 @Override public float getModifiedBaseDamage(float baseDamage){return super.getModifiedBaseDamage(baseDamage)*(demonMove==null?1:com.voidjam.wmc.port.vergil.DanteDemonStyle.damage(demonMove));}
 @Override public void modifyLivingMotionByCurrentItem(boolean tracking){
  if(original.weapon()!=DanteCombatState.Weapon.CLAWS){super.modifyLivingMotionByCurrentItem(tracking);return;}
  // The weapon preset's ordinary living clips use the separate Claw_R armature.
  // Use Nightfall's own BIPED variants for this BIPED entity, then sync those exact entries.
  java.util.Map<yesman.epicfight.api.animation.LivingMotion,yesman.epicfight.api.asset.AssetAccessor<? extends StaticAnimation>> motions=new java.util.HashMap<>();
  motions.put(yesman.epicfight.api.animation.LivingMotions.IDLE,com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_IDLE);
  motions.put(yesman.epicfight.api.animation.LivingMotions.WALK,com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_WALK);
  motions.put(yesman.epicfight.api.animation.LivingMotions.CHASE,com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_RUN);
  motions.put(yesman.epicfight.api.animation.LivingMotions.RUN,com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_RUN);
  getAnimator().resetLivingAnimations();motions.forEach(getAnimator()::addLivingAnimation);
  if(!isLogicalClient()){
   var packet=new yesman.epicfight.network.server.SPChangeLivingMotion(original.getId());packet.putEntries(motions.entrySet());
   yesman.epicfight.network.EpicFightNetworkManager.sendToAllPlayerTrackingThisEntity(packet,original);
  }
 }
 private void chooseClawAttack(LivingEntity target){
  if(!original.onGround()){play(com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_AIRSLASH);return;}
  if(clawCounter||original.distanceToSqr(target)>9){boolean counter=clawCounter;clawCounter=false;play(com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_DASH,counter?-.1F:0);return;}
  if(roarCooldown==0&&original.getRandom().nextInt(8)==0){
   play(com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_BEASTROAR);roarCooldown=200;return;
  }
  var attacks=java.util.List.of(com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_AUTO1,com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_AUTO2,com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_AUTO3);
  play(attacks.get(clawCombo++%attacks.size()));
 }

 @Override public AttackResult attack(yesman.epicfight.world.damagesource.EpicFightDamageSource source,Entity target,net.minecraft.world.InteractionHand hand){
  AttackResult result=super.attack(source,target,hand);
  if(result.resultType.dealtDamage()&&current==com.hm.efn.gameasset.animations.EFNClawAnimations_N.NF_CLAW_BEASTROAR&&target instanceof LivingEntity victim){
   // Native Beastclaw hit event: a separate ordinary hit after contact, 10% lost HP, minimum 1 / cap 30.
   // Mob attribution replaces its player-only source; normal armor/Resistance remain active.
   victim.hurt(original.damageSources().mobAttack(original),DantePhaseRules.roarLostHealthDamage(victim.getMaxHealth(),victim.getHealth()));
  }
  if(demonMove!=null){var follow=com.voidjam.wmc.port.vergil.DanteDemonRepertoire.hitFollowUp(demonMove,result.resultType.dealtDamage());if(follow!=null)playDemon(follow);}
  return result;
 }

}
