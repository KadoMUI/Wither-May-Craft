package com.voidjam.wmc.port.lady;
/** Server-owned Guard/Parry resource and alternating native dodge selection. */
public final class LadyCombatState {
 public enum Defense { NONE, GUARD, PARRY, BREAK }
 public enum Dodge { NONE, STEP, ROLL }
 private int dodges,parries,guardUntil,guardStarted;
 private float stamina=100;
 private boolean nextRoll;
 public void tick(int tick){if(dodges>0)--dodges;if(parries>0)--parries;if(!guarding(tick))stamina=Math.min(100,stamina+.5F);}
 public Dodge dodge(boolean allowed){if(!allowed||dodges>0)return Dodge.NONE;dodges=35;Dodge result=nextRoll?Dodge.ROLL:Dodge.STEP;nextRoll=!nextRoll;return result;}
 public boolean startGuard(int tick,boolean allowed){if(!allowed||guarding(tick)||stamina<10)return false;guardStarted=tick;guardUntil=tick+24;return true;}
 public boolean guarding(int tick){return guardUntil>tick;}
 public void clearGuard(){guardUntil=0;}
 public Defense defend(int tick,float damage,boolean blockable,double facing,boolean allowed){
  if(!allowed||!blockable||!(damage>0)||!(facing>0)||!guarding(tick))return Defense.NONE;
  if(tick-guardStarted<8&&parries==0){parries=20;stamina=Math.min(100,stamina+10);return Defense.PARRY;}
  float cost=Math.max(5,damage*1.5F);if(cost>stamina){stamina=0;clearGuard();return Defense.BREAK;}
  stamina-=cost;return Defense.GUARD;
 }
 public record Saved(int dodges,int parries,float stamina,boolean nextRoll){}
 public Saved save(){return new Saved(dodges,parries,stamina,nextRoll);}
 public void restore(Saved s){dodges=Math.max(0,Math.min(35,s.dodges()));parries=Math.max(0,Math.min(20,s.parries()));stamina=Float.isFinite(s.stamina())?Math.max(0,Math.min(100,s.stamina())):100;nextRoll=s.nextRoll();clearGuard();}
}
