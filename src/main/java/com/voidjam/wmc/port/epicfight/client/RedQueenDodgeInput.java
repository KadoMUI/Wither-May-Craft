package com.voidjam.wmc.port.epicfight.client;
import io.netty.buffer.Unpooled;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import yesman.epicfight.network.client.CPSkillRequest;
import yesman.epicfight.skill.*;
import com.voidjam.wmc.port.epicfight.redqueen.DodgeMasterWindow;
/** Original movement arguments and execution packet for Red Queen Dodgemaster. */
public final class RedQueenDodgeInput {
 public static FriendlyByteBuf arguments() {
  var options=Minecraft.getInstance().options;
  var args = new FriendlyByteBuf(Unpooled.buffer());
  args.writeInt(options.keyUp.isDown()?1:0)
   .writeInt(options.keyDown.isDown()?-1:0).writeInt(options.keyLeft.isDown()?1:0).writeInt(options.keyRight.isDown()?-1:0);
  return args;
 }
 public static Object packet(SkillContainer container,FriendlyByteBuf args) {
  int vertical=args.readInt()+args.readInt(),horizontal=args.readInt()+args.readInt();
  var packet=new CPSkillRequest(container.getSlot());
  packet.getBuffer().writeInt(DodgeMasterWindow.animation(vertical,horizontal));
  packet.getBuffer().writeFloat(DodgeMasterWindow.yaw(vertical,horizontal));
  return packet;
 }
 private RedQueenDodgeInput() {}
}
