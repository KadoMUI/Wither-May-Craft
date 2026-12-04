package com.voidjam.wmc.port.vergil;
import java.util.Set;
/** Native graph projection for DSD's held Demon animation mode. */
public final class DsdDemonRules {
 public static final Set<String> ATTACKS=Set.of("v11","v12","v13","v14","v16","v18","v19","Volcano_hold","killerbee_hit");
 public static YamatoRepertoire.Move choose(String previous,int input,boolean grounded,float stamina){
  return choose(previous,input,grounded,!grounded,stamina);
 }
 public static YamatoRepertoire.Move choose(String previous,int input,boolean grounded,boolean airborne,float stamina){
  String key=input==13?"key1_3":input==3?"key3":"key1";
  var choices=YamatoRepertoire.choices(previous,key,4,grounded);
  if(choices.isEmpty()&&input==13)choices=YamatoRepertoire.choices(previous,"key1",4,grounded);
  if(choices.isEmpty())choices=YamatoRepertoire.choices("Yamato_root",key,4,grounded);
  return choices.stream().filter(m->ATTACKS.contains(m.id())).filter(m->m.ground()!=-1||airborne).filter(m->!m.id().equals("v14")||stamina>=3)
   .max(java.util.Comparator.comparingInt(m->priority(m.id()))).orElse(null);
 }
 private static int priority(String id){return switch(id){case "v19"->50;case "v18"->21;case "v14"->20;case "v11","v12","v13"->9;default->0;};}
 public static boolean charge(String move,float elapsed,boolean held,boolean special,int specialTicks){return "v14".equals(move)&&elapsed>=.7F&&held&&special&&specialTicks>=4;}
 public static boolean bounce(String move,boolean dealt,boolean held){return "v16".equals(move)&&dealt&&!held;}
 public static boolean fresh(int now,int received){return now-received<=20;}
 private DsdDemonRules(){}
}
