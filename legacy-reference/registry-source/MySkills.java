/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.resources.ResourceLocation
 *  org.slf4j.Logger
 *  yesman.epicfight.api.data.reloader.SkillManager
 *  yesman.epicfight.api.forgeevent.SkillBuildEvent
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.Skill$ActivateType
 *  yesman.epicfight.skill.Skill$Builder
 *  yesman.epicfight.skill.Skill$Resource
 *  yesman.epicfight.skill.SkillCategories
 *  yesman.epicfight.skill.SkillCategory
 *  yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill
 *  yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill$Builder
 */
package com.dfdyz.epicacg.registry;

import com.dfdyz.epicacg.efmextra.skills.EpicACGSkillCategories;
import com.dfdyz.epicacg.efmextra.skills.GenShinInternal.GSBasicAtkPatch;
import com.dfdyz.epicacg.efmextra.skills.GenShinInternal.GSBowInternal;
import com.dfdyz.epicacg.efmextra.skills.GenShinInternal.GSFallAttack;
import com.dfdyz.epicacg.efmextra.skills.GenShinInternal.GSSpecialAttack;
import com.dfdyz.epicacg.efmextra.skills.MutiSpecialSkill;
import com.dfdyz.epicacg.efmextra.skills.SAO.DualBladeSkill;
import com.dfdyz.epicacg.efmextra.skills.SAO.RapierSkill;
import com.dfdyz.epicacg.efmextra.skills.SAO.RapierSpicialAttackSkill;
import com.dfdyz.epicacg.efmextra.skills.SAO.SAOBasicAtkPatch;
import com.dfdyz.epicacg.efmextra.skills.SAO.SAOSingleSwordInternal;
import com.dfdyz.epicacg.efmextra.skills.SAO.SingleSwordSASkills;
import com.dfdyz.epicacg.efmextra.skills.SimpleWeaponSASkill;
import com.dfdyz.epicacg.efmextra.skills.TagSkill;
import com.dfdyz.epicacg.registry.Items;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import yesman.epicfight.api.data.reloader.SkillManager;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillCategories;
import yesman.epicfight.skill.SkillCategory;
import yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill;

public class MySkills {
    public static Skill MUTI_SPECIAL_ATTACK;
    public static Skill GS_Bow_FallAttackPatch;
    public static Skill GS_Bow_BasicAttackPatch;
    public static Skill GS_Bow_Internal;
    public static Skill SAO_SINGLESWORD_INTERNAL;
    public static Skill SAO_BASICATK_PATCH;
    public static Skill SAO_SINGLESWORD_SA;
    public static Skill BATTLE_SCYTHE_SA;
    public static Skill SAO_DUALSWORD;
    public static Skill SAO_SINGLESWORD;
    public static Skill SAO_RAPIER_A;
    public static Skill WEAPON_SKILL_RAPIER;
    public static Skill SAO_DUAL_SWORD_SA;
    public static Skill GS_YOIMIYA_SPECIALATK;

