package com.voidjam.wmc.port.epicfight.solar;
import java.util.Set;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.collider.OBBCollider;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.api.forgeevent.WeaponCapabilityPresetRegistryEvent;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCapability;
import yesman.epicfight.world.capabilities.item.WeaponCapabilityPresets;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;
import net.minecraft.resources.ResourceLocation;
import com.voidjam.wmc.port.epicfight.LegacyParticles;
/** Authorized replacement: base Solar Brasero, without Solar's heat/passive system. */
public final class RedQueenSolarSpecial extends SimpleWeaponInnateSkill {
 public static final OBBCollider COLLIDER = new OBBCollider(7.0,7.0,7.0,0.0,0.0,0.0);
 public static AnimationAccessor<SolarBraseroAnimation> BRASERO;
 public static RedQueenSolarSpecial SKILL;
 public RedQueenSolarSpecial(Builder builder) { super(builder); }
 public static void animations(AnimationBuilder builder) {
  BRASERO=builder.nextAccessor("solar/biped/skill/solar_brasero", accessor -> {
   var animation=new SolarBraseroAnimation(0.3f, accessor, Armatures.BIPED,
    new AttackAnimation.Phase(0.0f,0.45f,0.65f,1.0f,Float.MAX_VALUE,Armatures.BIPED.get().rootJoint,COLLIDER));
   animation.addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER,ValueModifier.multiplier(1.0f));
   animation.addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER,ValueModifier.multiplier(4.0f));
   animation.addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER,ValueModifier.multiplier(4.0f));
   animation.addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD);
   animation.addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG,Set.of(EpicFightDamageTypeTags.WEAPON_INNATE));
   animation.addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE,LegacyParticles.SOLAR_BRASERO_HIT);
   animation.addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND,EpicFightSounds.BLUNT_HIT_HARD.get());
   animation.addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED,1.2f);
   animation.addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER,null);
   animation.addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true);
   // Source heat/charging events act only with Solar's own passive/innate equipped.
   // Red Queen retains Dodgemaster; those events intentionally have no counterpart.
   return animation;
  });
 }
 public static void skills(SkillBuildEvent event) {
  SKILL=(RedQueenSolarSpecial)event.createRegistryWorker("wmc").build("redqueen_solar_brasero",RedQueenSolarSpecial::new,
   SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder().setAnimations(BRASERO));
 }
 @Override public java.util.List<net.minecraft.network.chat.Component> getTooltipOnItem(net.minecraft.world.item.ItemStack stack, CapabilityItem cap, yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch<?> player) {
  return java.util.List.of(net.minecraft.network.chat.Component.translatable(getTranslationKey()).append(net.minecraft.network.chat.Component.literal(String.format("[%.0f]", consumption)).withStyle(net.minecraft.ChatFormatting.AQUA)), net.minecraft.network.chat.Component.translatable(getTranslationKey()+".tooltip").withStyle(net.minecraft.ChatFormatting.DARK_GRAY));
 }
 @Override public RedQueenSolarSpecial registerPropertiesToAnimation() { return this; }
 public static void presets(WeaponCapabilityPresetRegistryEvent event) {
  event.getTypeEntry().put(new ResourceLocation("wmc","redqueen_solar"),
   com.voidjam.wmc.port.epicfight.LegacyWeaponPresets.REDQUEEN);
 }
}
