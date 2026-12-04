package com.voidjam.wmc.port.lady;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.boss.BossProvocation;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.util.FakePlayerFactory;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class LadyGameTests {
 @GameTest(template="empty") public static void healthEquipmentAndRetaliation(GameTestHelper h){
  var boss=LadyEntities.LADY.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);boss.equip();h.getLevel().addFreshEntity(boss);
  h.assertTrue(boss.getHealth()==700&&boss.getMaxHealth()==700,"700 HP");h.assertTrue(boss.getMainHandItem().is(WMCContentPort.KALINA_ANN.get())&&boss.getOffhandItem().isEmpty(),"Kalina-Ann I only");h.assertTrue(EpicFightCapabilities.getEntityPatch(boss,LadyPatch.class)!=null,"Lady EF patch attached");
  var player=FakePlayerFactory.getMinecraft(h.getLevel());player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);player.setHealth(20);player.moveTo(boss.position().add(0,0,2));
  BossProvocation.refresh(boss);h.assertTrue(boss.getTarget()==null,"Nearby player never acquired");BossProvocation.hit(boss,player.damageSources().playerAttack(player),10);BossProvocation.refresh(boss);h.assertTrue(boss.getTarget()==player,"Player attack provokes");
  var tag=new CompoundTag();boss.saveWithoutId(tag);var copy=LadyEntities.LADY.get().create(h.getLevel());copy.load(tag);h.assertTrue(BossProvocation.provokedBy(copy,player),"Grudge persists across save/load");
  player.setHealth(0);BossProvocation.refresh(boss);h.assertTrue(boss.getTarget()==null&&!BossProvocation.provokedBy(boss,player),"Killed player forgiven, boss returns neutral");player.setHealth(20);boss.discard();copy.discard();h.succeed();
 }
 @GameTest(template="empty") public static void npcAndProjectileProvocation(GameTestHelper h){
  var boss=LadyEntities.LADY.get().create(h.getLevel());boss.setNoAi(true);h.getLevel().addFreshEntity(boss);var zombie=net.minecraft.world.entity.EntityType.ZOMBIE.create(h.getLevel());h.getLevel().addFreshEntity(zombie);
  BossProvocation.hit(boss,zombie.damageSources().mobAttack(zombie),5);BossProvocation.refresh(boss);h.assertTrue(boss.getTarget()==null,"NPC damage never provokes");
  var player=FakePlayerFactory.getMinecraft(h.getLevel());player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);player.setHealth(20);player.moveTo(boss.position().add(0,0,2));var arrow=new net.minecraft.world.entity.projectile.Arrow(h.getLevel(),player);
  BossProvocation.hit(boss,boss.damageSources().arrow(arrow,player),5);h.assertTrue(boss.getTarget()==player,"Player projectile provokes");boss.discard();zombie.discard();arrow.discard();h.succeed();
 }
 @GameTest(template="empty") public static void everyBossRejectsBystandersAndKeepsParriedProvocation(GameTestHelper h){
  var player=FakePlayerFactory.getMinecraft(h.getLevel());player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);player.setHealth(20);
  net.minecraft.world.entity.Mob[] bosses={LadyEntities.LADY.get().create(h.getLevel()),com.voidjam.wmc.port.nero.NeroEntities.NERO.get().create(h.getLevel()),com.voidjam.wmc.port.dante.DanteEntities.DANTE.get().create(h.getLevel()),com.voidjam.wmc.port.vergil.VergilEntities.VERGIL.get().create(h.getLevel())};
  for(var boss:bosses){boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);h.getLevel().addFreshEntity(boss);player.moveTo(boss.position().add(0,0,2));
   boss.setTarget(player);BossProvocation.refresh(boss);h.assertTrue(boss.getTarget()==null,"Unprovoked target rejected: "+boss.getType());
   var patch=EpicFightCapabilities.getEntityPatch(boss,yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch.class);h.assertTrue(patch!=null,"Boss EF patch exists");patch.tryHurt(player.damageSources().playerAttack(player),5);h.assertTrue(BossProvocation.provokedBy(boss,player)&&boss.getTarget()==player,"EF attack provokes: "+boss.getType());boss.discard();
  }
 }

}
