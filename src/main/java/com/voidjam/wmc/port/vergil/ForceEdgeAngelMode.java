package com.voidjam.wmc.port.vergil;
import java.util.*;
import java.util.function.Supplier;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.*;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.gameasset.Animations;
/** Server-owned Force Edge/DSD Angel mode; the original capability and innate stay installed. */
@Mod.EventBusSubscriber(modid="wmc")
public final class ForceEdgeAngelMode {
 private static final Map<ServerPlayer,State> STATES=new WeakHashMap<>();
 public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation("wmc","force_edge_angel"),()->"1","1"::equals,"1"::equals);
 private static final class State {
  net.minecraft.world.item.Item weapon;
  boolean held,special,primary,forward,jump,staminaEvent,followEvent;
  int received,specialTicks,primaryTicks,pending,deadline,lastAttack=-1;
  String previous="Yamato_root",move;
 }
 public record Input(boolean held,boolean special,boolean primary,boolean forward,boolean jump,int attack){
  static void encode(Input p,FriendlyByteBuf b){b.writeBoolean(p.held);b.writeBoolean(p.special);b.writeBoolean(p.primary);b.writeBoolean(p.forward);b.writeBoolean(p.jump);b.writeByte(p.attack);}
  static Input decode(FriendlyByteBuf b){return new Input(b.readBoolean(),b.readBoolean(),b.readBoolean(),b.readBoolean(),b.readBoolean(),b.readUnsignedByte());}
  static void handle(Input p,Supplier<NetworkEvent.Context> supplier){var c=supplier.get();c.enqueueWork(()->receive(c.getSender(),p));c.setPacketHandled(true);}
 }
 public static void register(){CHANNEL.registerMessage(0,Input.class,Input::encode,Input::decode,Input::handle,Optional.of(NetworkDirection.PLAY_TO_SERVER));}
 private static boolean weapon(ServerPlayer p){return p.getMainHandItem().is(WMCContentPort.FORCE_EDGE.get())||p.getMainHandItem().is(WMCContentPort.DEVIL_SWORD_DANTE.get());}
 public static void releaseInput(ServerPlayer p){var s=STATES.get(p);if(s!=null){s.held=false;s.special=false;s.pending=0;s.specialTicks=0;s.previous="Yamato_root";s.primary=false;s.primaryTicks=0;s.forward=false;s.jump=false;}}
 private static boolean valid(ServerPlayer p,ServerPlayerPatch patch){return p.isAlive()&&!p.isSpectator()&&!p.isPassenger()&&!p.isUsingItem()
  &&weapon(p)&&patch!=null&&patch.isEpicFightMode();}
 public static void receive(ServerPlayer p,Input input){
  if(p==null||(input.attack()!=0&&input.attack()!=1&&input.attack()!=3&&input.attack()!=13))return;
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);if(!valid(p,patch))return;
  var existing=STATES.get(p);if(existing!=null&&existing.weapon!=p.getMainHandItem().getItem()){
   if(playing(patch,existing))patch.playAnimationSynchronized(Animations.BIPED_IDLE,0);
   STATES.remove(p);
  }
  if(input.held())DsdDemonMode.releaseInput(p);
  var s=STATES.computeIfAbsent(p,k->{var created=new State();created.weapon=p.getMainHandItem().getItem();return created;});
  s.received=p.tickCount;s.held=input.held();if(!input.special())s.specialTicks=0;s.special=input.special();if(!input.primary())s.primaryTicks=0;s.primary=input.primary();s.forward=input.forward();s.jump=input.jump();
  if(!s.held){s.pending=0;s.previous="Yamato_root";return;}
  if(input.attack()!=0){s.pending=input.attack();s.deadline=p.tickCount+11;attempt(p,patch,s);}
 }
 private static void attempt(ServerPlayer p,ServerPlayerPatch patch,State s){
  if(s.pending==0||!s.held||s.lastAttack==p.tickCount||!patch.getEntityState().canBasicAttack()||patch.isHoldingAny())return;
  if(s.move==null&&patch.getTickSinceLastAction()>7)s.previous="Yamato_root";
  var move=ForceEdgeAngelRules.choose(s.previous,s.pending,new com.hm.efn.comboevents.condition.state.EFNOnGroundCondition().predicate(patch),new com.hm.efn.comboevents.condition.state.EFNAirborneCondition().predicate(patch),new com.hm.efn.comboevents.condition.state.EFNAirborneCondition(false,.1F).predicate(patch),patch.getStamina());s.pending=0;
  if(move!=null)play(p,patch,s,move.id());
 }
 private static void play(ServerPlayer p,ServerPlayerPatch patch,State s,String id){
  var m=YamatoRepertoire.get(id);s.move=id;s.previous=id;s.staminaEvent=false;s.followEvent=false;s.lastAttack=p.tickCount;
  patch.playAnimationSynchronized(YamatoNativeAnimations.resolve(m),m.convert());patch.resetActionTick();
  if(id.equals("v29")||id.equals("v30"))p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,30,1));
 }
 public static float damageFactor(ServerPlayer p){
  var s=STATES.get(p);if(s==null||s.move==null||!weapon(p)||s.weapon!=p.getMainHandItem().getItem())return 1;
  var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);if(patch==null)return 1;
  var m=YamatoRepertoire.get(s.move);var player=patch.getAnimator().getPlayerFor(YamatoNativeAnimations.resolve(m));
  return player.getRealAnimation().equals(YamatoNativeAnimations.resolve(m))?m.damage():1;
 }
 @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event){
  if(event.phase!=TickEvent.Phase.END||!(event.player instanceof ServerPlayer p))return;
  var s=STATES.get(p);if(s==null)return;var patch=EpicFightCapabilities.getEntityPatch(p,ServerPlayerPatch.class);
  if(!valid(p,patch)||s.weapon!=p.getMainHandItem().getItem()){
   if(patch!=null){if(playing(patch,s))patch.playAnimationSynchronized(Animations.BIPED_IDLE,0);}
   STATES.remove(p);return;
  }
  if(!ForceEdgeAngelRules.fresh(p.tickCount,s.received)){s.held=false;s.special=false;s.pending=0;s.specialTicks=0;s.primary=false;s.primaryTicks=0;s.forward=false;s.jump=false;s.previous="Yamato_root";}
  if(s.special)s.specialTicks++;if(s.primary)s.primaryTicks++;
  if(s.move!=null){
   var m=YamatoRepertoire.get(s.move);var accessor=YamatoNativeAnimations.resolve(m);var player=patch.getAnimator().getPlayerFor(accessor);
   if(!player.getRealAnimation().equals(accessor)||player.isEnd()){s.move=null;}
   else if(!player.getAnimation().get().isLinkAnimation()){
    float elapsed=player.getElapsedTime();
    if(!s.staminaEvent){for(var e:m.events())if(e.kind().equals("timeConsumeStamina")&&elapsed>=e.time()){
     patch.setStamina(Math.max(0,Math.min(patch.getMaxStamina(),patch.getStamina()-e.value())));patch.resetActionTick();s.staminaEvent=true;
    }}
    boolean timed=s.move.equals("v17")&&elapsed>=.55F||s.move.equals("v21")&&elapsed>=.23F||Set.of("v22","v23").contains(s.move)&&elapsed>=.29F;
    String follow=s.followEvent?null:ForceEdgeAngelRules.follow(s.move,elapsed,s.held,s.primary,s.primaryTicks,s.special,s.specialTicks,s.forward,s.jump,new com.hm.efn.comboevents.condition.state.EFNOnGroundCondition().predicate(patch),patch.getStamina());
    if(timed)s.followEvent=true;
    if(follow!=null)play(p,patch,s,follow);
   }
  }
  if(s.pending!=0){if(p.tickCount>s.deadline)s.pending=0;else attempt(p,patch,s);}
 }
 @SubscribeEvent public static void hit(net.minecraftforge.event.entity.living.LivingHurtEvent event){
  if(!(event.getSource().getEntity() instanceof ServerPlayer p)||!(event.getSource() instanceof yesman.epicfight.world.damagesource.EpicFightDamageSource source))return;
  var s=STATES.get(p);if(s==null||s.move==null||!weapon(p)||s.weapon!=p.getMainHandItem().getItem()||!Set.of("v21","v22","v23").contains(s.move))return;
  if(Objects.equals(source.getAnimation(),YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move))))event.getEntity().addEffect(new net.minecraft.world.effect.MobEffectInstance(com.hm.efn.registries.EFNMobEffectRegistry.HORIZONTAL_STOP.get(),5,1));
 }
 private static boolean playing(ServerPlayerPatch patch,State s){return s.move!=null&&patch.getAnimator().getPlayerFor(YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move))).getRealAnimation().equals(YamatoNativeAnimations.resolve(YamatoRepertoire.get(s.move)));}
 private ForceEdgeAngelMode(){}
}
