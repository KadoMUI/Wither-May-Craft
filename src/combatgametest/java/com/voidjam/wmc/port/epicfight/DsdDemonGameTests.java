package com.voidjam.wmc.port.epicfight;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.vergil.DsdDemonMode;
import com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.entity.EquipmentSlot;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class DsdDemonGameTests {
 @GameTest(template="empty") public static void heldModeKeepsOriginalInnate(GameTestHelper h){
  var p=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x44534444454d4f4eL,1),"OccDSDDemon"));
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);h.assertTrue(patch!=null,"Player patch exists");
  p.setOnGround(true);patch.toEpicFightMode(false);patch.setStamina(patch.getMaxStamina());
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());
  DsdDemonMode.receive(p,new DsdDemonMode.Input(true,false,1));h.assertTrue(DsdDemonMode.damageFactor(p)==1,"Rebellion excluded");
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.DEVIL_SWORD_DANTE.get().getDefaultInstance());
  var cap=EpicFightCapabilities.getItemStackCapability(p.getMainHandItem());h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==RebellionSkills.SOUL_SNATCH,"DSD keeps Soul Snatch");
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  DsdDemonMode.receive(p,new DsdDemonMode.Input(false,false,1));h.assertTrue(DsdDemonMode.damageFactor(p)==1,"Cannot request Demon attacks without modifier");
  DsdDemonMode.receive(p,new DsdDemonMode.Input(true,false,1));
  h.assertTrue(DsdDemonMode.damageFactor(p)==2,"Native Divorce Auto1 base factor");
  DsdDemonMode.receive(p,new DsdDemonMode.Input(true,false,1));h.assertTrue(DsdDemonMode.damageFactor(p)==2,"Duplicate request cannot restart or advance same-tick combo");
  h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==RebellionSkills.SOUL_SNATCH,"Held mode never replaces innate");
  DsdDemonMode.receive(p,new DsdDemonMode.Input(false,false,0));p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());
  h.assertTrue(DsdDemonMode.damageFactor(p)==1,"Factor cannot leak across weapon swap");h.succeed();
 }
 @GameTest(template="empty") public static void spardaDemonStartsFreshAfterDsdSwap(GameTestHelper h){
  var p=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x44534444454d4f4eL,2),"OccSpardaDemon"));
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);h.assertTrue(patch!=null,"Player patch exists");
  p.setOnGround(true);patch.toEpicFightMode(false);patch.setStamina(patch.getMaxStamina());
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.DEVIL_SWORD_DANTE.get().getDefaultInstance());
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  DsdDemonMode.receive(p,new DsdDemonMode.Input(true,false,1));
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.SPARDA.get().getDefaultInstance());
  h.assertTrue(DsdDemonMode.damageFactor(p)==1,"Previous DSD attack cannot buff Sparda");
  var cap=EpicFightCapabilities.getItemStackCapability(p.getMainHandItem());
  var innate=cap.getInnateSkill(patch,p.getMainHandItem());
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  DsdDemonMode.receive(p,new DsdDemonMode.Input(true,false,1));
  h.assertTrue(DsdDemonMode.damageFactor(p)==2,"Sparda starts native Divorce Auto1, not previous weapon combo");
  h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==innate,"Sparda keeps original innate");
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.FORCE_EDGE.get().getDefaultInstance());
  h.assertTrue(DsdDemonMode.damageFactor(p)==1,"Force Edge remains excluded from Demon");h.succeed();
 }
}
