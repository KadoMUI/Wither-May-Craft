package com.voidjam.wmc.port.vergil;

import java.util.EnumSet;
import net.minecraft.world.entity.ai.goal.Goal;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

public final class VergilCombatGoal extends Goal {
    private final VergilEntity mob;
    public VergilCombatGoal(VergilEntity mob) { this.mob = mob; setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }
    @Override public boolean canUse() { return mob.getTarget() != null && mob.getTarget().isAlive(); }
    @Override public boolean requiresUpdateEveryTick() { return true; }
    @Override public void tick() {
        var target = mob.getTarget();
        var patch = EpicFightCapabilities.getEntityPatch(mob, VergilPatch.class);
        if (target == null || patch == null || mob.isTransitioning()) { mob.getNavigation().stop(); return; }
        if (patch.getEntityState().inaction()) { mob.getNavigation().stop(); return; }
        mob.getLookControl().setLookAt(target, 30, 30);
        if (mob.distanceToSqr(target) > 9) mob.getNavigation().moveTo(target, 1.2);
        else mob.getNavigation().stop();
        patch.chooseAttack(target);
    }
    @Override public void stop() {
        mob.getNavigation().stop();
        var patch = EpicFightCapabilities.getEntityPatch(mob, VergilPatch.class);
        if (patch != null) patch.clearSequence();
    }
}
