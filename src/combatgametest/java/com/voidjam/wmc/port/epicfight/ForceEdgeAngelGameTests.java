package com.voidjam.wmc.port.epicfight;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.vergil.ForceEdgeAngelMode;
import com.voidjam.wmc.port.epicfight.swords.SwordSkills;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.entity.EquipmentSlot;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class ForceEdgeAngelGameTests {
 @GameTest(template="empty") public static void angelKeepsTsunamiAndCannotLeakToOtherWeapons(GameTestHelper h){
  var p=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x414e47454c464544L,1),"OccForceAngel"));
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);h.assertTrue(patch!=null,"Player patch exists");
  p.setOnGround(true);patch.toEpicFightMode(false);patch.setStamina(patch.getMaxStamina());
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(true,true,false,false,false,3));h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==1,"Rebellion excluded");
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.FORCE_EDGE.get().getDefaultInstance());
  var cap=EpicFightCapabilities.getItemStackCapability(p.getMainHandItem());h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==SwordSkills.TSUNAMI,"Force Edge keeps Tsunami");
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(false,true,false,false,false,3));h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==1,"Cannot request Angel attacks without modifier");
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(true,true,false,false,false,3));
  h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==.8F,"Native Flare Cut base factor");
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(true,true,false,false,false,3));h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==.8F,"Duplicate request cannot restart or advance same-tick combo");
  h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==SwordSkills.TSUNAMI,"Held mode never replaces innate");
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(false,false,false,false,false,0));p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());
  h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==1,"Factor cannot leak across weapon swap");h.succeed();
 }
 @GameTest(template="empty") public static void dsdAngelKeepsSoulSnatchAndResetsAfterForceEdge(GameTestHelper h){
  var p=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x414e47454c464544L,2),"OccDSDAngel"));
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);h.assertTrue(patch!=null,"Player patch exists");
  p.setOnGround(true);patch.toEpicFightMode(false);patch.setStamina(patch.getMaxStamina());
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.FORCE_EDGE.get().getDefaultInstance());
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(true,true,false,false,false,3));
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.DEVIL_SWORD_DANTE.get().getDefaultInstance());
  h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==1,"Previous Force Edge attack cannot buff DSD");
  var cap=EpicFightCapabilities.getItemStackCapability(p.getMainHandItem());
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  ForceEdgeAngelMode.receive(p,new ForceEdgeAngelMode.Input(true,true,false,false,false,3));
  h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==.8F,"DSD uses native Angel Flare Cut");
  h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills.SOUL_SNATCH,"DSD keeps Soul Snatch");
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.SPARDA.get().getDefaultInstance());
  h.assertTrue(ForceEdgeAngelMode.damageFactor(p)==1,"Sparda remains excluded from Angel");h.succeed();
 }
}
