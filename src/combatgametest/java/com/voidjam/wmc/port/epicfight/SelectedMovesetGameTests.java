package com.voidjam.wmc.port.epicfight;
import java.util.*;
import com.mojang.authlib.GameProfile;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.rebellion.*;
import net.minecraft.gametest.framework.*;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.*;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.skill.*;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.*;
import yesman.epicfight.world.entity.eventlistener.*;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.utils.math.ValueModifier;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class SelectedMovesetGameTests {
 @GameTest(template="empty") public static void ivoryUsesOriginalCombinedGroundDashAirSlots(GameTestHelper h) throws Exception {
  var cap=EpicFightCapabilities.getItemStackCapability(WMCContentPort.IVORY.get().getDefaultInstance());
  checkCombo(h,cap,CapabilityItem.Styles.TWO_HAND,List.of(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_2,LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_3,LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO,LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT));
  checkCombo(h,cap,CapabilityItem.Styles.MOUNT,List.of(Animations.SWORD_MOUNT_ATTACK));
  h.assertTrue(cap.getWeaponCategory()==CapabilityItem.WeaponCategories.FIST,"Original ENI category retained");h.succeed();
 }
 @GameTest(template="empty") public static void rebellionUsesOriginalBothStancesAndSpecial(GameTestHelper h) throws Exception {
  var cap=EpicFightCapabilities.getItemStackCapability(WMCContentPort.REBELLION.get().getDefaultInstance());
  checkCombo(h,cap,CapabilityItem.Styles.TWO_HAND,List.of(Animations.TACHI_AUTO1,Animations.GREATSWORD_AUTO2,LegacyCombatAnimations.TORMENT_AUTO_1,Animations.TACHI_AUTO1,LegacyCombatAnimations.RUINE_AUTO_2,RebellionAnimations.AGONY_AUTO_4,RebellionAnimations.RUINE_AUTO_4,LegacyCombatAnimations.AGONY_CLAWSTRIKE,LegacyCombatAnimations.HERRSCHER_AUSROTTUNG));
  checkCombo(h,cap,CapabilityItem.Styles.OCHS,List.of(Animations.TACHI_AUTO1,Animations.LONGSWORD_AUTO2,LegacyCombatAnimations.RUINE_AUTO_2,LegacyCombatAnimations.RUINE_AUTO_3,RebellionAnimations.AGONY_AUTO_4,LegacyCombatAnimations.AGONY_CLAWSTRIKE,LegacyCombatAnimations.HERRSCHER_AUSROTTUNG));
  h.assertTrue(RebellionSkills.SOUL_SNATCH.getConsumption()==16,"Original consumption 16");
  h.assertTrue(RebellionSkills.PASSIVE instanceof RuinePassive,"Original Ruine passive owned locally");
  var plunder=RebellionAnimations.RUINE_PLUNDER.get();h.assertTrue(plunder.phases.length==2,"Plunder has both phases");
  h.assertTrue(plunder.phases[0].antic==1.1f && plunder.phases[0].contact==1.25f && plunder.phases[1].contact==2.2f,"Original special timings");
  float damage=ValueModifier.calculator().attach(plunder.phases[0].getProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER).orElseThrow()).getResult(10);
  h.assertTrue(damage==13,"Preserve original overwritten first-phase multiplier 1.3");h.succeed();
 }
 @GameTest(template="empty") public static void soulSnatchCollectsCapsBuffsAndExpires(GameTestHelper h) {
  var player=FakePlayerFactory.get(h.getLevel(),new GameProfile(UUID.fromString("5d4f193d-57c2-4b88-8c3b-37c1e72be600"),"OccRebellionTest"));
  player.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());
  var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);
  h.assertTrue(patch!=null,"Server player has EF patch");
  var container=patch.getSkill(SkillSlots.WEAPON_INNATE);container.setSkill(RebellionSkills.SOUL_SNATCH);
  var skill=RebellionSkills.SOUL_SNATCH;var data=container.getDataManager();
  data.setData(SoulSnatchSkill.BUFFING.get(),true);
  var target=h.spawn(EntityType.ZOMBIE,new BlockPos(2,1,2));target.setNoAi(true);
  for(int i=0;i<45;i++)patch.getEventListener().triggerEvents(PlayerEventListener.EventType.DEAL_DAMAGE_EVENT_DAMAGE,new DealDamageEvent.Damage(patch,target,null,null));
  h.assertTrue(data.getDataValue(SoulSnatchSkill.STRENGHT.get())==40,"Strength caps at 40 hits");
  h.assertTrue(target.getEffect(MobEffects.MOVEMENT_SLOWDOWN).getDuration()==240 && target.getEffect(MobEffects.DIG_SLOWDOWN).getDuration()==240,"Repeat hits retain original 12-second debuffs");
  patch.getEventListener().triggerEvents(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT,new AttackEndEvent(patch,RebellionAnimations.RUINE_PLUNDER));
  h.assertTrue(data.getDataValue(SoulSnatchSkill.BUFFED.get()) && !data.getDataValue(SoulSnatchSkill.BUFFING.get()) && data.getDataValue(SoulSnatchSkill.TIMER.get())==200,"Plunder completion activates 200-tick buff");
  h.assertTrue(Math.abs(player.getAttribute(Attributes.MOVEMENT_SPEED).getValue()-player.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue()*2.2)<0.00001,"40 stolen hits produce original 120% speed bonus");
  var cap=EpicFightCapabilities.getItemStackCapability(player.getMainHandItem());h.assertTrue(cap.getStyle(patch)==CapabilityItem.Styles.OCHS,"Buff switches Rebellion stance");
  data.setData(SoulSnatchSkill.TIMER.get(),1);skill.updateContainer(container);skill.updateContainer(container);
  h.assertTrue(!data.getDataValue(SoulSnatchSkill.BUFFED.get()) && data.getDataValue(SoulSnatchSkill.STRENGHT.get())==0,"Buff expiration clears strength");
  h.assertTrue(cap.getStyle(patch)==CapabilityItem.Styles.TWO_HAND,"Expiration restores normal stance");
  container.setSkill(null);h.succeed();
 }
 @GameTest(template="empty") public static void soulSnatchInputBranchesConsumeOriginalStacks(GameTestHelper h) {
  var player=FakePlayerFactory.get(h.getLevel(),new GameProfile(UUID.fromString("5d4f193d-57c2-4b88-8c3b-37c1e72be601"),"OccRebellionInput"));
  player.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.REBELLION.get().getDefaultInstance());
  var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);var container=patch.getSkill(SkillSlots.WEAPON_INNATE);container.setSkill(RebellionSkills.SOUL_SNATCH);var skill=RebellionSkills.SOUL_SNATCH;var data=container.getDataManager();
  player.setOnGround(true);player.setSprinting(false);container.setStack(10);skill.executeOnServer(container,null);
  h.assertTrue(container.getStack()==0 && data.getDataValue(SoulSnatchSkill.BUFFING.get()),"Full stacks start original Plunder and clear gauge");
  skill.updateContainer(container);h.assertTrue(container.getStack()==1,"Original minimum stack restored next update");
  player.setSprinting(true);container.setStack(2);skill.executeOnServer(container,null);
  h.assertTrue(container.getStack()==1 && data.getDataValue(SoulSnatchSkill.EXPIATION.get()),"Sprinting selects Expiation and spends one stack");
  player.setSprinting(false);player.setOnGround(false);player.fallDistance=0;player.yo=player.blockPosition().getY()+0.5;container.setStack(2);skill.executeOnServer(container,null);
  h.assertTrue(container.getStack()==1 && data.getDataValue(SoulSnatchSkill.REDEMPTION.get()),"Airborne input selects Redemption and spends one stack");
  patch.setStamina(3);h.assertTrue(!RebellionSkills.consumeStamina(patch,6) && patch.getStamina()==3,"Original insufficient-stamina consumption leaves stamina unchanged");
  patch.setStamina(6);h.assertTrue(RebellionSkills.consumeStamina(patch,6) && patch.getStamina()==0 && patch.getTickSinceLastAction()==0,"Original exact stamina amount consumes and resets action delay");
  container.setSkill(null);h.succeed();
 }
 private static void checkCombo(GameTestHelper h,CapabilityItem cap,CapabilityItem.Styles style,List<?> expected) throws Exception {
  var f=WeaponCapability.class.getDeclaredField("autoAttackMotions");f.setAccessible(true);var actual=((Map<?,?>)f.get(cap)).get(style);
  h.assertTrue(expected.equals(actual),"Original ordered attack slots retained for "+style+": "+actual);
 }
}
