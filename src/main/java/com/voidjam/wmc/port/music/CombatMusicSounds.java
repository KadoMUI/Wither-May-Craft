package com.voidjam.wmc.port.music;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class CombatMusicSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "wmc");
    private static final Map<String, RegistryObject<SoundEvent>> TRACKS = new LinkedHashMap<>();
    static {
        for (String name : new String[]{"taste_the_blood_evolved", "taste_the_blood", "subhuman",
                "crimson_cloud", "devil_trigger", "bury_the_light"}) {
            TRACKS.put(name, SOUNDS.register("music." + name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "music." + name))));
        }
    }
    public static SoundEvent track(String name) { return TRACKS.get(name).get(); }
    private CombatMusicSounds() {}
}
