package com.voidjam.wmc.port.mephisto;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class MephistoEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"wmc");
    public static final RegistryObject<EntityType<MephistoEntity>> MEPHISTO = ENTITIES.register("mephisto",
        () -> EntityType.Builder.<MephistoEntity>of(MephistoEntity::new,MobCategory.MONSTER)
            .sized(1.5F,2F).clientTrackingRange(10).updateInterval(2).build("wmc:mephisto"));

    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(MEPHISTO.get(),MephistoEntity.attributes().build());
    }

    private MephistoEntities() {}
}
