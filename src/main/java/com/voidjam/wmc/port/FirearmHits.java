package com.voidjam.wmc.port;

import com.voidjam.wmc.port.Ballistics;
import com.voidjam.wmc.port.RocketEntity;
import com.voidjam.wmc.port.epicfight.LegacyShootingAnimations;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import reascer.wom.gameasset.animations.weapons.AnimsNapoleon;

/** Shared firearm classification for enemy stun and damage gates. */
public final class FirearmHits {
    private FirearmHits() {}
    public static boolean isFirearmHit(DamageSource source) {
        // A native EF shot can hit with a swept weapon collider rather than
        // spawning a projectile. Its animation is authoritative gun metadata.
        Entity direct = source.getDirectEntity();
        if (!(source.getEntity() instanceof Player)
            && !(direct instanceof Projectile projectile && projectile.getOwner() instanceof Player)) return false;
        if (source.is(Ballistics.BULLET) || source.is(LegacyEnderBullet.DAMAGE_TYPE)
            || direct instanceof LegacyEnderBullet || direct instanceof RocketEntity
            || direct instanceof reascer.wom.world.entity.projectile.NapoleonBullet) return true;
        if (!(source instanceof EpicFightDamageSource epic)) return false;
        var animation = epic.getAnimation();
        if (animation == null) return false;
        return animation.equals(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_3)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_DASH)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_2)
            || animation.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_3)
            || animation.equals(AnimsNapoleon.NAPOLEON_SHOOT_1)
            || animation.equals(AnimsNapoleon.NAPOLEON_SHOOT_2)
            || animation.equals(AnimsNapoleon.NAPOLEON_SHOOT_3)
            || animation.equals(AnimsNapoleon.NAPOLEON_AUSTERLITZ_SHOOT)
            || animation.equals(AnimsNapoleon.NAPOLEON_WATERLOW_SHOOT)
            || animation.equals(AnimsNapoleon.NAPOLEON_SHOT)
            || animation.equals(AnimsNapoleon.NAPOLEON_OVERLOADED_SHOT)
            || animation.equals(AnimsNapoleon.NAPOLEON_VERDUN);
    }

}
