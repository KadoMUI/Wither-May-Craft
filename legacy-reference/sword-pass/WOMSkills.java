/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackPhaseProperty
 *  yesman.epicfight.api.data.reloader.SkillManager
 *  yesman.epicfight.api.forgeevent.SkillBuildEvent
 *  yesman.epicfight.api.utils.math.ValueModifier
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.Skill$ActivateType
 *  yesman.epicfight.skill.Skill$Builder
 *  yesman.epicfight.skill.Skill$Resource
 *  yesman.epicfight.skill.SkillCategories
 *  yesman.epicfight.skill.SkillCategory
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.skill.dodge.DodgeSkill
 *  yesman.epicfight.skill.passive.PassiveSkill
 *  yesman.epicfight.skill.weaponinnate.ConditionalWeaponInnateSkill
 *  yesman.epicfight.skill.weaponinnate.WeaponInnateSkill
 *  yesman.epicfight.world.damagesource.ExtraDamageInstance
 */
package reascer.wom.gameasset;

import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import reascer.wom.skill.dodges.BullChargeSkill;
import reascer.wom.skill.dodges.DodgeMasterSkill;
import reascer.wom.skill.dodges.EnderObscurisSkill;
import reascer.wom.skill.dodges.EnderStepSkill;
import reascer.wom.skill.dodges.ShadowStepSkill;
import reascer.wom.skill.guard.CounterAttack;
import reascer.wom.skill.guard.PerfectBulwarkSkill;
import reascer.wom.skill.guard.VengefulParry;
import reascer.wom.skill.passive.AdrenalineSkill;
import reascer.wom.skill.passive.ArrowTenacitySkill;
import reascer.wom.skill.passive.CriticalKnowledgeSkill;
import reascer.wom.skill.passive.DancingBladeSkill;
import reascer.wom.skill.passive.HeartShieldSkill;
import reascer.wom.skill.passive.LatentRetributionSkill;
import reascer.wom.skill.passive.MeditationSkill;
import reascer.wom.skill.passive.MindSetSkill;
import reascer.wom.skill.passive.PainAnticipationSkill;
import reascer.wom.skill.passive.VampirizeSkill;
import reascer.wom.skill.weaponinnate.AgonyPlungeSkill;
import reascer.wom.skill.weaponinnate.CharybdisSkill;
import reascer.wom.skill.weaponinnate.DemonicAscensionSkill;
import reascer.wom.skill.weaponinnate.EnderBlastSkill;
import reascer.wom.skill.weaponinnate.EnderFusionSkill;
import reascer.wom.skill.weaponinnate.LunarEclipseSkill;
import reascer.wom.skill.weaponinnate.RegierungSkill;
import reascer.wom.skill.weaponinnate.SakuraStateSkill;
import reascer.wom.skill.weaponinnate.SolarArcanaSkill;
import reascer.wom.skill.weaponinnate.SoulSnatchSkill;
import reascer.wom.skill.weaponinnate.TrueBerserkSkill;
import reascer.wom.skill.weaponpassive.DemonMarkPassiveSkill;
import reascer.wom.skill.weaponpassive.LunarEchoPassiveSkill;
import reascer.wom.skill.weaponpassive.RuinePassive;
import reascer.wom.skill.weaponpassive.SatsujinPassive;
import reascer.wom.skill.weaponpassive.SolarPassiveSkill;
import reascer.wom.skill.weaponpassive.TormentPassiveSkill;
import reascer.wom.world.damagesources.WOMExtraDamageInstance;
import reascer.wom.world.item.WOMCreativeTabs;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.data.reloader.SkillManager;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillCategories;
import yesman.epicfight.skill.SkillCategory;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.skill.dodge.DodgeSkill;
import yesman.epicfight.skill.passive.PassiveSkill;
import yesman.epicfight.skill.weaponinnate.ConditionalWeaponInnateSkill;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;

