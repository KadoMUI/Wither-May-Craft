package com.voidjam.wmc.port.vergil;

/** Server-owned equivalents of the player-only movement and parry skill data.
 * Landing, not a new animation or phase, replenishes airborne allowances.
 */
public final class VergilAbilityState {
    public enum Step { F, B, L, R, U, D }
    private int jumpCount, stepJumpCount, parryCooldown;
    private boolean protectNextFall;

    public void tick(boolean groundedAndNotRising) {
        if (groundedAndNotRising) { jumpCount = 0; stepJumpCount = 0; }
        if (parryCooldown > 0) --parryCooldown;
    }
    public void groundJump() { jumpCount = 1; stepJumpCount = 1; }
    public boolean phantomAscent(boolean onGround, boolean falling, boolean permitted) {
        if (!permitted || onGround || jumpCount >= 2 || (jumpCount == 0 && !falling)) return false;
        jumpCount = 2; protectNextFall = true; return true;
    }
    public Step step(Step requested, boolean onGround) {
        if (!onGround && requested == Step.B) return Step.D;
        if (!onGround && requested == Step.U) {
            if (stepJumpCount <= 0) return Step.F;
            stepJumpCount = 0;
        }
        return requested;
    }
    public static boolean canStep(boolean ordinaryWindow, boolean actionAnimation, boolean dodgeAnimation) {
        return ordinaryWindow || (actionAnimation && !dodgeAnimation);
    }
    public boolean protectFall(float damage) {
        if (!protectNextFall) return false;
        protectNextFall = false;
        return damage < 2.5F;
    }
    public boolean parry(float damage, int animationLevel, boolean ultimate,
                         boolean blockable, double facingDot, boolean permitted) {
        if (!permitted || !(damage > 0) || animationLevel <= 0 || animationLevel >= 3
                || ultimate || !blockable || !(facingDot > 0) || parryCooldown > 0) return false;
        parryCooldown = 20; return true;
    }
    public int jumpCount() { return jumpCount; }
    public int stepJumpCount() { return stepJumpCount; }
    public int parryCooldown() { return parryCooldown; }
    public boolean protectsNextFall() { return protectNextFall; }
    public void restore(int jumps, int stepJumps, int cooldown, boolean protect) {
        jumpCount = Math.max(0, Math.min(2, jumps));
        stepJumpCount = Math.max(0, Math.min(1, stepJumps));
        parryCooldown = Math.max(0, Math.min(20, cooldown)); protectNextFall = protect;
    }
}
