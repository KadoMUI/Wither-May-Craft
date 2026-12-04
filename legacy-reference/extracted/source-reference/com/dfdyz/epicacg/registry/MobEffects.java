/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectCategory
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package com.dfdyz.epicacg.registry;

import com.dfdyz.epicacg.world.mobeffects.NoGravity;
import com.dfdyz.epicacg.world.mobeffects.StopEffect;
import com.dfdyz.epicacg.world.mobeffects.WoundEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class MobEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create((IForgeRegistry)ForgeRegistries.MOB_EFFECTS, (String)"epicacg");
    public static final RegistryObject<MobEffect> WOUND = EFFECTS.register("wound", () -> new WoundEffect(MobEffectCategory.BENEFICIAL, 16735744));
    public static final RegistryObject<MobEffect> STOP = EFFECTS.register("stop", () -> new StopEffect(MobEffectCategory.BENEFICIAL, 16735744));
    public static final RegistryObject<MobEffect> NO_GRAVITY = EFFECTS.register("no_gravity", () -> new NoGravity(MobEffectCategory.BENEFICIAL, 16735744));
}

