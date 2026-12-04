package com.voidjam.wmc.port.mixin;

import com.hm.efn.entity.effect.BlastSummonedSwordEntity;
import com.hm.efn.entity.effect.SummonedSwordEntity_In;
import com.merlin204.avalon.entity.vfx.VFXEntityPatch;
import com.voidjam.wmc.port.vergil.VergilPatch;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

/** Nightfall 3.4.2's In formation casts its owner to a player before delegating. */
@Pseudo
@Mixin(targets = "com.hm.efn.entity.effect.SummonedSwordPatch_In", remap = false)
public abstract class VergilSummonedSwordOwnerMixin extends VFXEntityPatch<SummonedSwordEntity_In> {
    @Inject(method = "attack", at = @At("HEAD"), cancellable = true, require = 1, remap = false)
    private void wmc$vergilOwnerAttack(EpicFightDamageSource source, Entity target, InteractionHand hand,
            CallbackInfoReturnable<AttackResult> callback) {
        var ownerPatch = getOwnerPatch();
        if (!(ownerPatch instanceof VergilPatch) || !shouldUseOwnerAttack()) return;
        // Preserve all three native In-formation exclusions and the original
        // source/hand. Only the unused ServerPlayerPatch cast is bypassed.
        var owner = original.getOwner();
        if (owner != null && (target == owner
                || target instanceof SummonedSwordEntity_In swords && swords.getOwner() == owner
                || target instanceof BlastSummonedSwordEntity blast && blast.getOwner() == owner)) {
            callback.setReturnValue(AttackResult.missed(0));
            return;
        }
        callback.setReturnValue(ownerPatch.attack(source, target, hand));
    }
}
