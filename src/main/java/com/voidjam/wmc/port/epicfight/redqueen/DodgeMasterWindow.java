package com.voidjam.wmc.port.epicfight.redqueen;
/** Original Dodgemaster decisions, independent of networking and Minecraft. */
public final class DodgeMasterWindow {
 private DodgeMasterWindow() {}
 public static final int WINDOW = 14;
 public static boolean misses(int timer) { return timer > 4; }
 public static boolean manualDodge(int timer, boolean dodged) { return timer > 0 && !dodged; }
 public static int animation(int vertical, int horizontal) {
  return vertical == 0 ? (horizontal == 0 ? 1 : (horizontal >= 0 ? 2 : 3)) : (vertical >= 0 ? 0 : 1);
 }
 public static float yaw(int vertical, int horizontal) {
  return vertical == 0 ? 0 : -(90 * horizontal * (1 - Math.abs(vertical)) + 45 * vertical * horizontal);
 }
 public static boolean automaticDodge(int timerAfterDecrement, boolean dodged, float stamina) {
  return stamina > 0 && timerAfterDecrement < WINDOW && dodged;
 }
 public static boolean clearSuccess(int timer, boolean dodged, float stamina) {
  return stamina > 0 && timer > 5 && dodged;
 }
}
