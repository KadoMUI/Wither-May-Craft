package com.voidjam.wmc.port.epicfight.rebellion;
import java.util.Set;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.skill.*;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;
public final class RebellionSkills {
 public static SoulSnatchSkill SOUL_SNATCH;
 public static RuinePassive PASSIVE;
 /** EF 18 consumeStamina: insufficient stamina makes no change, then reset action delay. */
 public static boolean consumeStamina(yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch<?> patch, float amount) {
  float current=patch.getStamina();if(current<amount)return false;
  patch.setStamina(current-amount);patch.resetActionTick();return true;
 }
 public static void register(SkillBuildEvent event) {
  var worker=event.createRegistryWorker("wmc");
  PASSIVE=worker.build("ruine_passive", RuinePassive::new, new SkillBuilder<RuinePassive>().setCategory(SkillCategories.WEAPON_PASSIVE));
  SOUL_SNATCH=worker.build("plunder_perdition", SoulSnatchSkill::new, new SkillBuilder<SoulSnatchSkill>().setCategory(SkillCategories.WEAPON_INNATE).setResource(Skill.Resource.WEAPON_CHARGE));
  SOUL_SNATCH.newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER,ValueModifier.multiplier(0.7f))
   .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER,ValueModifier.setter(20.0f))
   .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE,Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])))
   .newProperty().addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER,ValueModifier.multiplier(1.3f))
   .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER,ValueModifier.setter(20.0f))
   .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE,Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])));
 }
}
