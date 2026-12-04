package com.voidjam.wmc.port.vergil;

/** Four separate bars. A lethal hit consumes at most one bar. */
public final class VergilEncounterState {
    private int phase = 1;
    public int phase() { return phase; }
    public void restore(int saved) { phase = Math.max(1, Math.min(4, saved)); }
    public boolean advance() {
        if (phase == 4) return false;
        ++phase;
        return true;
    }
    public boolean demonUnlocked() { return phase >= 2; }
    public boolean angelUnlocked() { return phase >= 3; }
    public boolean doppelgangerUnlocked() { return phase == 4; }
    public static boolean useSummonedSwords(double distanceSquared) { return distanceSquared > 100.0; }
}
