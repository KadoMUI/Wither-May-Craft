package com.voidjam.wmc.port.epicfight.swords;
import java.util.Set;
import com.voidjam.wmc.port.epicfight.SwordAnimations;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.skill.*;
import yesman.epicfight.skill.weaponinnate.*;
import yesman.epicfight.world.damagesource.*;
public final class SwordSkills {
 public static ConditionalWeaponInnateSkill TSUNAMI;
 public static TrueBerserkSkill TRUE_BERSERK;
 public static void register(SkillBuildEvent event) {
  var worker=event.createRegistryWorker("wmc");
  TSUNAMI=worker.build("tsunami",ConditionalWeaponInnateSkill::new,ConditionalWeaponInnateSkill.createConditionalWeaponInnateBuilder()
   .setSelector(patch->patch.getOriginal().isInWaterOrRain()?1:0).setAnimations(SwordAnimations.TSUNAMI,SwordAnimations.TSUNAMI_REINFORCED));
  TSUNAMI.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER,ValueModifier.adder(100))
   .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG,Set.of(EpicFightDamageTypeTags.WEAPON_INNATE))
   .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.KNOCKDOWN);
  TRUE_BERSERK=worker.build("true_berserk",TrueBerserkSkill::new,new SkillBuilder<TrueBerserkSkill>()
   .setCategory(SkillCategories.WEAPON_INNATE).setResource(Skill.Resource.WEAPON_CHARGE));
  // The original skill uses these two maps only for tooltips; its registerProperties returns itself.
  TRUE_BERSERK.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER,ValueModifier.multiplier(1.2f))
   .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER,ValueModifier.setter(8))
   .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE,Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create()))
   .newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER,ValueModifier.multiplier(2))
   .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER,ValueModifier.adder(10))
   .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE,Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create()));
 }
}
