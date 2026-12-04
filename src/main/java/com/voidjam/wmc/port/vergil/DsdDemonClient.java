package com.voidjam.wmc.port.vergil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent;
import org.lwjgl.glfw.GLFW;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
@Mod.EventBusSubscriber(modid="wmc",value=Dist.CLIENT)
public final class DsdDemonClient {
 private static boolean claimed,lastHeld,lastSpecial;
 private static boolean down(KeyMapping mapping){
  var mc=Minecraft.getInstance();var key=mapping.getKey();long window=mc.getWindow().getWindow();
  if(key.getType()==InputConstants.Type.MOUSE)return GLFW.glfwGetMouseButton(window,key.getValue())==GLFW.GLFW_PRESS;
  if(key.getType()==InputConstants.Type.KEYSYM)return InputConstants.isKeyDown(window,key.getValue());return mapping.isDown();
 }
 private static boolean eligible(){var mc=Minecraft.getInstance();if(mc.player==null||mc.level==null||mc.screen!=null||!mc.isWindowActive()||!mc.player.isAlive()||mc.player.isSpectator()
  ||!(mc.player.getMainHandItem().is(WMCContentPort.DEVIL_SWORD_DANTE.get())||mc.player.getMainHandItem().is(WMCContentPort.SPARDA.get())))return false;
  var patch=EpicFightCapabilities.getEntityPatch(mc.player,PlayerPatch.class);return patch!=null&&patch.isEpicFightMode();
 }
 public static boolean interceptAttack(){return eligible()&&!com.voidjam.wmc.port.epicfight.client.HeartpiercerClient.interceptAttack()&&!DsdJudgementCutClient.interceptAttack()&&!ForceEdgeAngelClient.interceptAttack()&&down(com.hm.efn.client.input.keymapping.EFNKeyMappings.DEMON)
  &&!InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(),GLFW.GLFW_KEY_LEFT_CONTROL);}
 private static void send(int attack){boolean held=interceptAttack();boolean special=held&&down(com.p1nero.invincible.client.InvincibleKeyMappings.KEY3);
  DsdDemonMode.CHANNEL.sendToServer(new DsdDemonMode.Input(held,special,attack==1&&special?13:attack));claimed=held;lastHeld=held;lastSpecial=special;
 }
 @SubscribeEvent(priority=EventPriority.HIGHEST) public static void mouse(InputEvent.MouseButton.Pre event){
  if(event.getAction()!=GLFW.GLFW_PRESS||!interceptAttack())return;
  var mc=Minecraft.getInstance();var primary=mc.options.keyAttack.getKey();var special=com.p1nero.invincible.client.InvincibleKeyMappings.KEY3.getKey();
  int input=primary.getType()==InputConstants.Type.MOUSE&&primary.getValue()==event.getButton()?1:special.getType()==InputConstants.Type.MOUSE&&special.getValue()==event.getButton()?3:0;
  if(input!=0){event.setCanceled(true);send(input);}
 }
 @SubscribeEvent(priority=EventPriority.HIGHEST) public static void key(InputEvent.Key event){
  if(event.getAction()!=GLFW.GLFW_PRESS||!interceptAttack())return;
  var mc=Minecraft.getInstance();var primary=mc.options.keyAttack.getKey();var special=com.p1nero.invincible.client.InvincibleKeyMappings.KEY3.getKey();
  if(primary.getType()==InputConstants.Type.KEYSYM&&primary.getValue()==event.getKey())send(1);
  else if(special.getType()==InputConstants.Type.KEYSYM&&special.getValue()==event.getKey())send(3);
 }
 @SubscribeEvent(priority=EventPriority.HIGHEST) public static void interaction(InputEvent.InteractionKeyMappingTriggered event){
  if(interceptAttack()&&(event.isAttack()||event.isUseItem())){event.setCanceled(true);event.setSwingHand(false);}
 }
 @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event){
  if(event.phase!=TickEvent.Phase.END)return;var mc=Minecraft.getInstance();if(mc.player==null||mc.getConnection()==null)return;
  boolean held=interceptAttack(),special=held&&down(com.p1nero.invincible.client.InvincibleKeyMappings.KEY3);
  if(held!=lastHeld||special!=lastSpecial||(held&&mc.player.tickCount%5==0)||(claimed&&!eligible()))send(0);
 }
 @SubscribeEvent public static void logout(ClientPlayerNetworkEvent.LoggingOut event){claimed=false;lastHeld=false;lastSpecial=false;}
 @SubscribeEvent public static void tooltip(net.minecraftforge.event.entity.player.ItemTooltipEvent event){if(event.getItemStack().is(WMCContentPort.DEVIL_SWORD_DANTE.get())||event.getItemStack().is(WMCContentPort.SPARDA.get()))event.getToolTip().add(net.minecraft.network.chat.Component.translatable("item.wmc.dsd_demon_hint",com.hm.efn.client.input.keymapping.EFNKeyMappings.DEMON.getTranslatedKeyMessage(),com.p1nero.invincible.client.InvincibleKeyMappings.KEY3.getTranslatedKeyMessage()));}
 private DsdDemonClient(){}
}
