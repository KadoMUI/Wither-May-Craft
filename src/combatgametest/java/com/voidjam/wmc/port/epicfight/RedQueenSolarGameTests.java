package com.voidjam.wmc.port.epicfight;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.BlockPos;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.resources.ResourceLocation;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.data.reloader.SkillManager;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCapability;
import yesman.epicfight.world.capabilities.item.WeaponCapabilityPresets;
import yesman.epicfight.world.damagesource.StunType;
import com.voidjam.wmc.port.epicfight.solar.RedQueenSolarSpecial;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class RedQueenSolarGameTests {
 @GameTest(template="empty") public static void redQueenOwnsSolarSpecialWithoutACGOrWom(GameTestHelper helper) throws Exception {
  helper.assertTrue(!ModList.get().isLoaded("epicacg") && !ModList.get().isLoaded("wom"),"Embedded special needs neither third-party addon");
  var item=ForgeRegistries.ITEMS.getValue(new ResourceLocation("wmc","redqueen"));
  var cap=EpicFightCapabilities.getItemStackCapability(new ItemStack(item));
  helper.assertTrue(cap instanceof WeaponCapability,"Red Queen capability loads the new preset");
  var field=WeaponCapability.class.getDeclaredField("innateSkill");field.setAccessible(true);
  Map<?,?> skills=(Map<?,?>)field.get(cap);
  for(var style:new CapabilityItem.Styles[]{CapabilityItem.Styles.TWO_HAND,CapabilityItem.Styles.OCHS}) {
   @SuppressWarnings("unchecked") var provider=(Function<ItemStack,?>)skills.get(style);
   helper.assertTrue(provider!=null && provider.apply(new ItemStack(item))==RedQueenSolarSpecial.SKILL,"Red Queen innate maps to Solar in "+style);
  }
  helper.assertTrue(!skills.containsKey(CapabilityItem.Styles.MOUNT),"Do not add a mounted innate absent from the original Red Queen bindings");
  helper.assertTrue(SkillManager.getSkill("wmc:redqueen_solar_brasero")==RedQueenSolarSpecial.SKILL,"WMC owns the replacement skill");
  helper.assertTrue(SkillManager.getSkill("wmc:legacy_battle_scythe_sa")==null,"ACG innate is retired");
  helper.assertTrue(RedQueenSolarSpecial.SKILL.getConsumption()==50.0f,"Retain Red Queen's original charge cost");
  var combos=WeaponCapability.class.getDeclaredField("autoAttackMotions");combos.setAccessible(true);
  var motions=(Map<?,?>)combos.get(cap);
  helper.assertTrue(motions.get(CapabilityItem.Styles.TWO_HAND).equals(java.util.List.of(SwordAnimations.TORMENT_BERSERK_AUTO_2,SwordAnimations.TORMENT_BERSERK_AUTO_1,LegacyCombatAnimations.TORMENT_AUTO_1,RedQueenAnimations.SOLAR_AUTO_2,SwordAnimations.TORMENT_BERSERK_AUTO_1,SwordAnimations.TORMENT_BERSERK_DASH,LegacyCombatAnimations.AGONY_CLAWSTRIKE,SwordAnimations.TORMENT_BERSERK_AUTO_2,SwordAnimations.TORMENT_BERSERK_AUTO_1,RedQueenAnimations.SOLAR_AUTO_4,RedQueenAnimations.SOLAR_AUTO_4_POLVORA,LegacyCombatAnimations.TORMENT_AUTO_2,LegacyCombatAnimations.TORMENT_AUTO_1,RedQueenAnimations.SOLAR_AUTO_1,SwordAnimations.TORMENT_BERSERK_AUTO_1,SwordAnimations.TORMENT_BERSERK_AUTO_2,LegacyCombatAnimations.TORMENT_AUTO_1,RedQueenAnimations.SOLAR_AUTO_2,RedQueenAnimations.SOLAR_AUTO_2_POLVORA,RedQueenAnimations.RUINE_COMET,LegacyCombatAnimations.HERRSCHER_AUSROTTUNG)),"All nineteen original ground slots plus original dash and air are ordered exactly");
  helper.assertTrue(motions.get(CapabilityItem.Styles.MOUNT).equals(java.util.List.of(yesman.epicfight.gameasset.Animations.SWORD_MOUNT_ATTACK)),"Original mounted attack");
  helper.assertTrue(cap.getPassiveSkill()==com.voidjam.wmc.port.epicfight.redqueen.RedQueenSkills.DODGEMASTER,"Original weapon passive bound");
  helper.succeed();
 }
 @GameTest(template="empty") public static void braseroKeepsSelectedSolarDefinition(GameTestHelper helper) {
  var a=RedQueenSolarSpecial.BRASERO.get();var p=a.phases[0];
  helper.assertTrue(a.phases.length==1 && a.isBasicAttackAnimation(),"Original Brasero uses one basic-multiple HOLD phase");
  helper.assertTrue(Math.abs(a.getTransitionTime()-.3f)<.0001f,"Original .3 transition");
  helper.assertTrue(p.start==0 && p.antic==.45f && p.preDelay==.45f && p.contact==.65f && p.recovery==1 && p.end==Float.MAX_VALUE,"Original phase times");
  helper.assertTrue(p.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).orElseThrow()==StunType.HOLD,"Original HOLD stun");
  helper.assertTrue(yesman.epicfight.api.utils.math.ValueModifier.calculator().attach(p.getProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER).orElseThrow()).getResult(10)==10,"Damage multiplier 1");
  helper.assertTrue(yesman.epicfight.api.utils.math.ValueModifier.calculator().attach(p.getProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER).orElseThrow()).getResult(10)==40,"Impact multiplier 4");
  helper.assertTrue(yesman.epicfight.api.utils.math.ValueModifier.calculator().attach(p.getProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER).orElseThrow()).getResult(3)==12,"Strike multiplier 4");
  helper.assertTrue(p.getProperty(AnimationProperty.AttackPhaseProperty.PARTICLE).orElseThrow()==LegacyParticles.SOLAR_BRASERO_HIT,"Original Solar hit effect migrated");
  var zombie=helper.spawn(EntityType.ZOMBIE,new BlockPos(2,1,2));zombie.setNoAi(true);
  var patch=EpicFightCapabilities.getEntityPatch(zombie,LivingEntityPatch.class);
  helper.assertTrue(!a.getState(patch,.99f).turningLocked() && a.getState(patch,1.01f).turningLocked(),"Modern Solar recovery turning behavior");
  helper.assertTrue(a.getTotalTime()>1,"Original clip fully loads");helper.succeed();
 }
 @GameTest(template="empty") public static void braseroKeepsModernSolarStunHistory(GameTestHelper helper) {
  var target=helper.spawn(EntityType.ZOMBIE,new BlockPos(2,1,2));target.setNoAi(true);target.tickCount=100;
  var a=RedQueenSolarSpecial.BRASERO.get();var p=a.phases[0];
  // Null source is valid here: this original helper reads target immunity, not source.
  float first=a.applyAntiStunLock(target,1,null,p,null,.5f);
  helper.assertTrue(first==1,"Original first hit starts at full stun history");
  var tag=target.getTags().stream().filter(x->x.startsWith("anti_stunlock:")).findFirst().orElseThrow();
  target.tickCount=101;
  float next=a.applyAntiStunLock(target,1,null,p,tag,.51f);
  helper.assertTrue(next>0 && next<first,"Modern Solar same-phase history decays");
  helper.assertTrue(target.getTags().stream().filter(x->x.startsWith("anti_stunlock:")).count()==1,"History is replaced rather than duplicated");helper.succeed();
 }
}
