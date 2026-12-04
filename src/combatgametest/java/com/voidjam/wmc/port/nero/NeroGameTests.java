package com.voidjam.wmc.port.nero;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.nbt.CompoundTag;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class NeroGameTests {
 @GameTest(template="empty") public static void healthGearAndReload(GameTestHelper h){
  var boss=NeroEntities.NERO.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);boss.equip(NeroCombatState.Weapon.RED_QUEEN);h.getLevel().addFreshEntity(boss);
  h.assertTrue(boss.getMaxHealth()==700&&boss.getHealth()==700,"Exactly 700 HP");h.assertTrue(EpicFightCapabilities.getEntityPatch(boss,NeroPatch.class)!=null,"Nero patch attached");
  boss.equip(NeroCombatState.Weapon.BLUE_ROSE);h.assertTrue(boss.getMainHandItem().is(WMCContentPort.BLUE_ROSE.get())&&boss.getOffhandItem().isEmpty(),"Blue Rose gear");h.assertTrue(boss.weaponDropChance(EquipmentSlot.MAINHAND)==0,"No weapon drop");
  boss.setHealth(350);var tag=new CompoundTag();boss.saveWithoutId(tag);var copy=NeroEntities.NERO.get().create(h.getLevel());copy.load(tag);h.assertTrue(copy.getHealth()==350&&copy.weapon()==NeroCombatState.Weapon.BLUE_ROSE,"Health and gear persisted");boss.discard();copy.discard();h.succeed();
 }
 @GameTest(template="empty") public static void guardParryPreserveResistance(GameTestHelper h){
  var boss=NeroEntities.NERO.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setYRot(0);boss.setNoAi(true);boss.equip(NeroCombatState.Weapon.RED_QUEEN);h.getLevel().addFreshEntity(boss);
  var attacker=net.minecraft.world.entity.EntityType.ZOMBIE.create(h.getLevel());attacker.moveTo(boss.position().add(0,0,2));attacker.setNoAi(true);h.getLevel().addFreshEntity(attacker);attacker.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,200,20));
  var patch=EpicFightCapabilities.getEntityPatch(boss,NeroPatch.class);patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION,false);h.assertTrue(patch.requestGuard(),"Guard activates");
  h.assertTrue(patch.defend(attacker.damageSources().mobAttack(attacker),10)==NeroPatch.Block.PARRY,"Active guard window parries");h.assertTrue(attacker.getEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE).getAmplifier()==20,"Parry retains Resistance 20");boss.discard();attacker.discard();h.succeed();
 }
 @GameTest(template="empty") public static void bringerReachesThenPullsAndRejectsWall(GameTestHelper h){
  var boss=NeroEntities.NERO.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);boss.equip(NeroCombatState.Weapon.RED_QUEEN);h.getLevel().addFreshEntity(boss);
  var victim=net.minecraft.world.entity.EntityType.ZOMBIE.create(h.getLevel());victim.moveTo(boss.position().add(0,0,6));victim.setNoAi(true);h.getLevel().addFreshEntity(victim);boss.setTarget(victim);var patch=EpicFightCapabilities.getEntityPatch(boss,NeroPatch.class);
  h.assertTrue(DevilBringer.canStart(boss,patch,victim),"Clear six-block grab accepted");var grab=new DevilBringer(boss,patch,victim);for(int i=0;i<12;i++)h.assertTrue(grab.tick(),"Reach and contact continue");h.assertTrue(victim.getDeltaMovement().z<0,"Victim pulled toward Nero");
  var wall=net.minecraft.core.BlockPos.containing(boss.position().add(0,1,3));for(int x=-1;x<=1;x++)for(int y=-1;y<=1;y++)h.getLevel().setBlockAndUpdate(wall.offset(x,y,0),net.minecraft.world.level.block.Blocks.STONE.defaultBlockState());h.assertTrue(!grab.tick(),"Wall stops existing pull");h.assertTrue(!DevilBringer.canStart(boss,patch,victim),"Wall blocks new grab");boss.discard();victim.discard();h.succeed();
 }
}
