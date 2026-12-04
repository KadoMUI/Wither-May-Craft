package com.voidjam.wmc.port.vergil;

/** Nightfall 3.4.2 YamatoInnate releaseAttack/validateServerState timing. */
public final class DsdJudgementCutRules {
 public static final int MAX_CHARGE_TICKS=210;
 public static int duration(int now,int started){return Math.max(0,Math.min(MAX_CHARGE_TICKS,now-started));}
 public static boolean fresh(int now,int received){return now-received<=20;}
 public static String release(int ticks){return YamatoRepertoire.cutRelease(ticks);}
 public static float stamina(int ticks,float current,float maximum){
  float delta=ticks<=7?-.1F:ticks<=13?.5F:.3F;
  return Math.max(0,Math.min(maximum,current+delta*maximum));
 }
 private DsdJudgementCutRules(){}
}
