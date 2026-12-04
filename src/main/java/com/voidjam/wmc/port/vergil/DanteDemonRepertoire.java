package com.voidjam.wmc.port.vergil;
/** NPC choices and native hold/contact transitions for the Demon attack repertoire. */
public final class DanteDemonRepertoire {
 public static String ground(int index){return new String[]{"v11","v12","v13","v14","volcano_full","v19"}[Math.floorMod(index,6)];}
 public static String air(int index){return new String[]{"v16","v18","mob_drive","v19","v14"}[Math.floorMod(index,5)];}
 public static String continuation(String id,float elapsed,boolean charge){return "v14".equals(id)&&elapsed>=.7F&&charge?"Volcano_hold":null;}
 public static String hitFollowUp(String id,boolean dealtDamage){return "v16".equals(id)&&dealtDamage?"killerbee_hit":null;}
 private DanteDemonRepertoire(){}
}
