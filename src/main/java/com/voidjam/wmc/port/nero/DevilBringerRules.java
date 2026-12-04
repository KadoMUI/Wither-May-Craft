package com.voidjam.wmc.port.nero;
/** Range, telegraph, contact and bounded pull for the new NPC ability. */
public final class DevilBringerRules {
 public static final int REACH_TICKS=12,PULL_TICKS=24;
 public static boolean canStart(double squared,boolean lineOfSight,boolean valid){return valid&&lineOfSight&&squared>=16&&squared<=144;}
 public static boolean hit(double missSquared,boolean visible,boolean valid){return valid&&visible&&missSquared<=2.25;}
 public static boolean keepPulling(double squared,int ticks,boolean visible,boolean valid){return valid&&visible&&squared>4&&squared<=256&&ticks<PULL_TICKS;}
 public static double speed(double distance){return Math.min(.85,Math.max(0,distance-2)*.22);}
 public static double progress(int age){return Math.max(0,Math.min(1,age/(double)REACH_TICKS));}
 private DevilBringerRules(){}
}
