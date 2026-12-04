package com.voidjam.wmc.port.dante;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class DanteSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS=DeferredRegister.create(ForgeRegistries.SOUND_EVENTS,"wmc");
    public static final RegistryObject<SoundEvent> JACKPOT=voice("jackpot");

    public static final RegistryObject<SoundEvent> ROYAL_GUARD=voice("royal_guard");
    public static final RegistryObject<SoundEvent> COME_AND_GET_ME=voice("come_and_get_me");

    private static RegistryObject<SoundEvent> voice(String cue) {
        String id="dante.voice."+cue;
        return SOUNDS.register(id,()->SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc",id)));
    }
    private DanteSounds(){}
}
