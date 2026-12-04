package com.voidjam.wmc.port.mixin;
import com.voidjam.wmc.port.trish.TrishPatch;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.animation.property.AnimationParameters;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
/** Pinned WOM 2.0.171: only the two sound callbacks cast the scythe holder to Player. */
@Mixin(targets="reascer.wom.gameasset.WOMAnimations",remap=false)
public abstract class TrishAntitheusSoundMixin {
 @Inject(method={"lambda$build$178","lambda$build$176"},at=@At("HEAD"),cancellable=true,require=1,remap=false)
 private static void wmc$trishScytheSound(LivingEntityPatch<?> patch,AssetAccessor<?> animation,AnimationParameters parameters,CallbackInfo callback){
  if(!(patch instanceof TrishPatch))return;
  var entity=patch.getOriginal();
  // Both are native CLIENT events with WHOOSH_BIG, PLAYERS category, volume 1 and pitch 1.
  if(entity.level().isClientSide)entity.level().playLocalSound(entity.getX(),entity.getY(),entity.getZ(),yesman.epicfight.gameasset.EpicFightSounds.WHOOSH_BIG.get(),net.minecraft.sounds.SoundSource.PLAYERS,1,1,false);
  callback.cancel();
 }
}
