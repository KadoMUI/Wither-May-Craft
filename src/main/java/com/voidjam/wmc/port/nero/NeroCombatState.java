package com.voidjam.wmc.port.nero;
/** NPC cooldowns and defensive resource; no player-only skill containers. */
public final class NeroCombatState {
 public enum Weapon { RED_QUEEN, BLUE_ROSE }
 public enum Defense { NONE, GUARD, PARRY, BREAK }
 private int swaps,steps,parries,bringer,solar,jumps,guardUntil,guardStarted;
 private float stamina=100;
 private boolean protectFall;
 public void tick(int tick,boolean landed){if(landed)jumps=0;if(swaps>0)--swaps;if(steps>0)--steps;if(parries>0)--parries;if(bringer>0)--bringer;if(solar>0)--solar;if(!guarding(tick))stamina=Math.min(100,stamina+.5F);}
 public Weapon select(Weapon held,double squared,boolean busy){if(busy||swaps>0)return held;Weapon next=squared>36?Weapon.BLUE_ROSE:squared<16?Weapon.RED_QUEEN:held;if(next!=held)swaps=30;return next;}
 public boolean step(boolean allowed){if(!allowed||steps>0)return false;steps=35;return true;}
 public boolean startGuard(int tick,boolean allowed){if(!allowed||guarding(tick)||stamina<10)return false;guardStarted=tick;guardUntil=tick+24;return true;}
 public boolean guarding(int tick){return guardUntil>tick;}
 public void clearGuard(){guardUntil=0;}
 public Defense defend(int tick,float damage,boolean blockable,double facing,boolean allowed){
  if(!allowed||!blockable||!(damage>0)||!(facing>0)||!guarding(tick))return Defense.NONE;
  if(tick-guardStarted<8&&parries==0){parries=20;stamina=Math.min(100,stamina+10);return Defense.PARRY;}
  float cost=Math.max(5,damage*1.5F);if(cost>stamina){stamina=0;clearGuard();return Defense.BREAK;}
  stamina-=cost;return Defense.GUARD;
 }
 public boolean beginBringer(boolean allowed){if(!allowed||bringer>0)return false;bringer=120;clearGuard();return true;}
 public boolean solar(boolean allowed){if(!allowed||solar>0)return false;solar=160;return true;}
 public void groundJump(){jumps=1;}
 public boolean ascent(boolean ground,boolean falling,boolean allowed){if(!allowed||ground||jumps>=2||(jumps==0&&!falling))return false;jumps=2;protectFall=true;return true;}
 public boolean protectFall(float damage){if(!protectFall)return false;protectFall=false;return damage<2.5F;}
 public record Saved(int swaps,int steps,int parries,int bringer,int solar,int jumps,float stamina,boolean protect){}
 public Saved save(){return new Saved(swaps,steps,parries,bringer,solar,jumps,stamina,protectFall);}
 public void restore(Saved s){swaps=clamp(s.swaps(),30);steps=clamp(s.steps(),35);parries=clamp(s.parries(),20);bringer=clamp(s.bringer(),120);solar=clamp(s.solar(),160);jumps=clamp(s.jumps(),2);stamina=Float.isFinite(s.stamina())?Math.max(0,Math.min(100,s.stamina())):100;protectFall=s.protect();clearGuard();}
 private static int clamp(int v,int max){return Math.max(0,Math.min(max,v));}
}
