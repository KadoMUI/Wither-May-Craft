package com.voidjam.wmc.port.vergil;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.*;

public final class VergilSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "wmc");
    public static final RegistryObject<SoundEvent> VERGIL_1 = SOUNDS.register("vergil_1", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_1")));
    public static final RegistryObject<SoundEvent> VERGIL_2 = SOUNDS.register("vergil_2", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_2")));
    public static final RegistryObject<SoundEvent> VERGIL_RAPID = SOUNDS.register("vergil_rapid", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_rapid")));
    public static final RegistryObject<SoundEvent> VERGIL_BREAKER = SOUNDS.register("vergil_breaker", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_breaker")));
    public static final RegistryObject<SoundEvent> VERGIL_STINGER = SOUNDS.register("vergil_stinger", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_stinger")));
    public static final RegistryObject<SoundEvent> VERGIL_FINISH = SOUNDS.register("vergil_finish", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_finish")));
    public static final RegistryObject<SoundEvent> VERGIL_TAUNT = SOUNDS.register("vergil_taunt", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_taunt")));
    public static final RegistryObject<SoundEvent> CUTSFX = SOUNDS.register("cutsfx", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "cutsfx")));
    public static final RegistryObject<SoundEvent> VERGIL_DEATH = SOUNDS.register("vergil_death", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_death")));
    public static final RegistryObject<SoundEvent> VERGIL_HURT1 = SOUNDS.register("vergil_hurt1", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_hurt1")));
    public static final RegistryObject<SoundEvent> VERGIL_HURT2 = SOUNDS.register("vergil_hurt2", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_hurt2")));
    public static final RegistryObject<SoundEvent> VERGIL_HURT3 = SOUNDS.register("vergil_hurt3", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_hurt3")));
    public static final RegistryObject<SoundEvent> VERGIL_HURT4 = SOUNDS.register("vergil_hurt4", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_hurt4")));
    public static final RegistryObject<SoundEvent> VERGIL_CUT2 = SOUNDS.register("vergil_cut2", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_cut2")));
    public static final RegistryObject<SoundEvent> VERGIL_CUT3 = SOUNDS.register("vergil_cut3", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_cut3")));
    public static final RegistryObject<SoundEvent> VERGIL_CUT1 = SOUNDS.register("vergil_cut1", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergil_cut1")));
    public static final RegistryObject<SoundEvent> VERGILTHEME = SOUNDS.register("vergiltheme", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("wmc", "vergiltheme")));
    private VergilSounds() {}
}
