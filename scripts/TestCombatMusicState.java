import com.voidjam.wmc.port.music.CombatMusicState;

public final class TestCombatMusicState {
    private static void expect(String wanted, String actual) {
        if (!java.util.Objects.equals(wanted, actual)) throw new AssertionError(wanted + " != " + actual);
    }
    public static void main(String[] args) {
        var state = new CombatMusicState();
        int[] picks = {0};
        java.util.function.IntUnaryOperator random = bound -> {
            if (bound != 4) throw new AssertionError("Only four general tracks");
            return picks[0]++ % bound;
        };
        expect(null, state.update(false, false, false, random));
        expect("devil_trigger", state.update(false, false, true, random));
        if (picks[0] != 0) throw new AssertionError("DT outside combat does not start an encounter");
        expect("taste_the_blood_evolved", state.update(true, false, false, random));
        for (int tick=0;tick<500;tick++) expect("taste_the_blood_evolved", state.update(true, false, false, random));
        expect("devil_trigger", state.update(true, false, true, random));
        expect("taste_the_blood_evolved", state.update(true, false, false, random));
        expect("bury_the_light", state.update(true, true, false, random));
        for (int phase=1;phase<=4;phase++) expect("bury_the_light", state.update(true, true, false, random));
        expect("devil_trigger", state.update(true, true, true, random));
        expect("bury_the_light", state.update(true, true, false, random));
        expect("taste_the_blood_evolved", state.update(true, false, false, random));
        if (picks[0] != 1) throw new AssertionError("Overrides must retain encounter selection");
        expect(null, state.update(false, false, false, random));
        for (String expected : new String[]{"taste_the_blood", "subhuman", "crimson_cloud"}) {
            expect(expected, state.update(true, false, false, random));
            expect(null, state.update(false, false, false, random));
        }
        expect("bury_the_light", state.update(true, true, false, random));
        expect("devil_trigger", state.update(false, false, true, random));
        expect(null, state.update(false, false, false, random));
        state.update(true, false, false, random); state.reset();
        int before=picks[0]; state.update(true, false, false, random);
        if (picks[0] != before+1) throw new AssertionError("World/disconnect reset must clear encounter");
        expect(null, state.update(false, true, false, random));
        var danteState = new CombatMusicState();
        expect("subhuman", danteState.update(true, false, true, false, random));
        for (int phase=1;phase<=2;phase++) expect("subhuman", danteState.update(true, false, true, false, random));
        expect("devil_trigger", danteState.update(true, false, true, true, random));
        expect("subhuman", danteState.update(true, false, true, false, random));
        expect("bury_the_light", danteState.update(true, true, true, false, random));
        expect(null, danteState.update(false, false, true, false, random));
        // All combinations: DT overrides every boss; old Vergil/Dante precedence
        // remains deterministic when several bosses share an encounter.
        for (int flags = 0; flags < 128; flags++) {
            boolean combat = (flags & 1) != 0, vergil = (flags & 2) != 0,
                dante = (flags & 4) != 0, trish = (flags & 8) != 0,
                lady = (flags & 16) != 0, nero = (flags & 32) != 0,
                dt = (flags & 64) != 0;
            String wanted = dt ? "devil_trigger" : !combat ? null
                : vergil ? "bury_the_light" : dante ? "subhuman"
                : trish ? "crimson_cloud" : lady ? "taste_the_blood"
                : nero ? "devil_trigger" : "taste_the_blood_evolved";
            expect(wanted, new CombatMusicState().update(combat, vergil, dante,
                trish, lady, nero, dt, bound -> 0));
        }
        for (int boss = 0; boss < 5; boss++) {
            var encounter = new CombatMusicState();
            int[] draws = {0};
            java.util.function.IntUnaryOperator pick = bound -> { draws[0]++; return 0; };
            String theme = new String[]{"bury_the_light", "subhuman", "crimson_cloud",
                "taste_the_blood", "devil_trigger"}[boss];
            for (int tick = 0; tick < 500; tick++) {
                boolean dt = tick >= 100 && tick < 300;
                String actual = encounter.update(true, boss == 0, boss == 1,
                    boss == 2, boss == 3, boss == 4, dt, pick);
                expect(dt ? "devil_trigger" : theme, actual);
                // Client compares track names before stopping/replacing the sound.
                if (boss == 4 && !java.util.Objects.equals(theme, actual))
                    throw new AssertionError("Nero DT toggle must keep the same playing track");
            }
            if (draws[0] != 1) throw new AssertionError("Boss/DT transitions must retain random selection");
            expect("taste_the_blood_evolved", encounter.update(true, false, false,
                false, false, false, false, pick));
            expect(null, encounter.update(false, false, false, false, false, false, false, pick));
            expect("devil_trigger", encounter.update(false, false, false,
                false, false, false, true, pick));
        }
        System.out.println("PASS: all five boss themes, 128 priority combinations, Nero DT continuity, encounter retention, resumption, combat end and reset.");
    }
}
