import com.voidjam.wmc.port.vergil.*;
public class TestForceEdgeAngelRules {
 static void eq(Object actual,Object expected){if(!java.util.Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected);}
 static String pick(String prev,int input,boolean ground,boolean strict,boolean relaxed,float stamina){var m=ForceEdgeAngelRules.choose(prev,input,ground,strict,relaxed,stamina);return m==null?null:m.id();}
 static String follow(String move,float time,boolean held,boolean primary,int pt,boolean special,int st,boolean forward,boolean jump,boolean ground,float stamina){return ForceEdgeAngelRules.follow(move,time,held,primary,pt,special,st,forward,jump,ground,stamina);}
 public static void main(String[] args){
  eq(pick("Yamato_root",1,true,false,false,10),"v29");
  eq(pick("v29",1,true,false,false,2),"v30");
  eq(pick("v29",13,true,false,false,2),"v30");
  eq(pick("v29",1,true,false,false,1.99F),null);
  eq(pick("Yamato_root",1,false,true,true,2),"v17");
  eq(pick("Yamato_root",1,false,true,true,1.99F),"v29");
  eq(pick("Yamato_root",1,false,false,true,10),"v29");
  eq(pick("Yamato_root",3,false,false,true,10),"v20");
  eq(pick("Yamato_root",3,false,false,false,10),null);
  eq(pick("Yamato_root",3,true,false,false,10),"v21");
  eq(pick("Yamato_root",13,true,false,false,10),"v21");
  eq(pick("Orbit_Ex",1,false,true,true,10),"v17");
  eq(follow("v17",.54F,true,true,4,false,0,false,false,false,10),null);
  eq(follow("v17",.55F,true,true,4,false,0,false,false,false,10),"Orbit_Ex");
  eq(follow("v17",.55F,true,true,3,false,0,false,false,false,10),null);
  eq(follow("v17",.55F,false,true,4,false,0,false,false,false,10),null);
  eq(follow("v21",.23F,true,false,0,true,4,false,false,true,10),"Flare_Rise");
  eq(follow("v21",.22F,true,false,0,true,4,false,false,true,10),null);
  eq(follow("v23",.28F,true,false,0,true,4,false,false,true,10),null);
  eq(follow("v23",.29F,true,false,0,true,4,false,false,true,10),"Flare_Rise");
  eq(follow("v29",.2F,true,false,0,false,0,true,true,true,2),"Flare_Rise_Rapid");
  eq(follow("v29",.2F,true,false,0,false,0,true,true,true,1.99F),"v22");
  eq(follow("v30",.6F,true,false,0,false,0,true,false,true,10),"v23");
  eq(follow("v30",.61F,true,false,0,false,0,true,false,true,10),null);
  eq(follow("v29",.3F,true,false,0,false,0,true,true,false,10),null);
  eq(ForceEdgeAngelRules.fresh(20,0),true);eq(ForceEdgeAngelRules.fresh(21,0),false);
  eq(YamatoRepertoire.get("v20").damage(),.3F);eq(YamatoRepertoire.get("v30").convert(),-.15F);
  System.out.println("PASS: Angel graph, distinct air predicates, priorities/stamina, native hold thresholds, rapid cancel timing/forward/jump/reverse branches, damage/conversion and heartbeat.");
 }
}
