package com.voidjam.wmc.port.epicfight;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import yesman.epicfight.particle.HitParticleType;
public final class LegacyParticles {
 public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, "wmc");
 public static final RegistryObject<SimpleParticleType> ENDERBLASTER_BULLET = PARTICLES.register("legacy_enderblaster_bullet", () -> new SimpleParticleType(true));
 public static final RegistryObject<HitParticleType> ENDERBLASTER_BULLET_HIT = PARTICLES.register("legacy_enderblaster_bullet_hit", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, HitParticleType.ZERO));
 public static final RegistryObject<HitParticleType> SOLAR_BRASERO_HIT = PARTICLES.register("solar_brasero_hit", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, HitParticleType.ZERO));
 public static final RegistryObject<SimpleParticleType> SOLAR_CUT = PARTICLES.register("solar_cut", () -> new SimpleParticleType(true));
 public static final RegistryObject<HitParticleType> SOLAR_HIT = PARTICLES.register("solar_hit", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, HitParticleType.ZERO));
 public static final RegistryObject<HitParticleType> SOLAR_HIT_UP = PARTICLES.register("solar_hit_up", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, HitParticleType.ZERO));
 public static final RegistryObject<SimpleParticleType> SOLAR_POLVORA = PARTICLES.register("solar_polvora", () -> new SimpleParticleType(true));
 public static final RegistryObject<HitParticleType> SOLAR_POLVORA_HIT = PARTICLES.register("solar_polvora_hit", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, HitParticleType.ZERO));
 public static final RegistryObject<SimpleParticleType> SOLAR_BRASERO_FLASH = PARTICLES.register("solar_brasero_flash", () -> new SimpleParticleType(true));
 public static final RegistryObject<SimpleParticleType> FORCE_EDGE_TRAIL = PARTICLES.register("forceedge_aaa_trail", () -> new SimpleParticleType(true));
 public static final RegistryObject<HitParticleType> RUINE_PLUNDER_SWORD = PARTICLES.register("ruine_plunder_sword", () -> new HitParticleType(true, HitParticleType.CENTER_OF_TARGET, HitParticleType.ZERO));
 public static final RegistryObject<SimpleParticleType> WHITE_AFTER_IMAGE = PARTICLES.register("legacy_white_afterimage", () -> new SimpleParticleType(true));
 public static final RegistryObject<SimpleParticleType> OVERBLOOD_CUT = PARTICLES.register("overblood_cut", () -> new SimpleParticleType(true));
 public static final RegistryObject<HitParticleType> OVERBLOOD_HIT = PARTICLES.register("overblood_hit", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, HitParticleType.ZERO));
 public static final RegistryObject<SimpleParticleType> WOM_GROUND_SLAM = PARTICLES.register("legacy_ground_slam", () -> new SimpleParticleType(true));
 private LegacyParticles() {}
}
