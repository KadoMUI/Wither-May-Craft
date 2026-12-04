package com.voidjam.wmc.port.epicfight.heartpiercer;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
/** Server owns weapon/state validation and broadcasts the registered EF attack. */
public final class HeartpiercerNetwork {
 private static final String VERSION="4";
 private static final Map<ServerPlayer,MillionStabsWindow> WINDOWS=new WeakHashMap<>();
 private static final Map<ServerPlayer,net.minecraft.world.item.Item> WEAPONS=new WeakHashMap<>();
 private static final Map<ServerPlayer,Integer> STARTED_TICK=new WeakHashMap<>();
 public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation("wmc","heartpiercer"),
  ()->VERSION,VERSION::equals,VERSION::equals);
 public static boolean activate(ServerPlayer player) {
  if (player==null || !player.isAlive() || player.isSpectator() || player.isUsingItem()
    || !player.onGround() || !WMCContentPort.supportsMillionStabs(player.getMainHandItem().getItem())) return false;
  var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);
  if (patch==null || !patch.isEpicFightMode() || !patch.getEntityState().canUseSkill()
    || patch.getEntityState().inaction() || patch.isHoldingAny() || HeartpiercerAnimations.HEARTPIERCER==null) return false;
  // Prevent same-tick packet duplicates before EF's next entity-state update.
  if (STARTED_TICK.getOrDefault(player,Integer.MIN_VALUE)==player.tickCount) return false;
  var previous=WINDOWS.get(player);
  if(previous!=null) return false;
  WINDOWS.put(player,new MillionStabsWindow(player.tickCount));
  WEAPONS.put(player,player.getMainHandItem().getItem());
  STARTED_TICK.put(player,player.tickCount);
  patch.playAnimationSynchronized(HeartpiercerAnimations.HEARTPIERCER,0.0f);
  patch.resetActionTick();
  return true;
 }
 public static boolean canLoop(ServerPlayer player) {
  var window=WINDOWS.get(player);return window!=null && valid(player) && window.canLoop(player.tickCount);
 }
 public static void click(ServerPlayer player) {
  if(player==null) return;
  var window=WINDOWS.get(player);
  if(window!=null && valid(player)) window.click(player.tickCount);
 }
 private static boolean valid(ServerPlayer player) {
  return player.isAlive() && !player.isSpectator() && !player.isUsingItem()
    && WMCContentPort.supportsMillionStabs(player.getMainHandItem().getItem())
    && WEAPONS.get(player)==player.getMainHandItem().getItem();
 }
 public static boolean holdStinger(ServerPlayer player) {
  var window=WINDOWS.get(player);
  return window!=null && !window.hasMashed();
 }
 private static void clearWindow(ServerPlayer player) {
  WINDOWS.remove(player);WEAPONS.remove(player);
 }
 public static void afterAttackTick(ServerPlayer player) {
  var window=WINDOWS.get(player);if(window==null) return;
  var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);
  if(patch==null)return;
  var animation=patch.getAnimator().getPlayerFor(HeartpiercerAnimations.HEARTPIERCER);
  if(animation==null||animation.getAnimation().get().isLinkAnimation()
    ||!animation.getRealAnimation().equals(HeartpiercerAnimations.HEARTPIERCER)) return;
  if(!window.hasMashed() && animation.getElapsedTime()>=0.37f) {
   window.reachedStinger(player.tickCount);
   if(window.stingerWaitExpired(player.tickCount)) {
    // Blend out of the actual completed thrust. The wait starts at contact,
    // never at the request or while the link animation is playing.
    patch.playAnimationSynchronized(yesman.epicfight.gameasset.Animations.BIPED_IDLE,.12f);
    clearWindow(player);
   } else CHANNEL.send(net.minecraftforge.network.PacketDistributor.TRACKING_ENTITY_AND_SELF.with(()->player),new Seek(player.getId(),0.37f));
   return;
  }
  if(window.hasMashed()&&animation.getElapsedTime()>=.37f&&window.releaseStingerOnce())
   CHANNEL.send(net.minecraftforge.network.PacketDistributor.TRACKING_ENTITY_AND_SELF.with(()->player),
    new Seek(player.getId(),Math.max(.38f,animation.getElapsedTime())));
  if(window.canLoop(player.tickCount) && animation.getElapsedTime()>=0.66f && animation.getElapsedTime()<0.68f) {
   animation.setElapsedTime(0.38f);
   patch.updateEntityState();
   CHANNEL.send(net.minecraftforge.network.PacketDistributor.TRACKING_ENTITY_AND_SELF.with(()->player),new Seek(player.getId(),0.38f));
  } else if(animation.getElapsedTime()>=.66f&&window.releaseStabsOnce()) {
   CHANNEL.send(net.minecraftforge.network.PacketDistributor.TRACKING_ENTITY_AND_SELF.with(()->player),
    new Seek(player.getId(),Math.max(.68f,animation.getElapsedTime())));
  }
 }
 public record Seek(int entity,float time) {
  static void encode(Seek packet,FriendlyByteBuf buffer) { buffer.writeInt(packet.entity);buffer.writeFloat(packet.time); }
  static Seek decode(FriendlyByteBuf buffer) { return new Seek(buffer.readInt(),buffer.readFloat()); }
  static void handle(Seek packet,Supplier<NetworkEvent.Context> supplier) {
   var context=supplier.get();context.enqueueWork(()->net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(
    net.minecraftforge.api.distmarker.Dist.CLIENT,()->()->com.voidjam.wmc.port.epicfight.client.HeartpiercerClient.seek(packet.entity,packet.time)));
   context.setPacketHandled(true);
  }
 }
 public record Release() {
  static void encode(Release packet,FriendlyByteBuf buffer) {}
  static Release decode(FriendlyByteBuf buffer) { return new Release(); }
  static void handle(Release packet,Supplier<NetworkEvent.Context> supplier) {
   var context=supplier.get();context.enqueueWork(()-> {
    var player=context.getSender();if(player!=null) {
      if(WINDOWS.containsKey(player)) {
       var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);
       if(patch!=null) patch.playAnimationSynchronized(yesman.epicfight.gameasset.Animations.BIPED_IDLE,0);
      }
      clearWindow(player);
    }
   });context.setPacketHandled(true);
  }
 }
 public static final class Lifecycle {
  @net.minecraftforge.eventbus.api.SubscribeEvent public static void tick(net.minecraftforge.event.TickEvent.PlayerTickEvent event) {
   if(event.phase!=net.minecraftforge.event.TickEvent.Phase.START || !(event.player instanceof ServerPlayer player)) return;
   var window=WINDOWS.get(player);if(window==null) return;
   var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);
   var animation=patch==null?null:patch.getAnimator().getPlayerFor(HeartpiercerAnimations.HEARTPIERCER);
   boolean playing=animation!=null && animation.getRealAnimation().equals(HeartpiercerAnimations.HEARTPIERCER) && !animation.isEnd();
   if(!valid(player) || patch==null || !patch.isEpicFightMode() || window.expired(player.tickCount)
      || !window.groundedOrBriefAirborne(player.onGround()
       || !player.level().noCollision(player,player.getBoundingBox().move(0,-.15,0)))) {
    clearWindow(player);
    if(playing) patch.playAnimationSynchronized(yesman.epicfight.gameasset.Animations.BIPED_IDLE,0.0f);
   } else if(!playing && player.tickCount>window.started()+12) clearWindow(player);
  }
  private static void clear(net.minecraftforge.event.entity.player.PlayerEvent event) {
   if(event.getEntity() instanceof ServerPlayer player) { clearWindow(player);STARTED_TICK.remove(player); }
  }
  @net.minecraftforge.eventbus.api.SubscribeEvent public static void logout(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) { clear(event); }
  @net.minecraftforge.eventbus.api.SubscribeEvent public static void dimension(net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event) { clear(event); }
  @net.minecraftforge.eventbus.api.SubscribeEvent public static void respawn(net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) { clear(event); }
  @net.minecraftforge.eventbus.api.SubscribeEvent public static void stopped(net.minecraftforge.event.server.ServerStoppedEvent event) { WINDOWS.clear();WEAPONS.clear();STARTED_TICK.clear(); }
 }
 public record Activate() {
  static void encode(Activate packet,FriendlyByteBuf buffer) {}
  static Activate decode(FriendlyByteBuf buffer) { return new Activate(); }
  static void handle(Activate packet,Supplier<NetworkEvent.Context> supplier) {
   var context=supplier.get();context.enqueueWork(()->activate(context.getSender()));context.setPacketHandled(true);
  }
 }
 public record Mash() {
  static void encode(Mash packet,FriendlyByteBuf buffer) {}
  static Mash decode(FriendlyByteBuf buffer) { return new Mash(); }
  static void handle(Mash packet,Supplier<NetworkEvent.Context> supplier) {
   var context=supplier.get();context.enqueueWork(()->click(context.getSender()));context.setPacketHandled(true);
  }
 }
 public static void register() {
  net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(Lifecycle.class);
  CHANNEL.messageBuilder(Activate.class,0,NetworkDirection.PLAY_TO_SERVER)
   .encoder(Activate::encode).decoder(Activate::decode).consumerNetworkThread(Activate::handle).add();
  CHANNEL.messageBuilder(Release.class,1,NetworkDirection.PLAY_TO_SERVER)
   .encoder(Release::encode).decoder(Release::decode).consumerNetworkThread(Release::handle).add();
  CHANNEL.messageBuilder(Seek.class,2,NetworkDirection.PLAY_TO_CLIENT)
   .encoder(Seek::encode).decoder(Seek::decode).consumerNetworkThread(Seek::handle).add();
  CHANNEL.messageBuilder(Mash.class,3,NetworkDirection.PLAY_TO_SERVER)
   .encoder(Mash::encode).decoder(Mash::decode).consumerNetworkThread(Mash::handle).add();
 }
 private HeartpiercerNetwork() {}
}
