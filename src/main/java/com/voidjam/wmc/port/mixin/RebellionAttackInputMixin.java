package com.voidjam.wmc.port.mixin;

import com.voidjam.wmc.port.epicfight.client.HeartpiercerClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Keep EF's normal attack consumer from competing with the Rebellion chord. */
@Pseudo
@Mixin(targets="yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch",remap=false)
public abstract class RebellionAttackInputMixin {
 @Inject(method="canPlayAttackAnimation",at=@At("HEAD"),cancellable=true,require=1,remap=false)
 private void wmc$millionStabsInput(CallbackInfoReturnable<Boolean> callback) {
  if(HeartpiercerClient.interceptAttack() || com.voidjam.wmc.port.vergil.DsdJudgementCutClient.interceptAttack() || com.voidjam.wmc.port.vergil.DsdDemonClient.interceptAttack() || com.voidjam.wmc.port.vergil.ForceEdgeAngelClient.interceptAttack()) callback.setReturnValue(false);
 }
}
