package com.voidjam.wmc.port.mixin;

import com.voidjam.wmc.port.finalboss.ChaosFireball;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

/** Reflect a projectile contacted by the native swept attack collider before living-only hit filtering. */
@Mixin(value=AttackAnimation.Phase.class,remap=false)
public abstract class ChaosFireballReflectionMixin {
    @Inject(method="getCollidingEntities",at=@At("RETURN"),remap=false)
    private void wmc$reflectFireball(LivingEntityPatch<?> patch,AttackAnimation attack,float previousTime,
                                     float time,float speed,CallbackInfoReturnable<List<Entity>> callback) {
        if (!(patch.getOriginal() instanceof Player player) || player.level().isClientSide) return;
        for (Entity entity:callback.getReturnValue()) {
            if (entity instanceof ChaosFireball fireball && player.hasLineOfSight(fireball)) fireball.reflect(player);
        }
    }
}
