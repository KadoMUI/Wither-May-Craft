package com.voidjam.wmc.port.dante;
/** Boss tactics, independent of animation hitboxes and weapon damage. */
public final class DanteCombatState {
 public enum Weapon { REBELLION, DSD, CLAWS, PISTOLS }
 private int swapCooldown, stepCooldown, parryCooldown, stabsUntil=-1, stabsCooldown;
 private int meleeAttacks,pistolAttacks;
 private boolean closing;
 public void attackStarted(Weapon weapon){if(weapon==Weapon.PISTOLS)pistolAttacks=Math.min(3,pistolAttacks+1);else attackFinished(weapon);}
 public void attackFinished(Weapon weapon){if(weapon==Weapon.DSD||weapon==Weapon.CLAWS)meleeAttacks=Math.min(3,meleeAttacks+1);}
 public int meleeAttacks(){return meleeAttacks;}
 public void restoreMeleeAttacks(int count){meleeAttacks=Math.max(0,Math.min(3,count));}
 private int phase=1;
 public void phase(int value){phase=DantePhaseRules.normalize(value);swapCooldown=Math.min(swapCooldown,DantePhaseRules.swapCooldown(phase));stepCooldown=Math.min(stepCooldown,DantePhaseRules.stepCooldown(phase));stabsCooldown=Math.min(stabsCooldown,DantePhaseRules.stabsCooldown(phase));parryCooldown=Math.min(parryCooldown,DantePhaseRules.parryCooldown(phase));}
 private int jumps; private boolean protectFall;
 public void tick(boolean landed) {
  if(landed) jumps=0;
  if(swapCooldown>0)--swapCooldown; if(stepCooldown>0)--stepCooldown;
  if(parryCooldown>0)--parryCooldown; if(stabsCooldown>0)--stabsCooldown;
 }
 public Weapon select(Weapon held,double distanceSquared,boolean busy) {
  if(phase==4)return Weapon.DSD;
  if(busy || swapCooldown>0)return held;
  Weapon next=distanceSquared>36 ? Weapon.PISTOLS : distanceSquared<16 ? Weapon.REBELLION : held;
  if(phase==3){
   if(held==Weapon.REBELLION)next=Weapon.DSD;
   else if(held==Weapon.PISTOLS&&pistolAttacks>=3){next=Weapon.CLAWS;closing=true;}
   else if(closing&&distanceSquared>=16)next=held;
   else if(distanceSquared>36)next=Weapon.PISTOLS;
   else if(distanceSquared<16){
    if(held==Weapon.PISTOLS)next=Weapon.DSD;
    else if(meleeAttacks>=3)next=held==Weapon.DSD?Weapon.CLAWS:Weapon.DSD;
    else next=held;
   }else next=held;
  }
  if(distanceSquared<16)closing=false;
  if(next!=held){swapCooldown=DantePhaseRules.swapCooldown(phase);meleeAttacks=0;pistolAttacks=0;}
  return next;
 }
 public boolean step(boolean allowed){if(!allowed || stepCooldown>0)return false;stepCooldown=DantePhaseRules.stepCooldown(phase);return true;}
 public boolean parry(float damage,boolean blockable,double facing,boolean allowed){
  if(!(damage>0)||!blockable||!(facing>0)||!allowed||parryCooldown>0)return false;
  parryCooldown=DantePhaseRules.parryCooldown(phase);return true;
 }
 public void groundJump(){jumps=1;}
 public boolean ascent(boolean grounded,boolean falling,boolean allowed){
  if(!allowed||grounded||jumps>=2||(jumps==0&&!falling))return false;
  jumps=2;protectFall=true;return true;
 }
 public boolean protectFall(float damage){if(!protectFall)return false;protectFall=false;return damage<2.5F;}
 public boolean beginStabs(int tick){if(stabsCooldown>0)return false;stabsUntil=tick+100;stabsCooldown=DantePhaseRules.stabsCooldown(phase);return true;}
 public boolean loopStabs(int tick,boolean eligible){return eligible&&stabsUntil>=0&&tick<stabsUntil;}
 public void cancelStabs(){stabsUntil=-1;}
 public record Saved(int swaps,int steps,int parries,int stabs,int jumps,boolean protect){}
 public Saved save(){return new Saved(swapCooldown,stepCooldown,parryCooldown,stabsCooldown,jumps,protectFall);}
 public void restore(Saved state){swapCooldown=Math.max(0,Math.min(40,state.swaps()));stepCooldown=Math.max(0,Math.min(40,state.steps()));
  parryCooldown=Math.max(0,Math.min(20,state.parries()));stabsCooldown=Math.max(0,Math.min(200,state.stabs()));jumps=Math.max(0,Math.min(2,state.jumps()));protectFall=state.protect();cancelStabs();}
}
