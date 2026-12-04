package com.voidjam.wmc.port.epicfight;
/** The original two ground slots followed by sprint and air slots, in EF order. */
public final class EbonyIvoryCombo {
 private int ground;
 public int next(boolean air,boolean sprint,int idleTicks) {
  if(idleTicks>16)ground=0;
  if(air)return 3;
  if(sprint){ground=0;return 2;}
  int slot=ground;ground=(ground+1)%2;return slot;
 }
}
