package com.voidjam.wmc.port.lady;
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
public final class LadyEntity extends Monster {
 private final LadyCombatState combat=new LadyCombatState();
 private final ServerBossEvent boss=new ServerBossEvent(Component.literal("Lady"),BossEvent.BossBarColor.PURPLE,BossEvent.BossBarOverlay.PROGRESS);
 public LadyEntity(EntityType<? extends LadyEntity> type,Level level){super(type,level);xpReward=0;setPersistenceRequired();}
 public static AttributeSupplier.Builder attributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,700)
  .add(Attributes.MOVEMENT_SPEED,.3).add(Attributes.ARMOR,25).add(Attributes.ATTACK_DAMAGE,6)
  .add(Attributes.FOLLOW_RANGE,32).add(Attributes.KNOCKBACK_RESISTANCE,1).add(Attributes.ATTACK_KNOCKBACK,3);}
 public LadyCombatState combat(){return combat;}
 public float weaponDropChance(EquipmentSlot slot){return getEquipmentDropChance(slot);}
 public void equip(){if(level().isClientSide)return;setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(WMCContentPort.KALINA_ANN.get()));setItemSlot(EquipmentSlot.OFFHAND,ItemStack.EMPTY);setDropChance(EquipmentSlot.MAINHAND,0);setDropChance(EquipmentSlot.OFFHAND,0);}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(1,new LadyCombatGoal(this));goalSelector.addGoal(4,new RandomLookAroundGoal(this));targetSelector.addGoal(1,new com.voidjam.wmc.port.boss.ProvokedPlayerGoal(this));}
 @Override public boolean removeWhenFarAway(double distance){return false;}
 @Override public boolean isPushable(){return false;}
 @Override public boolean hurt(DamageSource source,float amount){
        // BEGIN NEUTRAL BOSS PROVOCATION
        com.voidjam.wmc.port.boss.BossProvocation.hit(this,source,amount);
        // END NEUTRAL BOSS PROVOCATION
if(!level().isClientSide){
  var patch=EpicFightCapabilities.getEntityPatch(this,LadyPatch.class);if(patch!=null&&patch.defend(source,amount).blocked())return false;
 }return super.hurt(source,amount);}
 @Override public void tick(){super.tick();if(!level().isClientSide){if(isAlive()&&getMainHandItem().isEmpty())equip();combat.tick(tickCount);boss.setName(getName());boss.setProgress(Math.max(0,getHealth()/getMaxHealth()));}}
 @Override public void startSeenByPlayer(ServerPlayer p){super.startSeenByPlayer(p);boss.addPlayer(p);}
 @Override public void stopSeenByPlayer(ServerPlayer p){super.stopSeenByPlayer(p);boss.removePlayer(p);}
 @Override public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag){super.addAdditionalSaveData(tag);var s=combat.save();tag.putInt("LadyDodges",s.dodges());tag.putInt("LadyParries",s.parries());tag.putFloat("LadyStamina",s.stamina());tag.putBoolean("LadyNextRoll",s.nextRoll());}
 @Override public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag){super.readAdditionalSaveData(tag);combat.restore(new LadyCombatState.Saved(tag.getInt("LadyDodges"),tag.getInt("LadyParries"),tag.contains("LadyStamina")?tag.getFloat("LadyStamina"):100,tag.getBoolean("LadyNextRoll")));}
 @Override public void die(DamageSource source){var patch=EpicFightCapabilities.getEntityPatch(this,LadyPatch.class);if(patch!=null)patch.clearSequence();boss.removeAllPlayers();super.die(source);}
 @Override public void remove(RemovalReason reason){var patch=EpicFightCapabilities.getEntityPatch(this,LadyPatch.class);if(patch!=null)patch.clearSequence();boss.removeAllPlayers();super.remove(reason);}
}
