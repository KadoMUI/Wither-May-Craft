package com.voidjam.wmc.port.nero;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.phys.Vec3;
/** Resolve each short pull step against collisions before synchronizing its actual result. */
public final class DevilBringerPull {
 public static void apply(LivingEntity victim,Vec3 motion){
  if(victim instanceof ServerPlayer player){
   // Player travel runs on the client: velocity alone can be replaced by input
   // or Epic Fight root motion. Move on the server, then acknowledge that position.
   player.move(MoverType.SELF,motion);
   player.setDeltaMovement(Vec3.ZERO);
   player.fallDistance=0;
   player.connection.teleport(player.getX(),player.getY(),player.getZ(),player.getYRot(),player.getXRot());
   player.connection.send(new ClientboundSetEntityMotionPacket(player));
  }else victim.setDeltaMovement(motion);
  victim.hasImpulse=true;victim.hurtMarked=true;
 }
 private DevilBringerPull(){}
}
