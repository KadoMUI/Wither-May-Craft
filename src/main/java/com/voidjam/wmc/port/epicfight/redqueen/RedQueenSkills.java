package com.voidjam.wmc.port.epicfight.redqueen;
import com.voidjam.wmc.port.epicfight.LegacyParticles;
import yesman.epicfight.api.animation.AnimationManager.*;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.skill.SkillCategories;
import yesman.epicfight.skill.dodge.DodgeSkill;
public final class RedQueenSkills {
 public static AnimationAccessor<CancelableDodgeAnimation> BACK, LEFT, RIGHT;
 public static DodgeMasterSkill DODGEMASTER;
 public static void animations(AnimationBuilder builder) {
  BACK = dodge(builder,"back"); LEFT = dodge(builder,"left"); RIGHT = dodge(builder,"right");
 }
 private static AnimationAccessor<CancelableDodgeAnimation> dodge(AnimationBuilder builder,String direction) {
  return builder.nextAccessor("legacy/biped/skill/dodgemaster_"+direction, accessor -> {
   var animation = new CancelableDodgeAnimation(0.05f,0.0f,0.2f,accessor,0.6f,1.65f);
   animation.addEvents(AnimationEvent.InTimeEvent.create(0.0f,(patch,self,params)-> {
     var entity=patch.getOriginal();
     entity.playSound(EpicFightSounds.WHOOSH_BIG.get(),1.0f,2.0f);
     entity.level().addParticle(LegacyParticles.WHITE_AFTER_IMAGE.get(),entity.getX(),entity.getY(),entity.getZ(),
      Double.longBitsToDouble(entity.getId()),0.0,0.0);
    },AnimationEvent.Side.CLIENT));
   return animation;
  });
 }
 public static void register(SkillBuildEvent event) {
  // Modern category validation requires the skill to match WMC's weapon-passive slot.
  var builder = DodgeSkill.createDodgeBuilder().setAnimations(BACK,BACK,RIGHT,LEFT);
  builder.setCategory(SkillCategories.WEAPON_PASSIVE);
  // Builder is SkillBuilder<DodgeSkill>; the factory still creates DodgeMasterSkill.
  DODGEMASTER=(DodgeMasterSkill)event.createRegistryWorker("wmc").<DodgeSkill,DodgeSkill.Builder>build("dodge_master",DodgeMasterSkill::new,
   builder);
 }
}