    public static void registerSkills() {
        SkillManager.register(MutiSpecialSkill::new, (Skill.Builder)Skill.createBuilder().setRegistryName(new ResourceLocation("epicacg", "muti_sa")).setCategory((SkillCategory)EpicACGSkillCategories.MutiSpecialAttack), (String)"epicacg", (String)"muti_sa");
        SkillManager.register(GSSpecialAttack::new, (Skill.Builder)((SimpleWeaponInnateSkill.Builder)SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder().setAnimations(new ResourceLocation("epicacg", "biped/gs_yoimiya/gs_yoimiya_sa")).setResource(Skill.Resource.WEAPON_INNATE_ENERGY).setRegistryName(new ResourceLocation("epicacg", "gs_yoimiya_sa"))), (String)"epicacg", (String)"gs_yoimiya_sa");
        SkillManager.register(GSFallAttack::new, (Skill.Builder)GSFallAttack.createBuilder().setCategory((SkillCategory)SkillCategories.AIR_ATTACK).setRegistryName(new ResourceLocation("epicacg", "gs_air_attack_patch")).setActivateType(Skill.ActivateType.ONE_SHOT).setResource(Skill.Resource.STAMINA), (String)"epicacg", (String)"gs_air_attack_patch");
        SkillManager.register(GSBasicAtkPatch::new, (Skill.Builder)GSBasicAtkPatch.createBuilder().setCategory((SkillCategory)SkillCategories.BASIC_ATTACK).setRegistryName(new ResourceLocation("epicacg", "gs_basic_attack_patch")).setActivateType(Skill.ActivateType.ONE_SHOT).setResource(Skill.Resource.NONE), (String)"epicacg", (String)"gs_basic_attack_patch");
        SkillManager.register(GSBowInternal::new, (Skill.Builder)GSBowInternal.GetBuilder("gs_bow_internal").setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE).setResource(Skill.Resource.NONE), (String)"epicacg", (String)"gs_bow_internal");
        SkillManager.register(TagSkill::new, (Skill.Builder)TagSkill.createBuilder(new ResourceLocation("epicacg", "sao_single_sword"), EpicACGSkillCategories.SAO_SINGLE_SWORD).setCreativeTab(Items.ITEM_TAB), (String)"epicacg", (String)"sao_single_sword");
        SkillManager.register(DualBladeSkill::new, (Skill.Builder)DualBladeSkill.createBuilder(new ResourceLocation("epicacg", "sao_dual_sword_skill")).setCreativeTab(Items.ITEM_TAB), (String)"epicacg", (String)"sao_dual_sword_skill");
        SkillManager.register(RapierSkill::new, (Skill.Builder)RapierSkill.createBuilder(new ResourceLocation("epicacg", "sao_rapier_skill")).setCreativeTab(Items.ITEM_TAB), (String)"epicacg", (String)"sao_rapier_skill");
        SkillManager.register(RapierSpicialAttackSkill::new, (Skill.Builder)RapierSpicialAttackSkill.createBuilder(new ResourceLocation("epicacg", "weapon_skill_rapier")).setResource(Skill.Resource.WEAPON_INNATE_ENERGY).setCategory((SkillCategory)SkillCategories.WEAPON_INNATE).setAnimation(new ResourceLocation("epicacg", "biped/sao_rapier/sao_rapier_dash_long")), (String)"epicacg", (String)"weapon_skill_rapier");
        SkillManager.register(SAOSingleSwordInternal::new, (Skill.Builder)SAOSingleSwordInternal.createBuilder().setCategory((SkillCategory)SkillCategories.WEAPON_PASSIVE).setRegistryName(new ResourceLocation("epicacg", "sao_single_sword_internal")).setResource(Skill.Resource.NONE), (String)"epicacg", (String)"sao_single_sword_internal");
        SkillManager.register(SAOBasicAtkPatch::new, (Skill.Builder)SAOBasicAtkPatch.createBuilder().setCategory((SkillCategory)SkillCategories.BASIC_ATTACK).setActivateType(Skill.ActivateType.ONE_SHOT).setResource(Skill.Resource.NONE).setRegistryName(new ResourceLocation("epicacg", "sao_basic_attack_patch")), (String)"epicacg", (String)"sao_basic_attack_patch");
        SkillManager.register(SingleSwordSASkills::new, (Skill.Builder)SingleSwordSASkills.createBuilder(new ResourceLocation("epicacg", "single_sword_sa")).setCategory((SkillCategory)SkillCategories.WEAPON_INNATE).setAnimations(new ResourceLocation("epicfight", "biped/combat/sword_auto1")), (String)"epicacg", (String)"single_sword_sa");
        SkillManager.register(SimpleWeaponSASkill::new, (Skill.Builder)((SimpleWeaponInnateSkill.Builder)SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder().setAnimations(new ResourceLocation("epicacg", "biped/battle_scythe/battle_scythe_sa1")).setResource(Skill.Resource.WEAPON_INNATE_ENERGY).setRegistryName(new ResourceLocation("epicacg", "battle_scythe_sa"))), (String)"epicacg", (String)"battle_scythe_sa");
        SkillManager.register(SimpleWeaponSASkill::new, (Skill.Builder)((SimpleWeaponInnateSkill.Builder)SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder().setAnimations(new ResourceLocation("epicacg", "biped/sao_dual_sword/sao_dual_sword_sa1")).setResource(Skill.Resource.WEAPON_INNATE_ENERGY).setRegistryName(new ResourceLocation("epicacg", "sao_dual_sword_sa"))), (String)"epicacg", (String)"sao_dual_sword_sa");
    }

    public static void BuildSkills(SkillBuildEvent event) {
        Logger LOGGER = LogUtils.getLogger();
        LOGGER.info("Build EpicACG Skill");
        MUTI_SPECIAL_ATTACK = event.build("epicacg", "muti_sa");
        GS_YOIMIYA_SPECIALATK = event.build("epicacg", "gs_yoimiya_sa");
        GS_Bow_FallAttackPatch = event.build("epicacg", "gs_air_attack_patch");
        GS_Bow_BasicAttackPatch = event.build("epicacg", "gs_basic_attack_patch");
        GS_Bow_Internal = event.build("epicacg", "gs_bow_internal");
        SAO_BASICATK_PATCH = event.build("epicacg", "sao_basic_attack_patch");
        SAO_SINGLESWORD_INTERNAL = event.build("epicacg", "sao_single_sword_internal");
        SAO_SINGLESWORD_SA = event.build("epicacg", "single_sword_sa");
        BATTLE_SCYTHE_SA = event.build("epicacg", "battle_scythe_sa");
        SAO_SINGLESWORD = event.build("epicacg", "sao_single_sword");
        SAO_DUALSWORD = event.build("epicacg", "sao_dual_sword_skill");
        SAO_RAPIER_A = event.build("epicacg", "sao_rapier_skill");
        WEAPON_SKILL_RAPIER = event.build("epicacg", "weapon_skill_rapier");
        SAO_DUAL_SWORD_SA = event.build("epicacg", "sao_dual_sword_sa");
    }
}

