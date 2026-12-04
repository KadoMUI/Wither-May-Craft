package com.voidjam.wmc.port;

public enum GunProfile {
    EBONY("ebony", 3, 4, 48, 1, 0.35),
    EBONY_IVORY("ebony_ivory", 3, 4, 48, 2, 0.55),
    BLUE_ROSE("blue_rose", 8, 12, 64, 1, 0.15),
    COYOTE("coyote", 2, 20, 18, 8, 5),
    BAZOOKA("bazooka", 0, 40, 0, 0, 0);

    public final String configName;
    public final double defaultDamage, defaultRange, defaultSpread;
    public final int defaultCooldown, defaultPellets;

    GunProfile(String name, double damage, int cooldown, double range, int pellets, double spread) {
        this.configName = name;
        this.defaultDamage = damage;
        this.defaultCooldown = cooldown;
        this.defaultRange = range;
        this.defaultPellets = pellets;
        this.defaultSpread = spread;
    }
}
