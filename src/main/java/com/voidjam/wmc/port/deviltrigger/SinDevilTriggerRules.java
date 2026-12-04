package com.voidjam.wmc.port.deviltrigger;

/** Sin adds percentage points to normal DT and raises the ordinary jump apex. */
public final class SinDevilTriggerRules {
    public static final double DAMAGE_BONUS = .50;
    public static final double SPEED_BONUS = .10;
    public static final double HEIGHT_MULTIPLIER = 1.10;
    public static double damageBonus(boolean sin) {
        return DevilTriggerMeter.DAMAGE_BONUS + (sin ? DAMAGE_BONUS : 0);
    }
    public static double speedBonus(boolean sin) {
        return DevilTriggerMeter.SPEED_BONUS + (sin ? SPEED_BONUS : 0);
    }
    /** Vanilla airborne vertical motion: movement followed by gravity and drag. */
    public static double apex(double velocity) {
        double height = 0;
        for (int tick = 0; velocity > 0 && tick < 4096; tick++) {
            height += velocity;
            velocity = (velocity - .08) * (double) .98F;
        }
        return height;
    }
    public static double jumpVelocity(double velocity) {
        if (!Double.isFinite(velocity) || velocity <= 0 || velocity > 100) return velocity;
        double target = apex(velocity) * HEIGHT_MULTIPLIER;
        double low = velocity, high = velocity * 2;
        for (int i = 0; i < 60; i++) {
            double middle = (low + high) / 2;
            if (apex(middle) < target) low = middle; else high = middle;
        }
        return (low + high) / 2;
    }
    private SinDevilTriggerRules() {}
}
