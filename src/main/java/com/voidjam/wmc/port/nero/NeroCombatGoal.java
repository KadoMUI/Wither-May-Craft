package com.voidjam.wmc.port.nero;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
public final class NeroCombatGoal extends Goal {
 private final NeroEntity mob;
 public NeroCombatGoal(NeroEntity mob){this.mob=mob;setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK));}
 @Override public boolean canUse(){return mob.getTarget()!=null&&mob.getTarget().isAlive();}
 @Override public boolean requiresUpdateEveryTick(){return true;}
 @Override public void tick(){var target=mob.getTarget();var patch=EpicFightCapabilities.getEntityPatch(mob,NeroPatch.class);if(target==null||patch==null)return;
  mob.getLookControl().setLookAt(target,30,30);
  if(patch.busy()||patch.getEntityState().inaction()){mob.getNavigation().stop();return;}
  double range=mob.weapon()==NeroCombatState.Weapon.BLUE_ROSE?144:9;
  if(mob.distanceToSqr(target)>range||!mob.hasLineOfSight(target))mob.getNavigation().moveTo(target,1.2);else mob.getNavigation().stop();patch.chooseAttack(target);
 }
 @Override public void stop(){mob.getNavigation().stop();var patch=EpicFightCapabilities.getEntityPatch(mob,NeroPatch.class);if(patch!=null)patch.clearSequence();}
}
