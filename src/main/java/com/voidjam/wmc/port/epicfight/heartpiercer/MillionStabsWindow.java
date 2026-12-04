package com.voidjam.wmc.port.epicfight.heartpiercer;
/** Server clock, not animation speed or packet count, owns the five-second cap. */
public final class MillionStabsWindow {
 public static final int MAX_TICKS=100, MASH_GRACE=8;
 private final int started;
 private int lastClick;
 private int reachedStinger=-1,airborneTicks;
 private boolean mashed, finished, releasedStinger, releasedStabs;
 public MillionStabsWindow(int tick) { started=tick;lastClick=tick; }
 public boolean click(int tick) {
  if(finished || expired(tick) || tick<=lastClick) return false;
  lastClick=tick;mashed=true;return true;
 }
 public boolean canLoop(int tick) { return !finished && mashed && !expired(tick) && tick-lastClick<MASH_GRACE; }
 public boolean expired(int tick) { return tick-started>=MAX_TICKS; }
 public boolean hasMashed() { return mashed; }
 public boolean releaseStingerOnce() { if(releasedStinger)return false;releasedStinger=true;return true; }
 public boolean releaseStabsOnce() { if(releasedStabs)return false;releasedStabs=true;return true; }
 public void reachedStinger(int tick) { if(reachedStinger<0)reachedStinger=tick; }
 public boolean stingerWaitExpired(int tick) { return reachedStinger>=0 && tick-reachedStinger>=12; }
 public boolean groundedOrBriefAirborne(boolean grounded) {
  airborneTicks=grounded?0:airborneTicks+1;
  return airborneTicks<=5;
 }
 public static double slideDistance(float previous,float current) {
  return Math.max(0,5.0*(progress(current)-progress(previous)));
 }
 private static double progress(float time) {
  return Math.max(0,Math.min(1,(time-.10)/.24));
 }
 public int started() { return started; }
 public void release() { finished=true; }
 public void finish() { finished=true; }
}
