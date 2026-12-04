package com.voidjam.wmc.port.deviltrigger;

/** Runnable without Minecraft: tests the actual runtime meter implementation. */
public final class DevilTriggerMeterTests {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        var empty = new DevilTriggerMeter(0, false, 0);
        check(!empty.toggle(), "Cannot activate empty gauge");
        empty.gain(29.99);
        check(!empty.toggle(), "Threshold is exactly 30");
        empty.gain(0.01);
        check(empty.toggle() && empty.active(), "Damage charges to activation threshold");
        empty.gain(100);
        check(empty.charge() == 30, "No charge gained while active");
        int heals = 0;
        for (int i = 0; i < 120; i++) if (empty.tick()) heals++;
        check(empty.charge() == 0 && !empty.active() && heals == 6, "30 charge lasts six seconds, heals once per second");
        var full = new DevilTriggerMeter(0, false, 0);
        full.gain(300);
        check(full.charge() == 100 && full.toggle(), "Gauge caps at 100");
        for (int i = 0; i < 20; i++) full.tick();
        check(full.charge() == 95 && full.elapsed() == 0, "Exact five points per second");
        check(full.toggle() && !full.active() && full.charge() == 95, "Manual stop keeps remaining gauge");
        check(!full.tick(), "Inactive state neither drains nor heals");
        full.toggle();
        for (int i = 0; i < 9; i++) check(!full.tick(), "No early healing");
        var restored = new DevilTriggerMeter(full.charge(), full.active(), full.elapsed());
        for (int i = 0; i < 10; i++) check(!restored.tick(), "Restored healing clock is preserved");
        check(restored.tick(), "Restored state heals at its twentieth tick");
        restored.die();
        check(!restored.active() && restored.charge() == 0 && restored.elapsed() == 0, "Death clears all transformation state");
        var invalid = new DevilTriggerMeter(Double.NaN, true, -100);
        invalid.gain(Double.POSITIVE_INFINITY); invalid.gain(-10);
        check(invalid.charge() == 0 && !invalid.active(), "Invalid charge cannot activate or bypass thresholds");
        check(new DevilTriggerMeter(200, false, 21).charge() == 100, "Deserialized charge clamps");
        for (int capacity : new int[] {1, 29, 30, 100, 999}) {
            var adjustable = new DevilTriggerMeter(0, false, 0, capacity);
            adjustable.gain(Math.min(30, capacity) - .25);
            check(!adjustable.toggle(), "Configured threshold rejects partial charge");
            adjustable.gain(2000);
            check(adjustable.charge() == capacity && adjustable.toggle(), "Configured capacity caps and activates");
            for (int tick = 1; tick <= capacity * 4; tick++) {
                adjustable.tick();
                check(adjustable.active() == (tick < capacity * 4), "Exact configured full-charge duration");
            }
            check(adjustable.charge() == 0, "Configured duration ends at zero");
        }
        check(new DevilTriggerMeter(999, false, 0, 999).charge() == 999, "Restored high charge is retained");
        var shrunk = new DevilTriggerMeter(999, true, 9, 29);
        check(shrunk.charge() == 29 && shrunk.active() && shrunk.elapsed() == 9, "Reducing capacity clamps without interrupting form");
        check(shrunk.toggle() && shrunk.charge() == 29, "Manual exit preserves configured charge");
        check(new DevilTriggerMeter(50, false, 0, 999).charge() == 50, "Increasing capacity grants no free charge");
        check(new DevilTriggerMeter(10, false, 0, -2).capacity() == 1, "Invalid low capacity clamps");
        check(new DevilTriggerMeter(2000, false, 0, 2000).capacity() == 999, "Invalid high capacity clamps");
        var orbMeter = new DevilTriggerMeter(0, false, 0, 125);
        orbMeter.grantCharge(50);
        check(orbMeter.charge() == 50 && orbMeter.toggle(), "White orb grants 50 charge");
        orbMeter.grantCharge(50);
        check(orbMeter.active() && orbMeter.charge() == 100, "White orb refills during DT");
        orbMeter.grantCharge(125);
        check(orbMeter.charge() == 125, "Gold orb fills upgraded capacity");
        orbMeter.grantCharge(-50);
        check(orbMeter.charge() == 125, "Invalid orb charge is ignored");
        check(DevilTriggerMeter.DAMAGE_BONUS == .5 && DevilTriggerMeter.SPEED_BONUS == .25 && DevilTriggerMeter.HEAL_PER_SECOND == 2,
            "User-selected strong boosts");
        System.out.println("PASS: actual DevilTriggerMeter activation threshold, combat gain/cap, active-gain exclusion, exact drain/heal cadence, manual stop, persisted clock, death reset, input clamping and selected bonuses.");
    }
}
