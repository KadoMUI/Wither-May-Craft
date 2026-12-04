package com.voidjam.wmc.port.nero;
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
public final class NeroEntity extends Monster {
 private final NeroCombatState combat=new NeroCombatState();
 private final ServerBossEvent boss=new ServerBossEvent(Component.literal("Nero"),BossEvent.BossBarColor.BLUE,BossEvent.BossBarOverlay.PROGRESS);
 public NeroEntity(EntityType<? extends NeroEntity> type,Level level){super(type,level);xpReward=0;setPersistenceRequired();}
 public static AttributeSupplier.Builder attributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,700)
  .add(Attributes.MOVEMENT_SPEED,.3).add(Attributes.ARMOR,25).add(Attributes.ATTACK_DAMAGE,6)
  .add(Attributes.FOLLOW_RANGE,32).add(Attributes.KNOCKBACK_RESISTANCE,1).add(Attributes.ATTACK_KNOCKBACK,3);}
 public NeroCombatState combat(){return combat;}
 public NeroCombatState.Weapon weapon(){return getMainHandItem().is(WMCContentPort.BLUE_ROSE.get())?NeroCombatState.Weapon.BLUE_ROSE:NeroCombatState.Weapon.RED_QUEEN;}
 public boolean holdingSword(){return getMainHandItem().is(WMCContentPort.RED_QUEEN.get());}
 public float weaponDropChance(EquipmentSlot slot){return getEquipmentDropChance(slot);}
 public void equip(NeroCombatState.Weapon weapon){if(level().isClientSide)return;setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(weapon==NeroCombatState.Weapon.BLUE_ROSE?WMCContentPort.BLUE_ROSE.get():WMCContentPort.RED_QUEEN.get()));setItemSlot(EquipmentSlot.OFFHAND,ItemStack.EMPTY);setDropChance(EquipmentSlot.MAINHAND,0);setDropChance(EquipmentSlot.OFFHAND,0);}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(1,new NeroCombatGoal(this));goalSelector.addGoal(4,new RandomLookAroundGoal(this));targetSelector.addGoal(1,new com.voidjam.wmc.port.boss.ProvokedPlayerGoal(this));}
 @Override public boolean removeWhenFarAway(double distance){return false;}
 @Override public boolean isPushable(){return false;}
 public void combatJump(){if(onGround()){jumpFromGround();combat.groundJump();}}
 public void launchAscent(){var v=getDeltaMovement();setDeltaMovement(v.x,.6D+getJumpBoostPower(),v.z);hasImpulse=true;}
 @Override public boolean hurt(DamageSource source,float amount){
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(this,source,amount);
        // END NEUTRAL BOSS PROVOCATION
if(!level().isClientSide){
  if(source.is(net.minecraft.tags.DamageTypeTags.IS_FALL)&&combat.protectFall(amount))return false;
  var patch=EpicFightCapabilities.getEntityPatch(this,NeroPatch.class);if(patch!=null&&patch.defend(source,amount).blocked())return false;
 }return super.hurt(source,amount);}
 @Override public void tick(){super.tick();if(!level().isClientSide){if(isAlive()&&getMainHandItem().isEmpty())equip(NeroCombatState.Weapon.RED_QUEEN);combat.tick(tickCount,onGround()&&getDeltaMovement().y<=0);boss.setName(getName());boss.setProgress(Math.max(0,getHealth()/getMaxHealth()));}}
 @Override public void startSeenByPlayer(ServerPlayer p){super.startSeenByPlayer(p);boss.addPlayer(p);}
 @Override public void stopSeenByPlayer(ServerPlayer p){super.stopSeenByPlayer(p);boss.removePlayer(p);}
 @Override public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag){super.addAdditionalSaveData(tag);var s=combat.save();tag.putInt("NeroSwaps",s.swaps());tag.putInt("NeroSteps",s.steps());tag.putInt("NeroParries",s.parries());tag.putInt("NeroBringer",s.bringer());tag.putInt("NeroSolar",s.solar());tag.putInt("NeroJumps",s.jumps());tag.putFloat("NeroStamina",s.stamina());tag.putBoolean("NeroProtectFall",s.protect());}
 @Override public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag){super.readAdditionalSaveData(tag);combat.restore(new NeroCombatState.Saved(tag.getInt("NeroSwaps"),tag.getInt("NeroSteps"),tag.getInt("NeroParries"),tag.getInt("NeroBringer"),tag.getInt("NeroSolar"),tag.getInt("NeroJumps"),tag.contains("NeroStamina")?tag.getFloat("NeroStamina"):100,tag.getBoolean("NeroProtectFall")));}
 @Override public void die(DamageSource source){var patch=EpicFightCapabilities.getEntityPatch(this,NeroPatch.class);if(patch!=null)patch.clearSequence();boss.removeAllPlayers();super.die(source);}
 @Override public void remove(RemovalReason reason){var patch=EpicFightCapabilities.getEntityPatch(this,NeroPatch.class);if(patch!=null)patch.clearSequence();boss.removeAllPlayers();super.remove(reason);}
}
