import com.voidjam.wmc.port.vergil.VergilAbilityState;
import com.voidjam.wmc.port.vergil.VergilAbilityState.Step;

public class TestVergilAbilityState {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        var state = new VergilAbilityState();
        check(VergilAbilityState.canStep(true, false, false), "Ordinary skill window allows Step");
        check(VergilAbilityState.canStep(false, true, false), "Yamato passive allows locked Action cancellation");
        check(!VergilAbilityState.canStep(false, true, true), "Yamato passive cannot cancel a locked dodge");
        check(!VergilAbilityState.canStep(false, false, false), "No Action override outside its window");
        check(!state.phantomAscent(true, false, true), "No grounded extra jump");
        check(!state.phantomAscent(false, false, true), "No ascent without first jump or falling");
        state.groundJump();
        check(!state.phantomAscent(false, false, false), "Skill lock prevents jump");
        check(state.phantomAscent(false, false, true), "One extra jump after ordinary jump");
        for (int i = 0; i < 100; i++) {
            state.tick(false);
            check(!state.phantomAscent(false, true, true), "Airborne time does not replenish jumps");
        }
        check(state.step(Step.U, false) == Step.U, "Ordinary jump grants one upward Step");
        check(state.step(Step.U, false) == Step.F, "Spent upward Step falls back forward");
        check(!state.phantomAscent(false, true, true), "Step cannot replenish Phantom Ascent");
        check(state.step(Step.B, false) == Step.D, "Airborne backward input selects down");
        check(state.step(Step.B, true) == Step.B, "Grounded backward stays backward");
        check(state.protectFall(2.49F), "Small first fall protected");
        check(!state.protectFall(1), "Fall protection is single use");
        state.tick(true);
        check(state.phantomAscent(false, true, true), "Walking off a ledge allows one extra jump");
        check(state.jumpCount() == 2 && state.stepJumpCount() == 0, "Ledge jump consumes full jump allowance without granting Step");
        check(!state.protectFall(2.5F) && !state.protectFall(1), "Large fall consumes protection without cancelling damage");
        state.tick(true); state.groundJump();
        check(state.phantomAscent(false, false, true), "Landing replenishes extra jump");
        var restored = new VergilAbilityState();
        restored.restore(state.jumpCount(), state.stepJumpCount(), state.parryCooldown(), state.protectsNextFall());
        check(!restored.phantomAscent(false, true, true), "Reload cannot replenish airborne jump");
        check(restored.protectFall(1), "Reload retains fall protection");
        var parry = new VergilAbilityState();
        for (int level : new int[] {0, 3, 4}) check(!parry.parry(4, level, false, true, 1, true), "Outside startup cannot parry");
        check(!parry.parry(0, 1, false, true, 1, true), "Zero damage cannot parry");
        check(!parry.parry(4, 1, false, true, 0, true), "Side boundary cannot parry");
        check(!parry.parry(4, 1, false, true, -1, true), "Behind cannot parry");
        check(!parry.parry(4, 1, false, false, 1, true), "Unblockable damage cannot parry");
        check(!parry.parry(4, 1, true, true, 1, true), "Judgement Cut End cannot parry");
        check(!parry.parry(4, 1, false, true, 1, false), "Transition/echo lock prevents parry");
        check(parry.parry(4, 1, false, true, 1, true), "Frontal startup parry");
        for (int i = 0; i < 19; i++) {
            parry.tick(false);
            check(!parry.parry(4, 2, false, true, 1, true), "Cooldown prevents repeated parries");
        }
        var savedCooldown = new VergilAbilityState();
        savedCooldown.restore(2, 0, parry.parryCooldown(), false);
        check(!savedCooldown.parry(4, 2, false, true, 1, true), "Cooldown survives reload");
        parry.tick(false);
        check(parry.parry(4, 2, false, true, 1, true), "Cooldown expires at 20 ticks");
        System.out.println("PASS: bounded independent jumps/Steps, ledge handling, landing/reload, single-use fall protection, frontal startup parry and exact cooldown boundary.");
    }
}
