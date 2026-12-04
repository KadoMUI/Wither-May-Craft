package com.voidjam.wmc.port.epicfight;
import java.nio.file.*;
import java.util.*;
import com.google.gson.*;
import com.mojang.blaze3d.vertex.*;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.client.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
@Mod.EventBusSubscriber(modid="wmc",value=Dist.CLIENT)
public final class TextureClientAudit {
 private static boolean done;
 @SubscribeEvent public static void render(TickEvent.RenderTickEvent event) {
  if(event.phase!=TickEvent.Phase.END)return;
  var mc=Minecraft.getInstance();if(done || mc.getOverlay()!=null || mc.screen==null)return;done=true;
  var report=new JsonArray();
  try {
   for(var entry:WMCContentPort.ITEMS.getEntries()) {
    var stack=entry.get().getDefaultInstance();var result=new JsonObject();result.addProperty("item",entry.getId().toString());var contexts=new JsonObject();
    for(var context:new ItemDisplayContext[]{ItemDisplayContext.GUI,ItemDisplayContext.THIRD_PERSON_RIGHT_HAND,ItemDisplayContext.THIRD_PERSON_LEFT_HAND,ItemDisplayContext.FIRST_PERSON_RIGHT_HAND,ItemDisplayContext.GROUND,ItemDisplayContext.FIXED}) {
     var model=mc.getItemRenderer().getModel(stack,null,null,0).applyTransform(context,new PoseStack(),false);var sprites=new TreeSet<String>();int quads=0;
     for(int face=-1;face<6;face++)for(var quad:model.getQuads(null,face==-1?null:Direction.values()[face],RandomSource.create(0))) {
      var name=quad.getSprite().contents().name();if(name.equals(MissingTextureAtlasSprite.getLocation()))throw new AssertionError(entry.getId()+" has missing texture in "+context);sprites.add(name.toString());quads++;
     }
     if(quads==0)throw new AssertionError(entry.getId()+" has empty baked model in "+context);
     var data=new JsonObject();data.addProperty("quads",quads);var arr=new JsonArray();sprites.forEach(arr::add);data.add("sprites",arr);contexts.add(context.name(),data);
    }
    result.add("contexts",contexts);report.add(result);
   }
   var atlasField=net.minecraft.client.particle.ParticleEngine.class.getDeclaredField("textureAtlas");atlasField.setAccessible(true);
   var particleAtlas=(net.minecraft.client.renderer.texture.TextureAtlas)atlasField.get(mc.particleEngine);
   for(int i=1;i<=6;i++) {
    var sprite=particleAtlas.getSprite(new net.minecraft.resources.ResourceLocation("wmc","overblood_cut"+i));
    if(sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation()))throw new AssertionError("Original Overblood frame missing: "+i);
   }
   for(String name:new String[]{"textures/gui/overlay/true_berserk.png","textures/gui/skills/true_berserk.png","textures/gui/skills/tsunami.png","sounds/legacy/ground_slam.ogg"})
    mc.getResourceManager().getResource(new net.minecraft.resources.ResourceLocation("wmc",name)).orElseThrow();
   var providerField=net.minecraft.client.particle.ParticleEngine.class.getDeclaredField("providers");providerField.setAccessible(true);
   var providers=(java.util.Map<?,?>)providerField.get(mc.particleEngine);
   for(var type:java.util.List.of(LegacyParticles.OVERBLOOD_HIT.get(),LegacyParticles.OVERBLOOD_CUT.get(),LegacyParticles.WOM_GROUND_SLAM.get()))
    if(providers.get(net.minecraft.core.registries.BuiltInRegistries.PARTICLE_TYPE.getKey(type))==null)throw new AssertionError("Sword particle provider missing: "+type);
   if(com.voidjam.wmc.port.epicfight.swords.SwordSkills.TRUE_BERSERK==null || com.voidjam.wmc.port.epicfight.swords.SwordSkills.TSUNAMI==null)throw new AssertionError("Sword skills not registered on client");
   Files.writeString(Path.of("sword-client-audit.json"),"{\"overblood_frames\":6,\"particle_providers\":3,\"overlay_icons_audio\":true,\"sword_skills_registered\":true}");
   System.out.println("WMC_SWORD_CLIENT_AUDIT_PASS: original Overblood frames, all 3 new particle providers, Berserk overlay/icons/audio and skills loaded");
   for(var texture : new net.minecraft.resources.ResourceLocation[]{
      com.voidjam.wmc.port.client.DevilTriggerArmorLayer.OUTER, com.voidjam.wmc.port.client.DevilTriggerArmorLayer.INNER}) {
    try(var stream=mc.getResourceManager().getResource(texture).orElseThrow().open();
        var pixels=com.mojang.blaze3d.platform.NativeImage.read(stream)) {
     if(pixels.getWidth()!=64 || pixels.getHeight()!=32) throw new AssertionError("DT texture size changed: "+texture);
    }
   }
   for(var slot : new net.minecraft.world.entity.EquipmentSlot[]{net.minecraft.world.entity.EquipmentSlot.HEAD,
       net.minecraft.world.entity.EquipmentSlot.CHEST,net.minecraft.world.entity.EquipmentSlot.LEGS,net.minecraft.world.entity.EquipmentSlot.FEET}) {
    if(yesman.epicfight.api.client.model.Meshes.BIPED.get().getHumanoidArmorModel(slot).get()==null)
     throw new AssertionError("DT posed armor mesh missing: "+slot);
   }
   Files.writeString(Path.of("devil-trigger-client-audit.json"),"{\"original_texture_layers\":2,\"texture_dimensions\":[64,32],\"posed_armor_meshes\":4}");
   for(String prefix:new String[]{"solar_hit_","solar_hit_polvora_"}) {
    int count=prefix.equals("solar_hit_")?8:7;
    for(int frame=0;frame<count;frame++) {
     var sprite=particleAtlas.getSprite(new net.minecraft.resources.ResourceLocation("wmc","legacy/"+prefix+String.format("%04d",frame)));
     if(sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation()))throw new AssertionError("Red Queen Solar frame missing: "+prefix+frame);
    }
   }
   for(var type:java.util.List.of(LegacyParticles.SOLAR_HIT.get(),LegacyParticles.SOLAR_HIT_UP.get(),LegacyParticles.SOLAR_POLVORA_HIT.get(),LegacyParticles.SOLAR_CUT.get(),LegacyParticles.SOLAR_POLVORA.get()))
    if(providers.get(net.minecraft.core.registries.BuiltInRegistries.PARTICLE_TYPE.getKey(type))==null)throw new AssertionError("Red Queen particle provider missing: "+type);
   for(String resource:new String[]{"item_skins/redqueen.json","textures/legacy/wom/particle/solar/weapon_trail/basic.png","textures/gui/skills/weapon_passive/dodge_master.png","sounds/legacy/sfx/solar_hit.ogg"})
    mc.getResourceManager().getResource(new net.minecraft.resources.ResourceLocation("wmc",resource)).orElseThrow();
   if(com.voidjam.wmc.port.epicfight.redqueen.RedQueenSkills.DODGEMASTER==null)throw new AssertionError("Dodgemaster not registered");
   Files.writeString(Path.of("redqueen-client-audit.json"),"{\"solar_frames\":15,\"particle_providers\":5,\"trail_icon_audio\":true,\"dodgemaster_registered\":true}");
   for(String resource:new String[]{"animmodels/animations/heartpiercer/biped/asanginxst_heartpiercer.json","animmodels/animations/heartpiercer/biped/data/asanginxst_heartpiercer.json","licenses/heartpiercer.txt"})
    mc.getResourceManager().getResource(new net.minecraft.resources.ResourceLocation("wmc",resource)).orElseThrow();
   var heartpiercer=com.voidjam.wmc.port.epicfight.heartpiercer.HeartpiercerAnimations.HEARTPIERCER;
   if(heartpiercer==null || heartpiercer.get().phases.length!=3)throw new AssertionError("Heartpiercer client animation missing");
   Files.writeString(Path.of("heartpiercer-client-audit.json"),"{\"phases\":3,\"clip_sidecar_attribution\":true}");
   if(RuinePlunderSwordParticle.MESH.get()==null)throw new AssertionError("Original Soul Snatch sword mesh failed to load");
   var skin=mc.getResourceManager().getResource(new net.minecraft.resources.ResourceLocation("wmc","item_skins/ivory.json")).orElseThrow();
   if(!new String(skin.open().readAllBytes(),java.nio.charset.StandardCharsets.UTF_8).contains("wmc:ebony_and_ivory"))throw new AssertionError("Ivory skin unavailable");
   var renderer=yesman.epicfight.client.ClientEngine.getInstance().renderEngine.getItemRenderer(WMCContentPort.IVORY.get().getDefaultInstance());
   if(!(renderer instanceof EbonyIvoryRenderer))throw new AssertionError("Paired Ivory renderer not installed: "+renderer);
   com.mojang.blaze3d.systems.RenderSystem.setProjectionMatrix(new org.joml.Matrix4f().setOrtho(0,mc.getWindow().getGuiScaledWidth(),mc.getWindow().getGuiScaledHeight(),0,1000,21000),VertexSorting.ORTHOGRAPHIC_Z);
   var view=com.mojang.blaze3d.systems.RenderSystem.getModelViewStack();view.pushPose();view.setIdentity();view.translate(0,0,-11000);com.mojang.blaze3d.systems.RenderSystem.applyModelViewMatrix();
   com.mojang.blaze3d.systems.RenderSystem.clear(256,Minecraft.ON_OSX);
   com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1,1,1,1);
   var graphics=new net.minecraft.client.gui.GuiGraphics(mc,mc.renderBuffers().bufferSource());graphics.fill(0,0,mc.getWindow().getGuiScaledWidth(),mc.getWindow().getGuiScaledHeight(),0xff20242a);
   graphics.drawString(mc.font,"WMC original textures: baked model audit passed",12,12,0xffffff);
   int index=0;for(var entry:WMCContentPort.ITEMS.getEntries()) {int x=12+(index%7)*55,y=40+(index/7)*60;graphics.pose().pushPose();graphics.pose().translate(x,y,0);graphics.pose().scale(2,2,2);graphics.renderItem(entry.get().getDefaultInstance(),0,0);graphics.pose().popPose();graphics.drawString(mc.font,entry.getId().getPath(),x,y+35,0xffffff);index++;}
   graphics.flush();
   Files.writeString(Path.of("texture-client-audit.json"),new GsonBuilder().setPrettyPrinting().create().toJson(report));
   try(var screenshot=Screenshot.takeScreenshot(mc.getMainRenderTarget())) {screenshot.writeToFile(Path.of("texture-client-audit.png"));}
   System.out.println("WMC_TEXTURE_CLIENT_AUDIT_PASS: 13 items, 6 contexts, no missing sprites; Soul Snatch mesh and dual-pistol renderer loaded");mc.stop();
  } catch(Throwable error) {error.printStackTrace();System.out.println("WMC_TEXTURE_CLIENT_AUDIT_FAIL: "+error);mc.stop();}
 }
}
