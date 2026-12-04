package com.voidjam.wmc.port.boss;
import java.util.EnumSet;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
/** Never acquires an unprovoked player or an environmental/NPC attacker. */
public final class ProvokedPlayerGoal extends Goal {
 private final Mob mob;
 public ProvokedPlayerGoal(Mob mob){this.mob=mob;setFlags(EnumSet.of(Flag.TARGET));}
 @Override public boolean canUse(){return true;}
 @Override public boolean requiresUpdateEveryTick(){return true;}
 @Override public void tick(){BossProvocation.refresh(mob);}
}
