package com.voidjam.wmc.port.vergil;

import com.mojang.blaze3d.platform.InputConstants;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;

@Mod.EventBusSubscriber(modid="wmc",value=Dist.CLIENT)
public final class DsdJudgementCutClient {
 private static boolean captured;
 private static boolean down(){
  var mc=Minecraft.getInstance();var key=Keys.CUT.getKey();long window=mc.getWindow().getWindow();
  if(key.getValue()<0)return false;
  if(key.getType()==InputConstants.Type.MOUSE)return GLFW.glfwGetMouseButton(window,key.getValue())==GLFW.GLFW_PRESS;
  if(key.getType()==InputConstants.Type.KEYSYM)return InputConstants.isKeyDown(window,key.getValue());return Keys.CUT.isDown();
 }
 private static boolean eligible(){
  var mc=Minecraft.getInstance();if(mc.player==null||mc.level==null||mc.screen!=null||!mc.isWindowActive()||!mc.player.isAlive()||mc.player.isSpectator()
   ||!mc.player.getMainHandItem().is(WMCContentPort.DEVIL_SWORD_DANTE.get())
   ||!InputConstants.isKeyDown(mc.getWindow().getWindow(),GLFW.GLFW_KEY_LEFT_CONTROL))return false;
  var patch=EpicFightCapabilities.getEntityPatch(mc.player,PlayerPatch.class);return patch!=null&&patch.isEpicFightMode();
 }
 public static boolean interceptAttack(){return eligible()&&down();}
 private static void send(int action){DsdJudgementCutMode.CHANNEL.sendToServer(new DsdJudgementCutMode.Input(action));}
 private static void begin(){if(!captured&&interceptAttack()){captured=true;send(1);}}
 @SubscribeEvent(priority=EventPriority.HIGHEST) public static void key(InputEvent.Key event){
  var key=Keys.CUT.getKey();if(event.getAction()==GLFW.GLFW_PRESS&&key.getType()==InputConstants.Type.KEYSYM&&key.getValue()==event.getKey())begin();
  else if(event.getAction()==GLFW.GLFW_PRESS&&event.getKey()==GLFW.GLFW_KEY_LEFT_CONTROL)begin();
 }
 @SubscribeEvent(priority=EventPriority.HIGHEST) public static void mouse(InputEvent.MouseButton.Pre event){
  var key=Keys.CUT.getKey();if(event.getAction()==GLFW.GLFW_PRESS&&key.getType()==InputConstants.Type.MOUSE&&key.getValue()==event.getButton()&&interceptAttack()){begin();event.setCanceled(true);}
 }
 @SubscribeEvent(priority=EventPriority.HIGHEST) public static void interaction(InputEvent.InteractionKeyMappingTriggered event){
  if(interceptAttack()&&(event.isAttack()||event.isUseItem())){event.setCanceled(true);event.setSwingHand(false);}
 }
 @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event){
  if(event.phase!=TickEvent.Phase.END)return;var mc=Minecraft.getInstance();
  if(mc.player==null||mc.getConnection()==null){captured=false;return;}
  if(!captured)return;
  if(!eligible()){send(0);captured=false;return;}
  if(!down()){send(3);captured=false;return;}
  if(mc.player.tickCount%5==0)send(2);
 }
 @SubscribeEvent public static void logout(ClientPlayerNetworkEvent.LoggingOut event){captured=false;}
 @SubscribeEvent public static void tooltip(net.minecraftforge.event.entity.player.ItemTooltipEvent event){
  if(event.getItemStack().is(WMCContentPort.DEVIL_SWORD_DANTE.get()))event.getToolTip().add(net.minecraft.network.chat.Component.translatable("item.wmc.dsd_judgement_cut_hint",Keys.CUT.getTranslatedKeyMessage()));
 }
 @Mod.EventBusSubscriber(modid="wmc",value=Dist.CLIENT,bus=Mod.EventBusSubscriber.Bus.MOD)
 public static final class Keys {
  public static final KeyMapping CUT=new KeyMapping("key.wmc.dsd_judgement_cut",net.minecraftforge.client.settings.KeyConflictContext.IN_GAME,InputConstants.Type.MOUSE,GLFW.GLFW_MOUSE_BUTTON_RIGHT,"key.categories.wmc");
  @SubscribeEvent public static void register(net.minecraftforge.client.event.RegisterKeyMappingsEvent event){event.register(CUT);}
  private Keys(){}
 }
 private DsdJudgementCutClient(){}
}
