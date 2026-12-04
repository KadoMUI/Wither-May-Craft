package com.voidjam.wmc.port.vergil;
import java.util.Set;
/** Angel-only projection of the pinned Nightfall input graph, not a clip cycle. */
public final class ForceEdgeAngelRules {
 public static final Set<String> ATTACKS=Set.of("v17","Orbit_Ex","v20","v21","v22","v23","Flare_Rise","Flare_Rise_Rapid","v29","v30");
 public static YamatoRepertoire.Move choose(String previous,int input,boolean ground,boolean orbitAir,boolean flushAir,float stamina){
  String key=input==13?"key1_3":input==3?"key3":"key1";
  var choices=YamatoRepertoire.choices(previous,key,4,ground);
  if(choices.isEmpty()&&input==13)choices=YamatoRepertoire.choices(previous,"key1",4,ground);
  if(choices.isEmpty())choices=YamatoRepertoire.choices("Yamato_root",key,4,ground);
  return choices.stream().filter(m->Set.of("v17","v20","v21","v29","v30").contains(m.id()))
   .filter(m->!m.id().equals("v17")||(orbitAir&&stamina>=2))
   .filter(m->!m.id().equals("v20")||flushAir)
   .filter(m->!m.id().equals("v30")||stamina>=2)
   .max(java.util.Comparator.comparingInt(m->switch(m.id()){case "v17"->21;case "v20","v21","v30"->20;default->11;})).orElse(null);
 }
 public static String follow(String move,float time,boolean held,boolean primary,int primaryTicks,boolean special,int specialTicks,boolean forward,boolean jump,boolean ground,float stamina){
  if(!held)return null;
  if(move.equals("v17")&&time>=.55F&&primary&&primaryTicks>=4)return "Orbit_Ex";
  if((move.equals("v21")&&time>=.23F||Set.of("v22","v23").contains(move)&&time>=.29F)&&special&&specialTicks>=4)return "Flare_Rise";
  if(Set.of("v29","v30").contains(move)&&time>=.2F&&time<=.6F&&ground){
   if(jump&&stamina>=2)return "Flare_Rise_Rapid";
   if(forward)return move.equals("v30")?"v23":"v22";
  }
  return null;
 }
 public static boolean fresh(int now,int received){return now-received<=20;}
 private ForceEdgeAngelRules(){}
}
