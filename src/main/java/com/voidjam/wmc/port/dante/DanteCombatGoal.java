package com.voidjam.wmc.port.dante;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
public final class DanteCombatGoal extends Goal {
 private final DanteEntity mob;
 public DanteCombatGoal(DanteEntity mob){this.mob=mob;setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK));}
 @Override public boolean canUse(){return mob.getTarget()!=null&&mob.getTarget().isAlive();}
 @Override public boolean requiresUpdateEveryTick(){return true;}
 @Override public void tick(){var target=mob.getTarget();var patch=EpicFightCapabilities.getEntityPatch(mob,DantePatch.class);
  if(target==null||patch==null||mob.isTransitioning())return;
  mob.getLookControl().setLookAt(target,30,30);
  if(mob.phase()==4){patch.pursueSinDevil(target);return;}
  if(patch.getEntityState().inaction()){mob.getNavigation().stop();return;}
  double range=mob.weapon()==DanteCombatState.Weapon.PISTOLS?144:9;
  if(mob.distanceToSqr(target)>range||!mob.hasLineOfSight(target))mob.getNavigation().moveTo(target,1.2);else {
   mob.getNavigation().stop();
   if(mob.phase()>=2&&mob.weapon()==DanteCombatState.Weapon.PISTOLS&&mob.onGround())mob.getMoveControl().strafe(.25F,(mob.tickCount/40%2==0?.75F:-.75F));
  }
  patch.chooseAttack(target);
 }
 @Override public void stop(){mob.getNavigation().stop();mob.stopSdtFlight();var patch=EpicFightCapabilities.getEntityPatch(mob,DantePatch.class);if(patch!=null)patch.clearSequence();}
}
