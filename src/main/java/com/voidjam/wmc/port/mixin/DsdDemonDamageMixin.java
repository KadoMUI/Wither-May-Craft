package com.voidjam.wmc.port.mixin;
import com.voidjam.wmc.port.vergil.DsdDemonMode;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
/** Native graph base damage factor, before animation/extra damage and normal mitigation. */
@Pseudo @Mixin(targets="yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch",remap=false)
public abstract class DsdDemonDamageMixin {
 @Inject(method="getModifiedBaseDamage",at=@At("RETURN"),cancellable=true,require=1,remap=false)
 private void wmc$dsdDemonDamage(float base,CallbackInfoReturnable<Float> callback){
  var player=((PlayerPatch<?>)(Object)this).getOriginal();if(player instanceof ServerPlayer server)callback.setReturnValue(callback.getReturnValue()*DsdDemonMode.damageFactor(server)*com.voidjam.wmc.port.vergil.ForceEdgeAngelMode.damageFactor(server));
 }
}
