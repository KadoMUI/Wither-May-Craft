package com.voidjam.wmc.port.dante;
/** Shared model/physical-size phase selection; no client classes on the server. */
public final class DanteModelRules {
 public static final float HUMAN_WIDTH=.95F;
 public static final float HUMAN_HEIGHT=2.04F;
 public static boolean human(int phase){return phase==1||phase==3;}
 public static float width(int phase){return switch(phase){case 2 -> .96F;case 4 -> 1.87F;default -> HUMAN_WIDTH;};}
 public static float height(int phase){return switch(phase){case 2 -> 2.08F;case 4 -> 2.76F;default -> HUMAN_HEIGHT;};}
 private DanteModelRules(){}
}
