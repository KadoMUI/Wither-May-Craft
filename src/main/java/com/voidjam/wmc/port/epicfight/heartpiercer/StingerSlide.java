package com.voidjam.wmc.port.epicfight.heartpiercer;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;

/** Stinger's movement is supplied to Epic Fight's normal collision-resolved player action motion. */
final class StingerSlide {
    private final Vec3 direction;
    private Vec3 previousPosition;
    private double previousRequested;
    private float elapsed;
    private boolean stopped;

    StingerSlide(Player player) {
        double yaw=Math.toRadians(player.getYRot());
        direction=new Vec3(-Math.sin(yaw),0,Math.cos(yaw));
        previousPosition=player.position();
    }

    Vec3 motion(Player player,float time) {
        if(stopped || time<=elapsed) return Vec3.ZERO;
        // Action motion is applied after this method returns. Check the actual
        // movement next frame so a wall stops subsequent forward movement.
        if(previousRequested>0 && player.position().subtract(previousPosition).dot(direction)+.05<previousRequested) {
            stopped=true;
            return Vec3.ZERO;
        }
        double distance=MillionStabsWindow.slideDistance(elapsed,time);
        elapsed=time;
        if(distance<=0) return Vec3.ZERO;
        Vec3 start=player.getBoundingBox().getCenter();
        Vec3 end=start.add(direction.scale(distance));
        AABB swept=player.getBoundingBox().expandTowards(direction.scale(distance)).inflate(.05);
        for(LivingEntity target:player.level().getEntitiesOfClass(LivingEntity.class,swept,
            e->e!=player && e.isAlive() && !player.isAlliedTo(e) && !e.isSpectator()
                && !(e instanceof Player p && (p.isCreative() || !player.canHarmPlayer(p))))) {
            AABB box=target.getBoundingBox().inflate(player.getBbWidth()/2,player.getBbHeight()/2,player.getBbWidth()/2);
            var hit=box.contains(start)?java.util.Optional.of(start):box.clip(start,end);
            if(hit.isPresent()) {
                distance=Math.min(distance,Math.max(0,start.distanceTo(hit.get())-.05));
                stopped=true;
            }
        }
        previousPosition=player.position();
        previousRequested=distance;
        return direction.scale(distance);
    }
}
