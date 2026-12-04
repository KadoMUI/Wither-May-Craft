package com.voidjam.wmc.port.epicfight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.*;
/** Original EF18 ground slam audio, renamed by modern EF. */
public final class LegacySwordSounds {
 public static final DeferredRegister<SoundEvent> SOUNDS=DeferredRegister.create(ForgeRegistries.SOUND_EVENTS,"wmc");
 public static final RegistryObject<SoundEvent> GROUND_SLAM=SOUNDS.register("legacy_ground_slam",()->SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc","legacy_ground_slam")));
 public static final RegistryObject<SoundEvent> SOLAR_HIT=SOUNDS.register("legacy_solar_hit",()->SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc","legacy_solar_hit")));
}
