package com.voidjam.wmc.port.epicfight;
import com.voidjam.wmc.port.dante.*;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.nbt.CompoundTag;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class DanteGameTests {
 @GameTest(template="empty") public static void humanDimensionsRefreshAcrossEveryPhaseAndReload(GameTestHelper h){
  var boss=DanteEntities.DANTE.get().create(h.getLevel());
  boss.setNoAi(true);boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));
  h.getLevel().addFreshEntity(boss);
  for(int phase:new int[]{1,2,3,4,1}){
   var tag=new net.minecraft.nbt.CompoundTag();boss.saveWithoutId(tag);tag.putInt("DantePhase",phase);
   boss.readAdditionalSaveData(tag);
   float width=phase==2?.96F:phase==4?1.87F:.95F,height=phase==2?2.08F:phase==4?2.76F:2.04F;
   h.assertTrue(Math.abs(boss.getBbWidth()-width)<1e-6&&Math.abs(boss.getBbHeight()-height)<1e-6,
    "Each phase selects its fitted custom model dimensions");
   var restored=DanteEntities.DANTE.get().create(h.getLevel());restored.load(tag);
   h.assertTrue(Math.abs(restored.getBbWidth()-width)<1e-6&&Math.abs(restored.getBbHeight()-height)<1e-6,
    "Reloaded phase selects matching model dimensions");restored.discard();
  }
  boss.discard();h.succeed();
 }

 @GameTest(template="empty") public static void bossHealthWeaponSwitchAndReload(GameTestHelper h){
  var boss=DanteEntities.DANTE.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);
  boss.equip(DanteCombatState.Weapon.REBELLION);h.getLevel().addFreshEntity(boss);
  h.assertTrue(boss.getMaxHealth()==500&&boss.getHealth()==500,"First-phase Vergil health");
  h.assertTrue(EpicFightCapabilities.getEntityPatch(boss,DantePatch.class)!=null,"Dante mob patch attached");
  h.assertTrue(boss.getMainHandItem().is(WMCContentPort.REBELLION.get())&&boss.getOffhandItem().isEmpty(),"Rebellion equipment");
  boss.equip(DanteCombatState.Weapon.PISTOLS);
  h.assertTrue(boss.getMainHandItem().is(WMCContentPort.IVORY.get())&&boss.getOffhandItem().is(WMCContentPort.EBONY.get()),"Actual dual pistols");
  h.assertTrue(boss.weaponDropChance(EquipmentSlot.MAINHAND)==0&&boss.weaponDropChance(EquipmentSlot.OFFHAND)==0,"No weapon drops");
  boss.setHealth(250);var tag=new CompoundTag();boss.saveWithoutId(tag);
  var copy=DanteEntities.DANTE.get().create(h.getLevel());copy.load(tag);
  h.assertTrue(copy.getHealth()==250&&copy.weapon()==DanteCombatState.Weapon.PISTOLS,"Health and equipment survive reload");
  boss.discard();copy.discard();h.succeed();
 }
 @GameTest(template="empty") public static void phantomAscentDoesNotGrantThirdJump(GameTestHelper h){
  var boss=DanteEntities.DANTE.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,4,2)));boss.equip(DanteCombatState.Weapon.REBELLION);boss.setNoAi(true);h.getLevel().addFreshEntity(boss);
  var patch=EpicFightCapabilities.getEntityPatch(boss,DantePatch.class);h.assertTrue(patch!=null,"Mob patch attached");
  boss.setOnGround(true);boss.combatJump();boss.setOnGround(false);boss.setDeltaMovement(.1,-.01,.2);
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION,false);
  h.assertTrue(patch.requestPhantomAscent(),"Extra jump accepted");
  h.assertTrue(Math.abs(boss.getDeltaMovement().y-.6)<1e-6,"Native jump impulse");
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION,false);
  h.assertTrue(!patch.requestPhantomAscent(),"Third jump rejected");
  boss.discard();h.succeed();
 }
 @GameTest(template="empty") public static void parryPreservesAttackerResistance(GameTestHelper h){
  var boss=DanteEntities.DANTE.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setYRot(0);boss.equip(DanteCombatState.Weapon.REBELLION);boss.setNoAi(true);h.getLevel().addFreshEntity(boss);
  var attacker=net.minecraft.world.entity.EntityType.ZOMBIE.create(h.getLevel());attacker.moveTo(boss.position().add(0,0,2));attacker.setNoAi(true);h.getLevel().addFreshEntity(attacker);
  attacker.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,200,20));
  var patch=EpicFightCapabilities.getEntityPatch(boss,DantePatch.class);h.assertTrue(patch!=null,"Mob patch attached");
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION,false);
  h.assertTrue(patch.tryParry(boss.damageSources().mobAttack(attacker),4),"Front attack parried");
  h.assertTrue(attacker.getEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE)!=null&&attacker.getEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE).getAmplifier()==20,"Resistance retained");
  h.assertTrue(!patch.tryParry(boss.damageSources().mobAttack(attacker),4),"Cooldown prevents repeated parry");
  boss.discard();attacker.discard();h.succeed();
 }

 @GameTest(template="empty") public static void secondPhaseRefillsOnceAndPersistsExactSpeedBoost(GameTestHelper h){
  var boss=DanteEntities.DANTE.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.equip(DanteCombatState.Weapon.REBELLION);boss.setNoAi(true);h.getLevel().addFreshEntity(boss);
  double speed=boss.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
  boss.setHealth(0);boss.die(boss.damageSources().generic());
  h.assertTrue(boss.phase()==2&&boss.isAlive()&&boss.getHealth()==500&&boss.getMaxHealth()==500,"First defeat becomes 500 HP Devil Trigger");
  h.assertTrue(Math.abs(boss.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED)-speed*1.1)<1e-9,"Exactly ten percent speed boost");
  var tag=new CompoundTag();boss.saveWithoutId(tag);var copy=DanteEntities.DANTE.get().create(h.getLevel());copy.load(tag);copy.load(tag);
  h.assertTrue(copy.phase()==2&&copy.getHealth()==500,"Second phase persists");
  h.assertTrue(Math.abs(copy.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED)-speed*1.1)<1e-9,"Reload never stacks speed boost");
  var victim=net.minecraft.world.entity.EntityType.ZOMBIE.create(h.getLevel());
  var event=new net.minecraftforge.event.entity.living.LivingHurtEvent(victim,boss.damageSources().mobAttack(boss),10);
  DanteDamageBoost.damage(event);h.assertTrue(Math.abs(event.getAmount()-11)<1e-6,"Exactly ten percent outgoing damage");
  var bullet=new com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet(LegacyEntities.LEGACY_ENDERBLAST.get(),h.getLevel());bullet.setOwner(boss);
  var source=new yesman.epicfight.world.damagesource.EpicFightDamageSource(h.getLevel().registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE).getHolderOrThrow(com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet.DAMAGE_TYPE),bullet,boss,null);
  var shot=new net.minecraftforge.event.entity.living.LivingHurtEvent(victim,source,7);DanteDamageBoost.damage(shot);
  h.assertTrue(Math.abs(shot.getAmount()-7.7F)<1e-6,"Fixed damage native bullets receive the same boost");
  copy.setHealth(0);copy.die(copy.damageSources().generic());
  h.assertTrue(copy.phase()==3&&copy.getHealth()==500&&copy.getMainHandItem().is(WMCContentPort.DEVIL_SWORD_DANTE.get()),"Second defeat refills Phase 3 with DSD");
  h.assertTrue(Math.abs(copy.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED)-speed*1.1)<1e-9,"Phase 3 keeps Phase 2 speed");
  copy.equip(DanteCombatState.Weapon.CLAWS);h.assertTrue(copy.getMainHandItem().is(com.hm.efn.registries.EFNItem.NF_CLAW.get())&&copy.getOffhandItem().isEmpty(),"Actual native claws");
  var thirdTag=new CompoundTag();copy.saveWithoutId(thirdTag);copy.load(thirdTag);
  h.assertTrue(copy.phase()==3&&copy.weapon()==DanteCombatState.Weapon.CLAWS,"Phase 3 and claws survive reload");
  copy.setHealth(0);copy.die(copy.damageSources().generic());
  h.assertTrue(copy.phase()==4&&copy.getHealth()==500&&copy.weapon()==DanteCombatState.Weapon.DSD,"Third defeat becomes SDT with DSD");
  for(var weapon:DanteCombatState.Weapon.values()){
   copy.equip(weapon);h.assertTrue(copy.weapon()==DanteCombatState.Weapon.DSD&&copy.getOffhandItem().isEmpty(),"SDT cannot equip guns/claws/Rebellion");
  }
  var fourthTag=new CompoundTag();copy.saveWithoutId(fourthTag);copy.load(fourthTag);copy.load(fourthTag);
  h.assertTrue(copy.phase()==4&&copy.getHealth()==500&&copy.weapon()==DanteCombatState.Weapon.DSD,"SDT persists");
  h.assertTrue(Math.abs(copy.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED)-speed*1.2)<1e-9,"Exact non-stacking cumulative SDT speed");
  var sdtHit=new net.minecraftforge.event.entity.living.LivingHurtEvent(victim,copy.damageSources().mobAttack(copy),10);
  DanteDamageBoost.damage(sdtHit);h.assertTrue(Math.abs(sdtHit.getAmount()-12)<1e-6,"SDT twenty percent outgoing damage");
  copy.setHealth(0);copy.die(copy.damageSources().generic());h.assertTrue(copy.getHealth()==0&&!copy.isAlive(),"Fourth defeat ends the encounter");
  boss.discard();copy.discard();victim.discard();bullet.discard();h.succeed();
 }

}
