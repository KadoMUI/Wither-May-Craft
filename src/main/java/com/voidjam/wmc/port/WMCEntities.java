package com.voidjam.wmc.port;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class WMCEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "wmc");
    public static final RegistryObject<EntityType<RocketEntity>> ROCKET = ENTITIES.register("rocket", () ->
        EntityType.Builder.<RocketEntity>of(RocketEntity::new, MobCategory.MISC).sized(0.25F, 0.25F)
            .clientTrackingRange(8).updateInterval(1).build("wmc:rocket"));

    private WMCEntities() {}
}
