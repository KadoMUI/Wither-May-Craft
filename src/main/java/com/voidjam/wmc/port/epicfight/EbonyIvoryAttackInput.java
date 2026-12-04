package com.voidjam.wmc.port.epicfight;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;
/** Select WMC's own original clips after EF accepts a basic attack, for either input. */
@Mod.EventBusSubscriber(modid=WMCContentPort.MOD_ID)
public final class EbonyIvoryAttackInput {
 private static final UUID INPUT=UUID.fromString("92111488-c73f-4c29-8eb9-67fa821d422b");
 private static final Map<ServerPlayerPatch,EbonyIvoryCombo> COMBOS=new WeakHashMap<>();
 public static void install(ServerPlayerPatch patch) {
  if(COMBOS.containsKey(patch))return;
  var combo=new EbonyIvoryCombo();COMBOS.put(patch,combo);
  patch.getEventListener().addEventListener(PlayerEventListener.EventType.BASIC_ATTACK_EVENT,INPUT,event->{
   var player=patch.getOriginal();var item=player.getMainHandItem().getItem();
   if(item!=WMCContentPort.IVORY.get()&&item!=WMCContentPort.EBONY.get())return;
   // Mounted attacks retain EF's original mount branch; other weapons retain their own skills.
   if(player.isPassenger())return;
   event.setCanceled(true);
   if(!patch.isEpicFightMode()||!player.isAlive()||player.isSpectator()||player.isUsingItem()
     ||!patch.getEntityState().canBasicAttack())return;
   boolean air=!player.onGround()&&!player.isInWater()&&player.getDeltaMovement().y>-.05;
   int slot=combo.next(air,player.isSprinting(),patch.getTickSinceLastAction());
   switch(slot){
    case 0 -> patch.playAnimationSynchronized(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_2,0);
    case 1 -> patch.playAnimationSynchronized(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_3,0);
    case 2 -> patch.playAnimationSynchronized(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO,0);
    case 3 -> patch.playAnimationSynchronized(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT,0);
   }
   patch.resetActionTick();
  });
 }
 @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event){
  if(event.phase!=TickEvent.Phase.START||!(event.player instanceof ServerPlayer player))return;
  var patch=EpicFightCapabilities.getEntityPatch(player,ServerPlayerPatch.class);
  if(patch!=null)install(patch);
 }
 private EbonyIvoryAttackInput(){}
}
