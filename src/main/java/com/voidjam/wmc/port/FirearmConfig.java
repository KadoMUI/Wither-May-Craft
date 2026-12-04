package com.voidjam.wmc.port;

import java.util.EnumMap;
import net.minecraftforge.common.ForgeConfigSpec;

public final class FirearmConfig {
    public record Settings(ForgeConfigSpec.DoubleValue damage, ForgeConfigSpec.IntValue cooldown,
                           ForgeConfigSpec.DoubleValue range, ForgeConfigSpec.IntValue pellets,
                           ForgeConfigSpec.DoubleValue spread) {}

    public static final ForgeConfigSpec SPEC;
    public static final EnumMap<GunProfile, Settings> GUNS = new EnumMap<>(GunProfile.class);
    public static final ForgeConfigSpec.DoubleValue ROCKET_POWER, ROCKET_SPEED;
    public static final ForgeConfigSpec.IntValue ROCKET_LIFETIME, CHARGE_TICKS;
    public static final ForgeConfigSpec.BooleanValue ROCKET_BLOCK_DAMAGE, TRACERS;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.comment("Damage uses Minecraft health points (2 points = 1 heart). No ammunition items are required.").push("firearms");
        TRACERS = b.comment("Show bullet trails to nearby players.").define("tracers", true);
        for (GunProfile profile : GunProfile.values()) {
            b.push(profile.configName);
            var damage = b.defineInRange("damagePerBullet", profile.defaultDamage, 0, 1000);
            var cooldown = b.defineInRange("cooldownTicks", profile.defaultCooldown, 1, 1200);
            var range = b.defineInRange("rangeBlocks", profile.defaultRange, 0, 128);
            var pellets = b.defineInRange("bulletCount", profile.defaultPellets, 0, 32);
            var spread = b.defineInRange("spreadDegrees", profile.defaultSpread, 0, 45);
            GUNS.put(profile, new Settings(damage, cooldown, range, pellets, spread));
            b.pop();
        }
        b.push("blueRoseCharge");
        CHARGE_TICKS = b.comment("Full charge time; half charge gives 1.5x damage, full charge gives 2.25x.")
            .defineInRange("fullChargeTicks", 40, 2, 1200);
        b.pop().push("rocket");
        ROCKET_POWER = b.defineInRange("explosionPower", 2.5, 0.1, 8);
        ROCKET_SPEED = b.defineInRange("speedBlocksPerTick", 1.5, 0.1, 8);
        ROCKET_LIFETIME = b.defineInRange("lifetimeTicks", 80, 1, 1200);
        ROCKET_BLOCK_DAMAGE = b.comment("False keeps blocks intact. True follows normal mob-griefing explosion rules.")
            .define("destroyBlocks", false);
        b.pop().pop();
        SPEC = b.build();
    }

    private FirearmConfig() {}
}
