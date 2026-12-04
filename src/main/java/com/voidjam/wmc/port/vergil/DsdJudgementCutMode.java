package com.voidjam.wmc.port.vergil;

import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.*;
import net.minecraftforge.network.simple.SimpleChannel;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

/** DSD-only native regular Judgement Cut; never installs Yamato's innate/ultimate. */
@Mod.EventBusSubscriber(modid="wmc")
public final class DsdJudgementCutMode {
 public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation("wmc","dsd_judgement_cut"),()->"1","1"::equals,"1"::equals);
 private static final Map<ServerPlayer,State> STATES=new WeakHashMap<>();
 private static final Map<ServerPlayer,Integer> LAST_START=new WeakHashMap<>();
 private static final class State {
  final int started;
  int received;
  boolean charging=true;
  String move="Judgement_Cut";
  State(int tick){started=tick;received=tick;}
 }
 // 0: cancel, 1: press, 2: held heartbeat, 3: release. No animation/duration comes from the client.
 public record Input(int action){
  static void encode(Input p,FriendlyByteBuf b){b.writeByte(p.action());}
  static Input decode(FriendlyByteBuf b){return new Input(b.readUnsignedByte());}
  static void handle(Input p,Supplier<NetworkEvent.Context> supplier){var c=supplier.get();c.enqueueWork(()->receive(c.getSender(),p));c.setPacketHandled(true);}
 }
 public static void register(){CHANNEL.registerMessage(0,Input.class,Input::encode,Input::decode,Input::handle,Optional.of(NetworkDirection.PLAY_TO_SERVER));}
 private static boolean valid(ServerPlayer p,ServerPlayerPatch patch){return p.isAlive()&&!p.isSpectator()&&!p.isPassenger()&&!p.isUsingItem()
  &&p.getMainHandItem().is(WMCContentPort.DEVIL_SWORD_DANTE.get())&&patch!=null&&patch.isEpicFightMode();}
 private static boolean playing(ServerPlayerPatch patch,State s){return patch.getAnimator().getPlayerFor(YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move))).getRealAnimation().equals(YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move)));}
 public static void cancel(ServerPlayer p){
  var s=STATES.remove(p);if(s==null||!s.charging)return;
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);
  if(patch!=null&&playing(patch,s))patch.playAnimationSynchronized(Animations.BIPED_IDLE,0);
 }
 public static void receive(ServerPlayer p,Input input){
  if(p==null||input.action()<0||input.action()>3)return;
  if(input.action()==0){cancel(p);return;}
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);
  if(!valid(p,patch)){cancel(p);return;}
  var s=STATES.get(p);
  if(input.action()==1){
   if(s!=null||LAST_START.getOrDefault(p,-1)==p.tickCount||!patch.getEntityState().canBasicAttack()||patch.isHoldingAny())return;
   DsdDemonMode.releaseInput(p);ForceEdgeAngelMode.releaseInput(p);
   s=new State(p.tickCount);STATES.put(p,s);LAST_START.put(p,p.tickCount);
   patch.playAnimationSynchronized(YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move)),0);
   patch.resetActionTick();return;
  }
  if(s==null||!s.charging)return;
  if(!playing(patch,s)||!DsdJudgementCutRules.fresh(p.tickCount,s.received)){cancel(p);return;}
  s.received=p.tickCount;
  if(input.action()==3)release(p,patch,s);
 }
 private static void release(ServerPlayer p,ServerPlayerPatch patch,State s){
  int ticks=DsdJudgementCutRules.duration(p.tickCount,s.started);
  s.charging=false;s.move=DsdJudgementCutRules.release(ticks);
  var move=YamatoRepertoire.get(s.move);
  patch.playAnimationSynchronized(YamatoNativeAnimations.resolve(move),move.convert());
  patch.setStamina(DsdJudgementCutRules.stamina(ticks,patch.getStamina(),patch.getMaxStamina()));
  patch.playSound(com.hm.efn.client.sound.EFNSounds.JUDGEMENTCUT.get(),.6F,0,0);
  patch.resetActionTick();
 }
 @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event){
  if(event.phase!=TickEvent.Phase.END||!(event.player instanceof ServerPlayer p))return;
  var s=STATES.get(p);if(s==null)return;
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);
  if(!valid(p,patch)){cancel(p);return;}
  var player=patch.getAnimator().getPlayerFor(YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move)));
  if(!playing(patch,s)||player.isEnd()){STATES.remove(p);return;}
  if(!s.charging)return;
  if(!DsdJudgementCutRules.fresh(p.tickCount,s.received)){cancel(p);return;}
  if(DsdJudgementCutRules.duration(p.tickCount,s.started)>=DsdJudgementCutRules.MAX_CHARGE_TICKS)release(p,patch,s);
 }
 @SubscribeEvent public static void dimension(net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event){
  if(event.getEntity() instanceof ServerPlayer p){cancel(p);LAST_START.remove(p);}
 }
 @SubscribeEvent public static void logout(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event){
  if(event.getEntity() instanceof ServerPlayer p){cancel(p);LAST_START.remove(p);}
 }
 @SubscribeEvent public static void stopped(net.minecraftforge.event.server.ServerStoppedEvent event){STATES.clear();LAST_START.clear();}
 private DsdJudgementCutMode(){}
}
