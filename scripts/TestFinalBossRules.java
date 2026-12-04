import com.voidjam.wmc.port.finalboss.FinalBossRules;

public class TestFinalBossRules {
    public static void main(String[] args) {
        if (FinalBossRules.ariusHealth(1)!=250 || FinalBossRules.ariusHealth(2)!=350) throw new AssertionError("Arius health");
        if (FinalBossRules.mundusHealth(1)!=650 || FinalBossRules.mundusHealth(2)!=400 || FinalBossRules.mundusHealth(3)!=650) throw new AssertionError("Mundus health");
        if (FinalBossRules.gunStunTicks(1)!=60 || FinalBossRules.gunStunTicks(2)!=120 || FinalBossRules.gunStunTicks(3)!=0) throw new AssertionError("Stun duration");
        for (int phase=1;phase<=3;phase++) for (int mask=0;mask<16;mask++) {
            boolean stunned=(mask&1)!=0, gun=(mask&2)!=0, dt=(mask&4)!=0, sword=(mask&8)!=0;
            boolean expected=phase==3?(dt||sword):(stunned||gun);
            if (FinalBossRules.allowsMundusDamage(phase,stunned,gun,dt,sword)!=expected) throw new AssertionError("Damage gate");
        }
        if (Math.abs(FinalBossRules.ARGOSAX_SCALE * 3.5071899F - 4.5F)>1e-5
            || Math.abs(FinalBossRules.MUNDUS_SCALE * 3.799771F - 9F)>1e-5
            || FinalBossRules.ARGOSAX_WIDTH < 2*1.9482801462170114*FinalBossRules.ARGOSAX_SCALE
            || FinalBossRules.MUNDUS_WIDTH < 2*1.6661513765418006*FinalBossRules.MUNDUS_SCALE)
            throw new AssertionError("Scaled boss dimensions");
        if (FinalBossRules.PHASE_TRANSITION_TICKS != 30 || FinalBossRules.ARIUS_SWORD_SWAP_TICKS != 15
            || FinalBossRules.ARIUS_DEATH_TICKS != 30 || FinalBossRules.ARGOSAX_EMERGENCE_TICKS != 20
            || FinalBossRules.ARGOSAX_EMERGENCE_POWER != 4F) throw new AssertionError("Arius transition timing and explosion");
        if (FinalBossRules.ARGOSAX_STRIKES != 10 || FinalBossRules.ARGOSAX_COMBO_TICKS != 60) throw new AssertionError("Argosax timing");
        for (int strike=0;strike<10;strike++) {
            if (Math.abs(FinalBossRules.argosaxPhaseStart(strike)-strike*.3F)>1e-5) throw new AssertionError("Strike timing");
        }
        System.out.println("PASS: scaled boss dimensions; Arius and Mundus phase HP, 60/120 tick stun windows and all 48 damage gate combinations; 10 strikes at six-tick intervals over 60 ticks.");
    }
}
