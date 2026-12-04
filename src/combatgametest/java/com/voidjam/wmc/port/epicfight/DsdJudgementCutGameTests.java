package com.voidjam.wmc.port.epicfight;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import com.hm.efn.gameasset.animations.EFNYamatoAnimations;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.vergil.DsdJudgementCutMode;
import com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills;
import net.minecraft.gametest.framework.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.*;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class DsdJudgementCutGameTests {
 @GameTest(template="empty") public static void dsdRegularCutKeepsInnateAndRejectsOtherWeapons(GameTestHelper h){
  var p=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x4453444a55444745L,1),"OccDSDJudge"));
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);h.assertTrue(patch!=null,"Player patch exists");
  p.setOnGround(true);patch.toEpicFightMode(false);patch.setStamina(patch.getMaxStamina());
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.DEVIL_SWORD_DANTE.get().getDefaultInstance());
  var cap=EpicFightCapabilities.getItemStackCapability(p.getMainHandItem());
  h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==RebellionSkills.SOUL_SNATCH,"DSD keeps Soul Snatch");
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  DsdJudgementCutMode.receive(p,new DsdJudgementCutMode.Input(1));
  h.assertTrue(patch.getAnimator().getPlayerFor(EFNYamatoAnimations.YAMATO_JUDEMENCUT_ALL).getRealAnimation().equals(EFNYamatoAnimations.YAMATO_JUDEMENCUT_ALL),"Native charge selected");
  DsdJudgementCutMode.receive(p,new DsdJudgementCutMode.Input(3));
  h.assertTrue(patch.getAnimator().getPlayerFor(EFNYamatoAnimations.YAMATO_JUDEMENCUT).getRealAnimation().equals(EFNYamatoAnimations.YAMATO_JUDEMENCUT),"Same-tick release selects native quick Cut");
  h.assertTrue(cap.getInnateSkill(patch,p.getMainHandItem())==RebellionSkills.SOUL_SNATCH,"Charge/release did not install Yamato innate or ultimate");
  DsdJudgementCutMode.cancel(p);
  patch.playAnimationSynchronized(yesman.epicfight.gameasset.Animations.BIPED_IDLE,0);
  p.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.SPARDA.get().getDefaultInstance());
  p.tickCount++;
  patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_BASIC_ATTACK,true);
  DsdJudgementCutMode.receive(p,new DsdJudgementCutMode.Input(1));
  h.assertTrue(!patch.getAnimator().getPlayerFor(EFNYamatoAnimations.YAMATO_JUDEMENCUT_ALL).getRealAnimation().equals(EFNYamatoAnimations.YAMATO_JUDEMENCUT_ALL),"Sparda cannot activate DSD Judgement Cut");
  DsdJudgementCutMode.receive(p,new DsdJudgementCutMode.Input(255));
  h.succeed();
 }
}
