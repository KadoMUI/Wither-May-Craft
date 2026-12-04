/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.ParticleEngine
 *  net.minecraft.client.particle.ParticleProvider
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.ParticleFactoryRegisterEvent
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 *  yesman.epicfight.particle.HitParticleType
 */
package com.dfdyz.epicacg.registry;

import com.dfdyz.epicacg.client.particle.BloomTrailParticle;
import com.dfdyz.epicacg.client.particle.DMC.JudgementCutParticle;
import com.dfdyz.epicacg.client.particle.EntityAfterImgParticleEx;
import com.dfdyz.epicacg.client.particle.GenshinImpact.GenShinBowLandingParticle;
import com.dfdyz.epicacg.client.particle.GenshinImpact.GenShinBowLandingParticle2;
import com.dfdyz.epicacg.client.particle.GenshinImpact.GenShinBowLandingParticle3;
import com.dfdyz.epicacg.client.particle.GenshinImpact.GenShinBowShootParticle;
import com.dfdyz.epicacg.client.particle.GenshinImpact.YoimiyaSA.GsYoimiyaFirework;
import com.dfdyz.epicacg.client.particle.MyTextureSheetParticle;
import com.dfdyz.epicacg.client.particle.SAO.KiritoWingParticle;
import com.dfdyz.epicacg.client.particle.SAO.PhotonTrailingParticle;
import com.dfdyz.epicacg.client.particle.SAO.SAODeathParticle;
import com.dfdyz.epicacg.client.particle.SAO.SAODeathParticleInternal;
import com.dfdyz.epicacg.client.particle.SAO.SparksSplashHitParticle;
import com.dfdyz.epicacg.client.particle.SAO.SparksSplashParticle;
import com.dfdyz.epicacg.client.particle.SAO.StarFlashParticle;
import com.dfdyz.epicacg.utils.MyHitParticleType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ParticleFactoryRegisterEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import yesman.epicfight.particle.HitParticleType;

public class Particles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create((IForgeRegistry)ForgeRegistries.PARTICLE_TYPES, (String)"epicacg");
    public static final RegistryObject<SimpleParticleType> SAO_DEATH = PARTICLES.register("sao_death", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> SAO_DEATH_I = PARTICLES.register("sao_death_i", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GENSHIN_BOW = PARTICLES.register("genshin_bow", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GENSHIN_BOW_LANDING = PARTICLES.register("genshin_bow_landing", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GENSHIN_BOW_LANDING2 = PARTICLES.register("genshin_bow_landing2", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GENSHIN_BOW_LANDING3 = PARTICLES.register("genshin_bow_landing3", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GS_YOIMIYA_SA = PARTICLES.register("gs_yoimiya_sa", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> BLOOM_TRAIL = PARTICLES.register("bloom_trail", () -> new SimpleParticleType(true));
    public static final RegistryObject<HitParticleType> BLOOD_THIRSTY = PARTICLES.register("bloodthirsty_hit", () -> new HitParticleType(true, HitParticleType.CENTER_OF_TARGET, HitParticleType.ZERO));
    public static final RegistryObject<HitParticleType> BLACK_KNIGHT = PARTICLES.register("blackknight_hit", () -> new HitParticleType(true, HitParticleType.CENTER_OF_TARGET, HitParticleType.ZERO));
    public static final RegistryObject<SimpleParticleType> SPARKS_SPLASH = PARTICLES.register("sparks_splash", () -> new SimpleParticleType(true));
    public static final RegistryObject<HitParticleType> SPARKS_SPLASH_HIT = PARTICLES.register("sparks_splash_hit", () -> new HitParticleType(true, HitParticleType.RANDOM_WITHIN_BOUNDING_BOX, MyHitParticleType.Atker2Tar));
    public static final RegistryObject<SimpleParticleType> ENTITY_AFTER_IMG_EX = PARTICLES.register("after_image_ex", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> ALO_WING = PARTICLES.register("alo_wing", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> STAR_FLASH = PARTICLES.register("star_flash", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> PHOTON_TRAIL = PARTICLES.register("photon_trail", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> DMC_JC_BLADE_TRAIL = PARTICLES.register("dmc_jc_blade_trail", () -> new SimpleParticleType(true));

    @OnlyIn(value=Dist.CLIENT)
    public static void registryParticles(ParticleFactoryRegisterEvent event) {
        ParticleEngine PE = Minecraft.m_91087_().f_91061_;
        PE.m_107378_((ParticleType)SAO_DEATH.get(), SAODeathParticle.Provider::new);
        PE.m_107378_((ParticleType)SAO_DEATH_I.get(), SAODeathParticleInternal.Provider::new);
        PE.m_107378_((ParticleType)GENSHIN_BOW.get(), GenShinBowShootParticle.Provider::new);
        PE.m_107378_((ParticleType)GENSHIN_BOW_LANDING.get(), GenShinBowLandingParticle.Provider::new);
        PE.m_107378_((ParticleType)GENSHIN_BOW_LANDING2.get(), GenShinBowLandingParticle2.Provider::new);
        PE.m_107378_((ParticleType)GENSHIN_BOW_LANDING3.get(), GenShinBowLandingParticle3.Provider::new);
        PE.m_107378_((ParticleType)BLOOM_TRAIL.get(), BloomTrailParticle.Provider::new);
        PE.m_107378_((ParticleType)GS_YOIMIYA_SA.get(), GsYoimiyaFirework.Provider::new);
        PE.m_107381_((ParticleType)BLACK_KNIGHT.get(), (ParticleProvider)new MyTextureSheetParticle.BlackKnightProvider());
        PE.m_107381_((ParticleType)BLOOD_THIRSTY.get(), (ParticleProvider)new MyTextureSheetParticle.BloodThirstyProvider());
        PE.m_107378_((ParticleType)SPARKS_SPLASH.get(), SparksSplashParticle.Provider::new);
        PE.m_107378_((ParticleType)SPARKS_SPLASH_HIT.get(), SparksSplashHitParticle.Provider::new);
        PE.m_107378_((ParticleType)ENTITY_AFTER_IMG_EX.get(), EntityAfterImgParticleEx.Provider::new);
        PE.m_107378_((ParticleType)ALO_WING.get(), KiritoWingParticle.Provider::new);
        PE.m_107378_((ParticleType)STAR_FLASH.get(), StarFlashParticle.Provider::new);
        PE.m_107378_((ParticleType)PHOTON_TRAIL.get(), PhotonTrailingParticle.Provider::new);
        PE.m_107378_((ParticleType)DMC_JC_BLADE_TRAIL.get(), JudgementCutParticle.Provider::new);
    }
}

