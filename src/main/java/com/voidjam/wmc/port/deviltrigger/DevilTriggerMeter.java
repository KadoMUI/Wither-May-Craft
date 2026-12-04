package com.voidjam.wmc.port.deviltrigger;

/** User-selected transformation rules; independent of rendering and Minecraft. */
public final class DevilTriggerMeter {
    public static final double CAPACITY = 100;
    public static final double MINIMUM_ACTIVATION = 30;
    public static final double DRAIN_PER_TICK = 5.0 / 20.0;
    public static final double DAMAGE_BONUS = 0.50;
    public static final double SPEED_BONUS = 0.25;
    public static final float HEAL_PER_SECOND = 2;
    private final int capacity;
    private double charge;
    private boolean active;
    private int elapsed;

    public DevilTriggerMeter(double charge, boolean active, int elapsed) {
        this(charge, active, elapsed, (int) CAPACITY);
    }
    public DevilTriggerMeter(double charge, boolean active, int elapsed, int capacity) {
        this.capacity = clampCapacity(capacity);
        this.charge = Double.isFinite(charge) ? Math.max(0, Math.min(this.capacity, charge)) : 0;
        this.active = active && this.charge > 0;
        this.elapsed = Math.max(0, elapsed) % 20;
    }
    public static int clampCapacity(int capacity) { return Math.max(1, Math.min(999, capacity)); }
    public int capacity() { return capacity; }
    public double minimumActivation() { return Math.min(MINIMUM_ACTIVATION, capacity); }
    public double charge() { return charge; }
    public boolean active() { return active; }
    public int elapsed() { return elapsed; }
    public void gain(double damage) {
        if (!active && Double.isFinite(damage) && damage > 0) charge = Math.min(capacity, charge + damage);
    }
    // Orb pickups and revival refill the meter even during an active transformation.
    public void grantCharge(double amount) {
        if (Double.isFinite(amount) && amount > 0) charge = Math.min(capacity, charge + amount);
    }
    public boolean toggle() {
        if (active) { stop(); return true; }
        if (charge < minimumActivation()) return false;
        active = true;
        elapsed = 0;
        return true;
    }
    /** Drains on each server tick; returns true on a completed healing second. */
    public boolean tick() {
        if (!active) return false;
        charge = Math.max(0, charge - DRAIN_PER_TICK);
        boolean heal = ++elapsed == 20;
        if (heal) elapsed = 0;
        if (charge == 0) stop();
        return heal;
    }
    public void stop() { active = false; elapsed = 0; }
    public void die() { charge = 0; stop(); }
}
