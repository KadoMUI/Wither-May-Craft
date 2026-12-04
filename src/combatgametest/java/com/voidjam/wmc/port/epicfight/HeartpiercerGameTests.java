package com.voidjam.wmc.port.epicfight;
import com.mojang.authlib.GameProfile;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.heartpiercer.*;
import com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills;
import java.util.UUID;
import net.minecraft.gametest.framework.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.*;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class HeartpiercerGameTests {
 @GameTest(template="empty") public static void suppliedAttackLoadsEveryOriginalPhase(GameTestHelper h) {
  var a=HeartpiercerAnimations.HEARTPIERCER.get();
  h.assertTrue(a.phases.length==3 && Math.abs(a.getTransitionTime()-0.3f)<0.00001f,"Original transition and three phases");
  float[][] expected={{0.0f,0.1f,0.15f,0.34f,0.36f,0.38f},{0.38f,0.38f,0.4f,0.64f,0.66f,0.68f},{0.68f,0.68f,0.7f,0.9f,1.25f,1.25f}};
  for(int i=0;i<3;i++) {
   var p=a.phases[i];var t=expected[i];
   h.assertTrue(p.start==t[0] && p.antic==t[1] && p.preDelay==t[2] && p.contact==t[3] && p.recovery==t[4] && p.end==t[5],"Exact supplied phase "+i);
   h.assertTrue(p.hand==InteractionHand.MAIN_HAND,"Original attack hand");
  }
  h.assertTrue(Math.abs(a.getTotalTime()-1.0833f)<0.0001f,"Original clip duration is not stretched to the recovery/trail end");h.succeed();
 }
 @GameTest(template="empty") public static void heartpiercerRequiresRebellionCombatStateAndPreservesSoulSnatch(GameTestHelper h) {
  var entity=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x4845415254504945L,1L),"OccHeartpiercer"));
  var patch=EpicFightCapabilities.getEntityPatch(entity,ServerPlayerPatch.class);entity.setOnGround(true);
  entity.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.FORCE_EDGE.get().getDefaultInstance());patch.toEpicFightMode(false);
  h.assertTrue(!HeartpiercerNetwork.activate(entity),"Wrong weapon cannot trigger Heartpiercer");
  entity.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());patch.toVanillaMode(false);
  h.assertTrue(!HeartpiercerNetwork.activate(entity),"Vanilla mode cannot trigger attack");patch.toEpicFightMode(false);
  var stack=entity.getMainHandItem();var cap=EpicFightCapabilities.getItemStackCapability(stack);
  h.assertTrue(cap.getInnateSkill(patch,stack)==RebellionSkills.SOUL_SNATCH,"Existing Rebellion innate remains Soul Snatch");
  float stamina=patch.getStamina();
  h.assertTrue(HeartpiercerNetwork.activate(entity),"Valid Rebellion input starts attack");
  h.assertTrue(!HeartpiercerNetwork.activate(entity),"Same-tick duplicate cannot restart animation");
  h.assertTrue(patch.getStamina()==stamina,"No invented stamina deduction");
  h.assertTrue(cap.getInnateSkill(patch,stack)==RebellionSkills.SOUL_SNATCH,"Activation does not replace weapon innate");h.succeed();
 }
}