@Mod.EventBusSubscriber(modid="wom", bus=Mod.EventBusSubscriber.Bus.FORGE)
public class WOMSkills {
    public static Skill ENDERSTEP;
    public static Skill ENDEROBSCURIS;
    public static Skill SHADOWSTEP;
    public static Skill DODGEMASTER;
    public static Skill KNIGHT_ROLL;
    public static Skill BULL_CHARGE;
    public static Skill KICK;
    public static Skill COUNTERATTACK_PASSIVE;
    public static Skill VENGEFUL_PARRY;
    public static Skill PERFECT_BULWARK;
    public static Skill CHARYBDIS;
    public static Skill AGONY_PLUNGE;
    public static Skill TRUE_BERSERK;
    public static Skill DEMONIC_ASCENSION;
    public static Skill SOUL_SNATCH;
    public static Skill REGIERUNG;
    public static Skill SAKURA_STATE;
    public static Skill ENDER_BLAST;
    public static Skill ENDER_FUSION;
    public static Skill lUNAR_ECLIPSE;
    public static Skill SOLAR_ARCANO;
    public static Skill SATSUJIN_PASSIVE;
    public static Skill DEMON_MARK_PASSIVE;
    public static Skill RUINE_PASSIVE;
    public static Skill TORMENT_PASSIVE;
    public static Skill LUNAR_ECHO_PASSIVE;
    public static Skill SOLAR_PASSIVE;
    public static Skill ARROW_TENACITY;
    public static Skill COUNTER_ATTACK;
    public static Skill PAIN_ANTICIPATION;
    public static Skill LATENT_RETRIBUTION;
    public static Skill VAMPIRIZE;
    public static Skill CRITICAL_KNOWLEDGE;
    public static Skill HEART_SHIELD;
    public static Skill MINDSET;
    public static Skill ADRENALINE;
    public static Skill DANCING_BLADE;
    public static Skill MEDITATION;

