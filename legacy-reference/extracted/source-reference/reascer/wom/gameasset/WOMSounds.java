/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package reascer.wom.gameasset;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class WOMSounds {
    public static final SoundEvent ENDERBLASTER_RELOAD = WOMSounds.registerSound("sfx.enderblaster_reload");
    public static final SoundEvent ANTITHEUS_BLACKKHOLE = WOMSounds.registerSound("sfx.antitheus_blackhole");
    public static final SoundEvent ANTITHEUS_BLACKKHOLE_CHARGEUP = WOMSounds.registerSound("sfx.antitheus_blackhole_chargeup");
    public static final SoundEvent SOLAR_HIT = WOMSounds.registerSound("sfx.solar_hit");

    private static SoundEvent registerSound(String name) {
        ResourceLocation res = new ResourceLocation("wom", name);
        SoundEvent soundEvent = (SoundEvent)new SoundEvent(res).setRegistryName(name);
        return soundEvent;
    }

    public static void registerSoundRegistry(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new SoundEvent[]{ENDERBLASTER_RELOAD, ANTITHEUS_BLACKKHOLE, ANTITHEUS_BLACKKHOLE_CHARGEUP, SOLAR_HIT});
    }
}

