import com.voidjam.wmc.port.vergil.VergilEncounterState;
public class TestVergilEncounterState {
    static void check(boolean value) { if (!value) throw new AssertionError(); }
    public static void main(String[] args) {
        var state = new VergilEncounterState();
        check(state.phase()==1 && !state.demonUnlocked() && !state.angelUnlocked());
        check(state.advance() && state.phase()==2 && state.demonUnlocked() && !state.angelUnlocked());
        check(state.advance() && state.phase()==3 && state.demonUnlocked() && state.angelUnlocked() && !state.doppelgangerUnlocked());
        check(state.advance() && state.phase()==4 && state.doppelgangerUnlocked());
        check(!state.advance() && !state.advance() && state.phase()==4);
        state.restore(-50);check(state.phase()==1);state.restore(500);check(state.phase()==4);
        state.restore(3);check(state.phase()==3 && !state.doppelgangerUnlocked());
        check(!VergilEncounterState.useSummonedSwords(99.999));
        check(!VergilEncounterState.useSummonedSwords(100));
        check(VergilEncounterState.useSummonedSwords(100.000001));
        check(!VergilEncounterState.useSummonedSwords(Double.NaN));
        System.out.println("PASS: actual phase class; cumulative unlocks, four-bar terminal boundary, restore/clamping, strict greater-than-ten-block rule.");
    }
}
