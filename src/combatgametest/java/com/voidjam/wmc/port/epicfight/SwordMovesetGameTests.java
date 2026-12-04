package com.voidjam.wmc.port.epicfight;
import java.util.*;
import com.mojang.authlib.GameProfile;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.swords.*;
import net.minecraft.gametest.framework.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.effect.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.tags.DamageTypeTags;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.*;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.skill.*;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.*;
import yesman.epicfight.world.entity.eventlistener.*;
import yesman.epicfight.api.animation.property.*;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.world.effect.EpicFightMobEffects;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class SwordMovesetGameTests {
 @GameTest(template="empty") public static void forceEdgeRetainsEveryOriginalSlotAndTsunami(GameTestHelper h) throws Exception {
  var p=player(h,0,WMCContentPort.FORCE_EDGE.get().getDefaultInstance());var cap=EpicFightCapabilities.getItemStackCapability(p.getOriginal().getMainHandItem());
  combo(h,cap,CapabilityItem.Styles.TWO_HAND,List.of(Animations.LONGSWORD_AUTO1,Animations.LONGSWORD_AUTO2,LegacyCombatAnimations.RUINE_AUTO_2,RebellionAnimations.AGONY_AUTO_4,RebellionAnimations.RUINE_AUTO_4,Animations.LONGSWORD_AUTO1,Animations.LONGSWORD_AUTO2,LegacyCombatAnimations.RUINE_AUTO_2,Animations.SWORD_DUAL_DASH,SwordAnimations.TSUNAMI_REINFORCED,SwordAnimations.TSUNAMI_REINFORCED,SwordAnimations.TSUNAMI_REINFORCED,SwordAnimations.TORMENT_CHARGED_ATTACK_1,LegacyCombatAnimations.KATANA_DASH,SwordAnimations.TORMENT_CHARGED_ATTACK_3));
  combo(h,cap,CapabilityItem.Styles.MOUNT,List.of(Animations.SWORD_MOUNT_ATTACK));h.assertTrue(cap.getStyle(p)==CapabilityItem.Styles.TWO_HAND && cap.getInnateSkill(p,p.getOriginal().getMainHandItem())==SwordSkills.TSUNAMI,"Original Force Edge stance and innate bound");
  h.assertTrue(SwordSkills.TSUNAMI.getConsumption()==50,"Original Tsunami charge cost");h.succeed();
 }
 @GameTest(template="empty") public static void spardaRetainsNormalAndBerserkSlots(GameTestHelper h) throws Exception {
  var cap=EpicFightCapabilities.getItemStackCapability(WMCContentPort.SPARDA.get().getDefaultInstance());
  combo(h,cap,CapabilityItem.Styles.TWO_HAND,List.of(Animations.TACHI_AUTO1,Animations.TACHI_AUTO2,LegacyCombatAnimations.RUINE_AUTO_2,LegacyCombatAnimations.RUINE_AUTO_3,SwordAnimations.TORMENT_AUTO_4,LegacyCombatAnimations.AGONY_CLAWSTRIKE,SwordAnimations.TORMENT_CHARGED_ATTACK_3));
  combo(h,cap,CapabilityItem.Styles.ONE_HAND,List.of(SwordAnimations.TORMENT_BERSERK_AUTO_1,SwordAnimations.TORMENT_BERSERK_AUTO_2,LegacyCombatAnimations.TORMENT_CHARGED_ATTACK_2,SwordAnimations.TORMENT_CHARGED_ATTACK_3,SwordAnimations.TORMENT_BERSERK_DASH,LegacyCombatAnimations.HERRSCHER_AUSROTTUNG));
  combo(h,cap,CapabilityItem.Styles.MOUNT,List.of(Animations.SWORD_MOUNT_ATTACK));h.assertTrue(SwordSkills.TRUE_BERSERK.getConsumption()==200 && SwordSkills.TRUE_BERSERK.getMaxDuration()==3,"Original cost 200 and three duration units");h.succeed();
 }
 @GameTest(template="empty") public static void berserkActivatesConsumesOnceAndTogglesOff(GameTestHelper h) {
  var p=player(h,1,WMCContentPort.SPARDA.get().getDefaultInstance());var c=p.getSkill(SkillSlots.WEAPON_INNATE);c.setSkill(SwordSkills.TRUE_BERSERK);c.setStack(1);var s=SwordSkills.TRUE_BERSERK;int[] consumes={0};UUID id=UUID.randomUUID();
  p.getEventListener().addEventListener(PlayerEventListener.EventType.SKILL_CONSUME_EVENT,id,event->consumes[0]++);
  // Exercise the current cast predicate plus the original activation-owned consumption.
  h.assertTrue(s.resourcePredicate(p,new SkillCastEvent(p,c,null)) && c.getStack()==1,"Cast validation must not pre-consume");s.executeOnServer(c,null);
  h.assertTrue(c.isActivated() && c.getDataManager().getDataValue(TrueBerserkSkill.ACTIVE.get()) && c.getStack()==1 && consumes[0]==1,"Activation fires consumption once and retains original toggle stack");
  var cap=EpicFightCapabilities.getItemStackCapability(p.getOriginal().getMainHandItem());h.assertTrue(cap.getStyle(p)==CapabilityItem.Styles.ONE_HAND,"Duration switches Sparda to original berserk stance");
  s.updateContainer(c);h.assertTrue(p.getOriginal().hasEffect(EpicFightMobEffects.STUN_IMMUNITY.get()) && c.getRemainDuration()==3,"First timer tick provides stun immunity without decrementing duration");
  s.executeOnServer(c,null);h.assertTrue(!c.isActivated() && !c.getDataManager().getDataValue(TrueBerserkSkill.ACTIVE.get()) && c.getRemainDuration()==0 && c.getStack()==0 && consumes[0]==1,"Second execution disables berserk with original stack removal");h.assertTrue(cap.getStyle(p)==CapabilityItem.Styles.TWO_HAND,"Toggle off restores normal stance");
  p.getEventListener().removeListener(PlayerEventListener.EventType.SKILL_CONSUME_EVENT,id);c.setSkill(null);h.succeed();
 }
 @GameTest(template="empty") public static void berserkDrainUsesOriginalTimerAndBypassesDefenses(GameTestHelper h) {
  var p=player(h,2,WMCContentPort.SPARDA.get().getDefaultInstance());var c=p.getSkill(SkillSlots.WEAPON_INNATE);c.setSkill(SwordSkills.TRUE_BERSERK);c.setStack(1);var s=SwordSkills.TRUE_BERSERK;var e=p.getOriginal();e.setHealth(e.getMaxHealth());e.invulnerableTime=0;e.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,200,4));s.executeOnServer(c,null);
  for(int i=0;i<10;i++)s.updateContainer(c);h.assertTrue(c.getRemainDuration()==1 && e.getHealth()==e.getMaxHealth(),"Original initial two countdown units occur at ticks 3 and 7");
  s.updateContainer(c);h.assertTrue(Math.abs(e.getHealth()-e.getMaxHealth()*0.96f)<0.0001 && c.getRemainDuration()==3,"Tick 11 drains 4% maximum health and refills three duration units despite resistance: health="+e.getHealth()+", max="+e.getMaxHealth()+", duration="+c.getRemainDuration()+", activated="+c.isActivated());
  h.assertTrue(TrueBerserkSkill.heartAttackDamage(e).is(DamageTypeTags.BYPASSES_ARMOR) && TrueBerserkSkill.heartAttackDamage(e).is(DamageTypeTags.BYPASSES_ENCHANTMENTS),"Original damage bypass tags preserved");c.setSkill(null);e.removeAllEffects();h.succeed();
 }
 @GameTest(template="empty") public static void berserkEnchantmentAndNonlethalExitSurviveModernClamping(GameTestHelper h) {
  var stack=WMCContentPort.SPARDA.get().getDefaultInstance();stack.enchant(Enchantments.SWEEPING_EDGE,3);var p=player(h,3,stack);var c=p.getSkill(SkillSlots.WEAPON_INNATE);c.setSkill(SwordSkills.TRUE_BERSERK);c.setStack(1);var s=SwordSkills.TRUE_BERSERK;s.executeOnServer(c,null);
  h.assertTrue(c.getRemainDuration()==3,"Original resource consumer overwrites the initial enchanted duration to base three");
  var player=p.getOriginal();player.setHealth(player.getMaxHealth());player.invulnerableTime=0;c.setDuration(1);c.getDataManager().setData(TrueBerserkSkill.TIMER.get(),0);s.updateContainer(c);
  h.assertTrue(c.getRemainDuration()==6,"Sweeping Edge extends subsequent original drain cycles without current container clamping");
  var e=p.getOriginal();e.setHealth(e.getMaxHealth()*0.04f);c.setDuration(1);c.getDataManager().setData(TrueBerserkSkill.TIMER.get(),0);s.updateContainer(c);
  h.assertTrue(!c.isActivated() && !c.getDataManager().getDataValue(TrueBerserkSkill.ACTIVE.get()) && c.getRemainDuration()==0 && e.isAlive(),"Berserk cancels before drain would be lethal");
  c.setStack(1);s.executeOnServer(c,null);c.setSkill(null);h.assertTrue(!c.isActivated(),"Removing the skill deactivates its state");h.succeed();
 }
 @GameTest(template="empty") public static void tsunamiRetainsWetSelectionAndPitchedTickMovement(GameTestHelper h) throws Exception {
  var p=player(h,4,WMCContentPort.FORCE_EDGE.get().getDefaultInstance());var method=yesman.epicfight.skill.weaponinnate.ConditionalWeaponInnateSkill.class.getDeclaredMethod("getAnimationInCondition",ServerPlayerPatch.class);method.setAccessible(true);
  p.getOriginal().setPos(h.absolutePos(new net.minecraft.core.BlockPos(2,2,2)).getX(),h.absolutePos(new net.minecraft.core.BlockPos(2,2,2)).getY(),h.absolutePos(new net.minecraft.core.BlockPos(2,2,2)).getZ());
  var wet=net.minecraft.world.entity.Entity.class.getDeclaredField("wasTouchingWater");wet.setAccessible(true);wet.setBoolean(p.getOriginal(),false);h.assertTrue((Integer)method.invoke(SwordSkills.TSUNAMI,p)==0,"Dry input selects original normal Tsunami");wet.setBoolean(p.getOriginal(),true);h.assertTrue((Integer)method.invoke(SwordSkills.TSUNAMI,p)==1,"Wet input selects original reinforced Tsunami");
  var anim=SwordAnimations.TSUNAMI_REINFORCED.get();h.assertTrue(anim.phases[0].preDelay==0.35f && anim.phases[0].contact==0.65f && anim.phases[0].recovery==1.3f,"Original reinforced phase timings");
  h.assertTrue(anim.getProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK).orElseThrow()==MoveCoordFunctions.RAW_COORD_WITH_X_ROT,"Original per-tick pitched movement retained");
  h.assertTrue(ValueModifier.calculator().attach(anim.phases[0].getProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER).orElseThrow()).getResult(0)==100,"Innate properties attached to local original animation");h.succeed();
 }
 private static ServerPlayerPatch player(GameTestHelper h,int n,ItemStack stack) {
  var profile=new GameProfile(new UUID(0x70a193d257c24b88L,0x8c3b37c1e72be600L+n),"OccSword"+n);
  var e=(n==2 || n==3)?new DamageableTestPlayer(h.getLevel(),profile):FakePlayerFactory.get(h.getLevel(),profile);e.setItemSlot(EquipmentSlot.MAINHAND,stack);e.setOnGround(true);return EpicFightCapabilities.getEntityPatch(e,ServerPlayerPatch.class);
 }
 // Forge's ordinary FakePlayer is always invulnerable and refuses player damage.
 private static final class DamageableTestPlayer extends net.minecraftforge.common.util.FakePlayer {
  DamageableTestPlayer(net.minecraft.server.level.ServerLevel level,GameProfile profile){
   super(level,profile);getAbilities().invulnerable=false;
   try {var f=net.minecraft.server.level.ServerPlayer.class.getDeclaredField("spawnInvulnerableTime");f.setAccessible(true);f.setInt(this,0);}catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
  }
  @Override public boolean isInvulnerableTo(net.minecraft.world.damagesource.DamageSource source){return false;}
  @Override public boolean canHarmPlayer(net.minecraft.world.entity.player.Player player){return true;}
 }
 private static void combo(GameTestHelper h,CapabilityItem cap,CapabilityItem.Styles style,List<?> expected) throws Exception {
  var f=WeaponCapability.class.getDeclaredField("autoAttackMotions");f.setAccessible(true);h.assertTrue(expected.equals(((Map<?,?>)f.get(cap)).get(style)),"Original ordered attack slots for "+style);
 }
}
