package com.voidjam.wmc.port.dante;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
public final class DanteEntity extends Monster {
 private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> PHASE=net.minecraft.network.syncher.SynchedEntityData.defineId(DanteEntity.class,net.minecraft.network.syncher.EntityDataSerializers.INT);
 private static final java.util.UUID DT_SPEED=java.util.UUID.fromString("b3a866f5-bff9-445e-91ba-9409adff73f1");
 private int transitionTicks;
 private boolean modelDimensionsReady;
 @Override public EntityDimensions getDimensions(Pose pose){
  return modelDimensionsReady
   ?EntityDimensions.scalable(DanteModelRules.width(phase()),DanteModelRules.height(phase())):super.getDimensions(pose);
 }
 @Override public void onSyncedDataUpdated(net.minecraft.network.syncher.EntityDataAccessor<?> key){
  super.onSyncedDataUpdated(key);
  if(modelDimensionsReady&&PHASE.equals(key))refreshDimensions();
 }
 @Override protected void defineSynchedData(){super.defineSynchedData();entityData.define(PHASE,1);}
 public int phase(){return entityData.get(PHASE);}
 public boolean isTransitioning(){return transitionTicks>0;}
 private void applyPhase(){
  combat.phase(phase());var speed=getAttribute(Attributes.MOVEMENT_SPEED);
  speed.removeModifier(DT_SPEED);
  if(phase()>=2)speed.addTransientModifier(new AttributeModifier(DT_SPEED,"Dante Devil Trigger speed",DantePhaseRules.speedBonus(phase()),AttributeModifier.Operation.MULTIPLY_TOTAL));
 }
 @Override public void die(DamageSource source){
  if(!level().isClientSide&&DantePhaseRules.transform(phase(),source.is(net.minecraft.world.damagesource.DamageTypes.GENERIC_KILL))){
   entityData.set(PHASE,phase()+1);applyPhase();if(phase()>=3)equip(DanteCombatState.Weapon.DSD);setHealth(getMaxHealth());deathTime=0;transitionTicks=40;
   getNavigation().stop();var patch=EpicFightCapabilities.getEntityPatch(this,DantePatch.class);if(patch!=null)patch.resetForTransformation();
   if(level() instanceof net.minecraft.server.level.ServerLevel server)server.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,getX(),getY()+1,getZ(),60,.4,.8,.4,.05);
   return;
  }
  super.die(source);
 }
 private final DanteCombatState combat=new DanteCombatState();
 private final ServerBossEvent boss=new ServerBossEvent(Component.literal("Dante"),BossEvent.BossBarColor.RED,BossEvent.BossBarOverlay.PROGRESS);
 public DanteEntity(EntityType<? extends DanteEntity> type,Level level){super(type,level);xpReward=0;setPersistenceRequired();modelDimensionsReady=true;refreshDimensions();}
 public static AttributeSupplier.Builder attributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,500)
  .add(Attributes.MOVEMENT_SPEED,.3).add(Attributes.ARMOR,25).add(Attributes.ATTACK_DAMAGE,6)
  .add(Attributes.FOLLOW_RANGE,32).add(Attributes.KNOCKBACK_RESISTANCE,1).add(Attributes.ATTACK_KNOCKBACK,3);}
 public DanteCombatState combat(){return combat;}
 public float weaponDropChance(EquipmentSlot slot){return getEquipmentDropChance(slot);}
 public DanteCombatState.Weapon weapon(){
  var held=getMainHandItem();if(held.is(WMCContentPort.IVORY.get()))return DanteCombatState.Weapon.PISTOLS;
  if(held.is(WMCContentPort.DEVIL_SWORD_DANTE.get()))return DanteCombatState.Weapon.DSD;
  if(held.is(com.hm.efn.registries.EFNItem.NF_CLAW.get()))return DanteCombatState.Weapon.CLAWS;
  return DanteCombatState.Weapon.REBELLION;
 }
 public boolean holdingSword(){return weapon()==DanteCombatState.Weapon.REBELLION||weapon()==DanteCombatState.Weapon.DSD;}
 public void equip(DanteCombatState.Weapon weapon){
  if(level().isClientSide)return;
  if(phase()==4)weapon=DanteCombatState.Weapon.DSD;
  if(phase()<3&&(weapon==DanteCombatState.Weapon.DSD||weapon==DanteCombatState.Weapon.CLAWS))weapon=DanteCombatState.Weapon.REBELLION;
  if(phase()==3&&weapon==DanteCombatState.Weapon.REBELLION)weapon=DanteCombatState.Weapon.DSD;
  var item=switch(weapon){case PISTOLS->WMCContentPort.IVORY.get();case DSD->WMCContentPort.DEVIL_SWORD_DANTE.get();case CLAWS->com.hm.efn.registries.EFNItem.NF_CLAW.get();default->WMCContentPort.REBELLION.get();};
  setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(item));
  setItemSlot(EquipmentSlot.OFFHAND,weapon==DanteCombatState.Weapon.PISTOLS?new ItemStack(WMCContentPort.EBONY.get()):ItemStack.EMPTY);
  setDropChance(EquipmentSlot.MAINHAND,0);setDropChance(EquipmentSlot.OFFHAND,0);
 }
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(1,new DanteCombatGoal(this));goalSelector.addGoal(4,new RandomLookAroundGoal(this));
  targetSelector.addGoal(1,new com.voidjam.wmc.port.boss.ProvokedPlayerGoal(this));}
 @Override public boolean removeWhenFarAway(double distance){return false;}
 @Override public boolean isPushable(){return false;}
 public void combatJump(){if(onGround()){jumpFromGround();combat.groundJump();}}
 public boolean canSdtFly(){return phase()==4&&isAlive()&&!isTransitioning()&&!isPassenger()&&!isInWaterOrBubble()&&!isInLava();}
 public void stopSdtFlight(){if(phase()==4){setNoGravity(false);}}
 @Override public boolean causeFallDamage(float distance,float multiplier,DamageSource source){
  return phase()!=4&&super.causeFallDamage(distance,multiplier,source);
 }
 public void launchAscent(){var v=getDeltaMovement();setDeltaMovement(v.x,.6D+getJumpBoostPower(),v.z);hasImpulse=true;}
 public void say(net.minecraft.sounds.SoundEvent sound){
  if(!level().isClientSide)level().playSound(null,getX(),getY(),getZ(),sound,net.minecraft.sounds.SoundSource.HOSTILE,1.3F,1F);
 }
 @Override public boolean hurt(DamageSource source,float amount){
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(this,source,amount);
        // END NEUTRAL BOSS PROVOCATION

  if(!level().isClientSide){if(isTransitioning()&&!source.is(net.minecraft.world.damagesource.DamageTypes.GENERIC_KILL))return false;
   if(source.is(net.minecraft.tags.DamageTypeTags.IS_FALL)&&combat.protectFall(amount))return false;
   var patch=EpicFightCapabilities.getEntityPatch(this,DantePatch.class);if(patch!=null&&(patch.tryDodge(source,amount)||patch.tryParry(source,amount)))return false;}
  return super.hurt(source,amount);
 }
 @Override public void tick(){super.tick();if(!level().isClientSide){
  if(isAlive()&&(getMainHandItem().isEmpty()||(phase()==4&&(weapon()!=DanteCombatState.Weapon.DSD||!getOffhandItem().isEmpty()))))equip(DanteCombatState.Weapon.REBELLION);
  if(phase()==4&&(!canSdtFly()||getTarget()==null||!getTarget().isAlive()))stopSdtFlight();
  if(transitionTicks>0)--transitionTicks;
  combat.tick(onGround()&&getDeltaMovement().y<=0);boss.setName(Component.literal(getName().getString()+" — "+(phase()==4?"Sin Devil Trigger":phase()==2?"Devil Trigger":phase()==3?"Phase 3":"Phase 1")+" / 4"));boss.setProgress(Math.max(0,getHealth()/getMaxHealth()));}}
 @Override public void startSeenByPlayer(ServerPlayer player){super.startSeenByPlayer(player);boss.addPlayer(player);}
 @Override public void stopSeenByPlayer(ServerPlayer player){super.stopSeenByPlayer(player);boss.removePlayer(player);}
 @Override public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag){super.addAdditionalSaveData(tag);tag.putInt("DanteMeleeAttacks",combat.meleeAttacks());tag.putInt("DantePhase",phase());tag.putInt("DanteTransition",transitionTicks);var state=combat.save();
  tag.putInt("DanteSwapCooldown",state.swaps());tag.putInt("DanteStepCooldown",state.steps());tag.putInt("DanteParryCooldown",state.parries());
  tag.putInt("DanteStabsCooldown",state.stabs());tag.putInt("DanteJumps",state.jumps());tag.putBoolean("DanteProtectFall",state.protect());}
 @Override public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag){super.readAdditionalSaveData(tag);entityData.set(PHASE,DantePhaseRules.normalize(tag.getInt("DantePhase")));transitionTicks=Math.max(0,Math.min(40,tag.getInt("DanteTransition")));
  combat.restore(new DanteCombatState.Saved(tag.getInt("DanteSwapCooldown"),tag.getInt("DanteStepCooldown"),tag.getInt("DanteParryCooldown"),tag.getInt("DanteStabsCooldown"),tag.getInt("DanteJumps"),tag.getBoolean("DanteProtectFall")));applyPhase();combat.restoreMeleeAttacks(tag.getInt("DanteMeleeAttacks"));if(phase()==4||(phase()==3&&getMainHandItem().is(WMCContentPort.REBELLION.get())))equip(DanteCombatState.Weapon.DSD);}
 @Override public void remove(RemovalReason reason){boss.removeAllPlayers();super.remove(reason);}
}
