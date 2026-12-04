package com.voidjam.wmc.port.mixin;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.redqueen.RedQueenSkills;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.skill.*;
/** Modern control lookup adapter; affects only DODGE while holding Red Queen. */
@Pseudo
@Mixin(targets="yesman.epicfight.client.events.engine.ControlEngine",remap=false)
public abstract class RedQueenDodgeControlMixin {
 @Redirect(method="*",at=@At(value="INVOKE",target="Lyesman/epicfight/client/world/capabilites/entitypatch/player/LocalPlayerPatch;getSkill(Lyesman/epicfight/skill/SkillSlot;)Lyesman/epicfight/skill/SkillContainer;",remap=false),require=1)
 private SkillContainer wmc$redQueenDodge(LocalPlayerPatch player,SkillSlot slot) {
  if (slot==SkillSlots.DODGE && player.getOriginal().getMainHandItem().getItem()==WMCContentPort.RED_QUEEN.get()) {
   var passive=player.getSkill(SkillSlots.WEAPON_PASSIVE);
   if (passive.hasSkill(RedQueenSkills.DODGEMASTER)) return passive;
  }
  return player.getSkill(slot);
 }
}
