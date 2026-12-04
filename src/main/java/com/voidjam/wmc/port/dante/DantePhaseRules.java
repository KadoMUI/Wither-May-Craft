package com.voidjam.wmc.port.dante;
/** Phase tuning changes decisions and gaps, never native attack clip timing. */
public final class DantePhaseRules {
 public static int normalize(int phase){return Math.max(1,Math.min(4,phase));}
 public static boolean transform(int phase,boolean forceKill){return phase>=1&&phase<4&&!forceKill;}
 public static double speedBonus(int phase){return phase==4?.20:phase>=2?.10:0;}
 public static float damageMultiplier(int phase){return phase==4?1.20F:phase>=2?1.10F:1;}
 public static int recovery(int phase){return phase==4?0:phase>=2?2:6;}
 public static int stepCooldown(int phase){return phase==4?40:phase==3?8:phase==2?16:40;}
 public static int swapCooldown(int phase){return phase>=2?20:40;}
 public static int stabsCooldown(int phase){return phase>=2?120:200;}
 public static int jumpChance(int phase){return phase==4?5:phase>=2?7:18;}
 public static int defenseDecision(int phase){return phase==4?12:phase==3?3:phase==2?6:12;}
 public static boolean sdtAirPreferred(int strikes){return Math.floorMod(strikes,4)<2;}
 public static boolean sdtClosingStep(double distanceSquared){return distanceSquared>=64&&distanceSquared<=144;}
 public static boolean sdtDefenseStep(boolean idle,boolean counterPending,boolean windup){return idle&&!counterPending&&windup;}
 public static double sdtFlightSpeed(double distance){return Math.min(.82,Math.max(0,distance*.32));}
 public static int parryCooldown(int phase){return phase==4?4:phase==3?8:20;}
 public static float roarLostHealthDamage(float maximum,float health){return Math.max(1,Math.min(30,(maximum-health)*.1F));}
 public static boolean attackEnded(boolean sameAnimation,boolean emptyAnimation,boolean ended){return emptyAnimation||(sameAnimation&&ended);}
 private DantePhaseRules(){}
}
