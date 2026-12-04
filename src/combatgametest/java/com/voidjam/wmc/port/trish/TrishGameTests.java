package com.voidjam.wmc.port.trish;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.boss.BossProvocation;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.util.FakePlayerFactory;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class TrishGameTests {
 @GameTest(template="empty") public static void healthFormsAndReload(GameTestHelper h){
  var boss=TrishEntities.TRISH.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);boss.equip(TrishCombatState.Weapon.SPARDA);h.getLevel().addFreshEntity(boss);
  h.assertTrue(boss.getMaxHealth()==700&&boss.getHealth()==700,"700 HP");h.assertTrue(boss.getMainHandItem().is(WMCContentPort.SPARDA.get()),"DSS equipped");h.assertTrue(EpicFightCapabilities.getEntityPatch(boss,TrishPatch.class)!=null,"EF patch attached");
  boss.equip(TrishCombatState.Weapon.PISTOLS);h.assertTrue(boss.getMainHandItem().is(WMCContentPort.IVORY.get())&&boss.getOffhandItem().is(WMCContentPort.EBONY.get()),"Both pistols equipped");
  boss.combat().attackFinished(true,false,true);boss.combat().attackFinished(true,false,true);boss.equip(TrishCombatState.Weapon.SCYTHE);h.assertTrue(boss.getMainHandItem().is(reascer.wom.world.item.WOMItems.ANTITHEUS.get())&&boss.getOffhandItem().isEmpty(),"Actual Antitheus scythe equipped at combo segment");
  boss.setHealth(350);var tag=new CompoundTag();boss.saveWithoutId(tag);var copy=TrishEntities.TRISH.get().create(h.getLevel());copy.load(tag);h.assertTrue(copy.getHealth()==350&&copy.weapon()==TrishCombatState.Weapon.SCYTHE&&copy.combat().combo()==2,"HP, weapon and combo stage persist");boss.discard();copy.discard();h.succeed();
 }
 @GameTest(template="empty") public static void guardedPlayerHitProvokesWithoutRemovingResistance(GameTestHelper h){
  var boss=TrishEntities.TRISH.get().create(h.getLevel());boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.setNoAi(true);boss.setYRot(0);boss.equip(TrishCombatState.Weapon.SPARDA);h.getLevel().addFreshEntity(boss);
  var player=FakePlayerFactory.getMinecraft(h.getLevel());player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);player.setHealth(20);player.moveTo(boss.position().add(0,0,2));player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,200,20));
  BossProvocation.refresh(boss);h.assertTrue(boss.getTarget()==null,"Neutral near player");var patch=EpicFightCapabilities.getEntityPatch(boss,TrishPatch.class);patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION,false);h.assertTrue(patch.requestGuard(),"Guard starts");
  float health=boss.getHealth();var result=patch.tryHurt(player.damageSources().playerAttack(player),10);h.assertTrue(result.resultType==yesman.epicfight.api.utils.AttackResult.missed(0).resultType,"Opening guard window parries the hit");h.assertTrue(BossProvocation.provokedBy(boss,player)&&boss.getTarget()==player&&boss.getHealth()==health,"Parried EF hit provokes before defense");h.assertTrue(player.getEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE).getAmplifier()==20,"Resistance 20 preserved");player.removeEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE);boss.discard();h.succeed();
 }
}
