package com.voidjam.wmc.port.epicfight.client;
import com.voidjam.wmc.port.epicfight.LegacyEntities;
import com.voidjam.wmc.port.epicfight.LegacyParticles;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid = "wmc", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class LegacyShootingClient {
 @SubscribeEvent public static void particles(RegisterParticleProvidersEvent event) {
  if (!ModList.get().isLoaded("epicfight")) return;
  event.registerSpecial(LegacyParticles.WOM_GROUND_SLAM.get(), new WOMGroundSlamParticle.Provider());
  event.registerSpecial(LegacyParticles.OVERBLOOD_HIT.get(), new OverbloodHitParticle.Provider());
  event.registerSpriteSet(LegacyParticles.OVERBLOOD_CUT.get(), OverbloodCutParticle.Provider::new);
  event.registerSpecial(LegacyParticles.WHITE_AFTER_IMAGE.get(), new LegacyWhiteAfterImageParticle.Provider());
  event.registerSpecial(LegacyParticles.RUINE_PLUNDER_SWORD.get(), new RuinePlunderSwordParticle.Provider());
  event.registerSpecial(LegacyParticles.FORCE_EDGE_TRAIL.get(), new com.voidjam.wmc.port.epicfight.client.forceedge.ForceEdgeTrailParticle.Provider());
  event.registerSpecial(LegacyParticles.SOLAR_BRASERO_HIT.get(), new SolarBraseroHitParticle.Provider());
  event.registerSpriteSet(LegacyParticles.SOLAR_BRASERO_FLASH.get(), SolarBraseroParticle.Provider::new);
  event.registerSpriteSet(LegacyParticles.SOLAR_CUT.get(), SolarCutParticle.Provider::new);
  event.registerSpriteSet(LegacyParticles.SOLAR_POLVORA.get(), SolarPolvoraParticle.Provider::new);
  event.registerSpecial(LegacyParticles.SOLAR_HIT.get(), new SolarHitParticle.Provider());
  event.registerSpecial(LegacyParticles.SOLAR_HIT_UP.get(), new SolarHitUpParticle.Provider());
  event.registerSpecial(LegacyParticles.SOLAR_POLVORA_HIT.get(), new SolarPolvoraHitParticle.Provider());
  event.registerSpriteSet(LegacyParticles.ENDERBLASTER_BULLET.get(), LegacyEnderBulletParticle.Provider::new);
  event.registerSpecial(LegacyParticles.ENDERBLASTER_BULLET_HIT.get(), new LegacyEnderBulletHitParticle.Provider());
 }
 @SubscribeEvent public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
  if (!ModList.get().isLoaded("epicfight")) return;
  event.registerEntityRenderer(LegacyEntities.LEGACY_ENDERBLAST.get(), LegacyEnderBlastRenderer::new);
 }
 @SubscribeEvent public static void itemRenderers(yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent.RegisterItemRenderer event) {
  event.addItemRenderer(new net.minecraft.resources.ResourceLocation("wmc","ebony_and_ivory"), EbonyIvoryRenderer::new);
 }
 private LegacyShootingClient() {}
}
