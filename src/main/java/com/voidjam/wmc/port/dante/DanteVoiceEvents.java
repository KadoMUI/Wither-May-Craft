package com.voidjam.wmc.port.dante;

import com.voidjam.wmc.port.epicfight.LegacyShootingAnimations;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

@Mod.EventBusSubscriber(modid="wmc")
public final class DanteVoiceEvents {
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void gunKill(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide) return;
        DamageSource source=event.getSource();
        if (!(source.getEntity() instanceof DanteEntity dante) || !isPistolAttack(source)) return;
        dante.say(DanteSounds.JACKPOT.get());
    }

    private static boolean isPistolAttack(DamageSource source) {
        // Delayed projectile kills remain attributed to the shot even after a weapon swap.
        if (source.getDirectEntity() instanceof LegacyEnderBullet || source.is(LegacyEnderBullet.DAMAGE_TYPE)) return true;
        if (!(source instanceof EpicFightDamageSource epic)) return false;
        var animation=epic.getAnimation();
        return animation!=null&&(animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT)
            ||animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO)
            ||animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_2)
            ||animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_3));
    }
    private DanteVoiceEvents(){}
}