    public static void registerSkills() {
        SkillManager.register(EnderStepSkill::new, (Skill.Builder)DodgeSkill.createDodgeBuilder().setAnimations(new ResourceLocation[]{new ResourceLocation("wom", "biped/skill/enderstep_forward"), new ResourceLocation("wom", "biped/skill/enderstep_backward"), new ResourceLocation("wom", "biped/skill/enderstep_left"), new ResourceLocation("wom", "biped/skill/enderstep_right")}).setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"ender_step");
        SkillManager.register(EnderObscurisSkill::new, (Skill.Builder)DodgeSkill.createDodgeBuilder().setAnimations(new ResourceLocation[]{new ResourceLocation("wom", "biped/skill/enderstep_forward"), new ResourceLocation("wom", "biped/skill/enderstep_backward"), new ResourceLocation("wom", "biped/skill/enderstep_left"), new ResourceLocation("wom", "biped/skill/enderstep_right"), new ResourceLocation("wom", "biped/skill/ender_obscuris")}).setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"ender_obscuris");
        SkillManager.register(DodgeMasterSkill::new, (Skill.Builder)DodgeSkill.createDodgeBuilder().setAnimations(new ResourceLocation[]{new ResourceLocation("wom", "biped/skill/dodgemaster_back"), new ResourceLocation("wom", "biped/skill/dodgemaster_back"), new ResourceLocation("wom", "biped/skill/dodgemaster_right"), new ResourceLocation("wom", "biped/skill/dodgemaster_left")}).setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"dodge_master");
        SkillManager.register(DodgeSkill::new, (Skill.Builder)DodgeSkill.createDodgeBuilder().setAnimations(new ResourceLocation[]{new ResourceLocation("wom", "biped/skill/roll_forward"), new ResourceLocation("wom", "biped/skill/roll_backward"), new ResourceLocation("wom", "biped/skill/roll_left"), new ResourceLocation("wom", "biped/skill/roll_right")}), (String)"wom", (String)"precise_roll");
        SkillManager.register(ShadowStepSkill::new, (Skill.Builder)DodgeSkill.createDodgeBuilder().setAnimations(new ResourceLocation[]{new ResourceLocation("wom", "biped/skill/shadow_step_forward"), new ResourceLocation("wom", "biped/skill/shadow_step_backward")}).setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"shadow_step");
        SkillManager.register(BullChargeSkill::new, (Skill.Builder)BullChargeSkill.createChargeBuilder().setAnimations(new ResourceLocation("wom", "biped/skill/bull_charge")).setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"bull_charge");
        SkillManager.register(DemonMarkPassiveSkill::new, (Skill.Builder)Skill.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE).setActivateType(Skill.ActivateType.DURATION_INFINITE).setResource(Skill.Resource.COOLDOWN), (String)"wom", (String)"demon_mark_passive");
        SkillManager.register(TormentPassiveSkill::new, (Skill.Builder)Skill.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE), (String)"wom", (String)"torment_passive");
        SkillManager.register(RuinePassive::new, (Skill.Builder)Skill.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE), (String)"wom", (String)"ruine_passive");
        SkillManager.register(LunarEchoPassiveSkill::new, (Skill.Builder)Skill.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE), (String)"wom", (String)"lunar_echo_passive");
        SkillManager.register(SatsujinPassive::new, (Skill.Builder)Skill.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE).setActivateType(Skill.ActivateType.ONE_SHOT).setResource(Skill.Resource.COOLDOWN), (String)"wom", (String)"satsujin_passive");
        SkillManager.register(SolarPassiveSkill::new, (Skill.Builder)Skill.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE), (String)"wom", (String)"solar_passive");
        SkillManager.register(CharybdisSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"charybdis");
        SkillManager.register(AgonyPlungeSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"agony_plunge");
        SkillManager.register(TrueBerserkSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"true_berserk");
        SkillManager.register(SoulSnatchSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"plunder_perdition");
        SkillManager.register(SakuraStateSkill::new, (Skill.Builder)ConditionalWeaponInnateSkill.createConditionalWeaponInnateBuilder().setSelector(executer -> {
            if (((ServerPlayer)executer.getOriginal()).m_20142_()) {
                executer.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(SakuraStateSkill.SECOND_DRAW, (Object)false, (ServerPlayer)executer.getOriginal());
                return 2;
            }
            if (((Boolean)executer.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue(SakuraStateSkill.ACTIVE)).booleanValue()) {
                if (((Boolean)executer.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue(SakuraStateSkill.SECOND_DRAW)).booleanValue()) {
                    executer.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(SakuraStateSkill.SECOND_DRAW, (Object)false, (ServerPlayer)executer.getOriginal());
                    return 1;
                }
                executer.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(SakuraStateSkill.SECOND_DRAW, (Object)true, (ServerPlayer)executer.getOriginal());
                return 0;
            }
            executer.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(SakuraStateSkill.SECOND_DRAW, (Object)true, (ServerPlayer)executer.getOriginal());
            return 0;
        }).setAnimations(new ResourceLocation[]{new ResourceLocation("wom", "biped/skill/katana_fatal_draw"), new ResourceLocation("wom", "biped/skill/katana_fatal_draw_second"), new ResourceLocation("wom", "biped/skill/katana_fatal_draw_dash")}), (String)"wom", (String)"sakura_state");
        SkillManager.register(EnderBlastSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"ender_blast");
        SkillManager.register(EnderFusionSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"ender_fusion");
        SkillManager.register(DemonicAscensionSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder().setActivateType(Skill.ActivateType.DURATION_INFINITE), (String)"wom", (String)"demonic_ascension");
        SkillManager.register(RegierungSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder().setActivateType(Skill.ActivateType.DURATION_INFINITE), (String)"wom", (String)"regierung");
        SkillManager.register(LunarEclipseSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder(), (String)"wom", (String)"lunar_eclipse");
        SkillManager.register(SolarArcanaSkill::new, (Skill.Builder)WeaponInnateSkill.createWeaponInnateBuilder().setActivateType(Skill.ActivateType.DURATION_INFINITE), (String)"wom", (String)"solar_arcano");
        SkillManager.register(CounterAttack::new, (Skill.Builder)CounterAttack.createCounterAttackBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"counter_attack");
        SkillManager.register(PerfectBulwarkSkill::new, (Skill.Builder)PerfectBulwarkSkill.createCounterAttackBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"perfect_bulwark");
        SkillManager.register(VengefulParry::new, (Skill.Builder)VengefulParry.createCounterAttackBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"vengeful_parry");
        SkillManager.register(ArrowTenacitySkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"arrow_tenacity");
        SkillManager.register(PainAnticipationSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"pain_anticipation");
        SkillManager.register(LatentRetributionSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"latent_retribution");
        SkillManager.register(VampirizeSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"vampirize");
        SkillManager.register(CriticalKnowledgeSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"critical_knowledge");
        SkillManager.register(HeartShieldSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"heart_shield");
        SkillManager.register(MindSetSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"mindset");
        SkillManager.register(AdrenalineSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"adrenaline");
        SkillManager.register(DancingBladeSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"dancing_blade");
        SkillManager.register(MeditationSkill::new, (Skill.Builder)PassiveSkill.createPassiveBuilder().setCreativeTab(WOMCreativeTabs.ITEMS), (String)"wom", (String)"meditation");
    }

    @SubscribeEvent
    public static void buildSkillEvent(SkillBuildEvent onBuild) {
        ENDERSTEP = onBuild.build("wom", "ender_step");
        ENDEROBSCURIS = onBuild.build("wom", "ender_obscuris");
        SHADOWSTEP = onBuild.build("wom", "shadow_step");
        KNIGHT_ROLL = onBuild.build("wom", "precise_roll");
        DODGEMASTER = onBuild.build("wom", "dodge_master");
        BULL_CHARGE = onBuild.build("wom", "bull_charge");
        COUNTER_ATTACK = onBuild.build("wom", "counter_attack");
        VENGEFUL_PARRY = onBuild.build("wom", "vengeful_parry");
        PERFECT_BULWARK = onBuild.build("wom", "perfect_bulwark");
        ARROW_TENACITY = onBuild.build("wom", "arrow_tenacity");
        PAIN_ANTICIPATION = onBuild.build("wom", "pain_anticipation");
        LATENT_RETRIBUTION = onBuild.build("wom", "latent_retribution");
        VAMPIRIZE = onBuild.build("wom", "vampirize");
        CRITICAL_KNOWLEDGE = onBuild.build("wom", "critical_knowledge");
        HEART_SHIELD = onBuild.build("wom", "heart_shield");
        MINDSET = onBuild.build("wom", "mindset");
        ADRENALINE = onBuild.build("wom", "adrenaline");
        DANCING_BLADE = onBuild.build("wom", "dancing_blade");
        MEDITATION = onBuild.build("wom", "meditation");
        WeaponInnateSkill charybdisSkill = (WeaponInnateSkill)onBuild.build("wom", "charybdis");
        charybdisSkill.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f));
        CHARYBDIS = charybdisSkill;
        WeaponInnateSkill AgonyPlungeSkill2 = (WeaponInnateSkill)onBuild.build("wom", "agony_plunge");
        AgonyPlungeSkill2.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f)).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.adder((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.2f})));
        AGONY_PLUNGE = AgonyPlungeSkill2;
        TORMENT_PASSIVE = onBuild.build("wom", "torment_passive");
        WeaponInnateSkill trueBerserkSkill = (WeaponInnateSkill)onBuild.build("wom", "true_berserk");
        trueBerserkSkill.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)8.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.adder((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])));
        TRUE_BERSERK = trueBerserkSkill;
        RUINE_PASSIVE = onBuild.build("wom", "ruine_passive");
        WeaponInnateSkill soulSnatchSkill = (WeaponInnateSkill)onBuild.build("wom", "plunder_perdition");
        soulSnatchSkill.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.3f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])));
        SOUL_SNATCH = soulSnatchSkill;
        SATSUJIN_PASSIVE = onBuild.build("wom", "satsujin_passive");
        WeaponInnateSkill sakuraStateskill = (WeaponInnateSkill)onBuild.build("wom", "sakura_state");
        sakuraStateskill.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, (Object)ValueModifier.adder((float)30.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).registerPropertiesToAnimation();
        SAKURA_STATE = sakuraStateskill;
        WeaponInnateSkill enderblastSkill = (WeaponInnateSkill)onBuild.build("wom", "ender_blast");
        enderblastSkill.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.7f}))).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.6f}))).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.1f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.05f})));
        ENDER_BLAST = enderblastSkill;
        WeaponInnateSkill enderfusionSkill = (WeaponInnateSkill)onBuild.build("wom", "ender_fusion");
        enderfusionSkill.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.7f}))).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.6f}))).newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)4.2f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{2.1f})));
        ENDER_FUSION = enderfusionSkill;
        REGIERUNG = onBuild.build("wom", "regierung");
        lUNAR_ECLIPSE = onBuild.build("wom", "lunar_eclipse");
        LUNAR_ECHO_PASSIVE = onBuild.build("wom", "lunar_echo_passive");
        DEMONIC_ASCENSION = onBuild.build("wom", "demonic_ascension");
        DEMON_MARK_PASSIVE = onBuild.build("wom", "demon_mark_passive");
        SOLAR_ARCANO = onBuild.build("wom", "solar_arcano");
        SOLAR_PASSIVE = onBuild.build("wom", "solar_passive");
    }
}

