package com.voidjam.wmc.port.epicfight;

import java.util.Map;
import java.util.WeakHashMap;
import com.voidjam.wmc.port.FirearmItem;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.ModList;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

/** Native EF execution owns the gun combo, collision, damage, events and sync. */
public final class EnderblasterFireInput {
 private static final Map<ServerPlayer,Integer> ATTEMPTED=new WeakHashMap<>();
 public static boolean handles(Player player,ItemStack stack) {
  if(!ModList.get().isLoaded("epicfight") || !(stack.getItem() instanceof FirearmItem)
    || player.getMainHandItem()!=stack) return false;
  var patch=EpicFightCapabilities.getEntityPatch(player,PlayerPatch.class);
  return patch!=null && patch.isEpicFightMode();
 }
 /** True means native input consumed, including an attack blocked by EF state. */
 public static boolean fire(Player player,ItemStack stack) {
  if(!handles(player,stack)) return false;
  if(!(player instanceof ServerPlayer server) || !player.isAlive() || player.isSpectator()
    || player.isUsingItem()) return true;
  if(ATTEMPTED.getOrDefault(server,Integer.MIN_VALUE)==server.tickCount) return true;
  ATTEMPTED.put(server,server.tickCount);
  var patch=EpicFightCapabilities.getEntityPatch(server,ServerPlayerPatch.class);
  if(patch==null) return true;
  EbonyIvoryAttackInput.install(patch);
  var attack=patch.getSkill(SkillSlots.BASIC_ATTACK);
  if(attack==null || attack.getSkill()==null) return true;
  var arguments=new FriendlyByteBuf(Unpooled.buffer());
  try { attack.requestCasting(patch,arguments); }
  finally { arguments.release(); }
  return true;
 }
 private EnderblasterFireInput() {}
}
