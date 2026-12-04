package com.voidjam.wmc.port.finalboss;

/** Phase limits and gun-stun timings in server ticks. */
public final class FinalBossRules {
    public static int ariusHealth(int phase) { return phase == 1 ? 250 : 350; }
    public static int mundusHealth(int phase) { return phase == 2 ? 400 : 650; }
    public static int gunStunTicks(int phase) { return phase == 1 ? 60 : phase == 2 ? 120 : 0; }
    public static boolean allowsMundusDamage(int phase, boolean stunned, boolean gun, boolean devilTrigger, boolean sword) {
        return phase == 3 ? devilTrigger || sword : stunned || gun;
    }
    public static final int PHASE_TRANSITION_TICKS = 30;
    public static final int ARIUS_SWORD_SWAP_TICKS = 15;
    public static final int ARIUS_DEATH_TICKS = 30;
    public static final int ARGOSAX_EMERGENCE_TICKS = 20;
    public static final float ARGOSAX_EMERGENCE_POWER = 4F;
    public static final int ARGOSAX_STRIKES = 10;
    public static final int ARGOSAX_STRIKE_TICKS = 6;
    public static final int ARGOSAX_COMBO_TICKS = ARGOSAX_STRIKES * ARGOSAX_STRIKE_TICKS;
    public static final float ARGOSAX_HEIGHT = 4.5F;
    public static final float ARGOSAX_WIDTH = 5.0F;
    public static final float ARGOSAX_SCALE = ARGOSAX_HEIGHT / 3.5071899F;
    public static final float MUNDUS_HEIGHT = 9.0F;
    public static final float MUNDUS_WIDTH = 7.90F;
    public static final float MUNDUS_SCALE = MUNDUS_HEIGHT / 3.799771F;
    public static final double ARGOSAX_TRIGGER_RANGE = 6.0 * ARGOSAX_SCALE;
    public static final double ARGOSAX_MELEE_RANGE = 3.8 * ARGOSAX_SCALE;
    public static final int ARGOSAX_RETREAT_TICKS = 16;
    public static float argosaxPhaseStart(int strike) { return strike * ARGOSAX_STRIKE_TICKS / 20F; }
    private FinalBossRules() {}
}
