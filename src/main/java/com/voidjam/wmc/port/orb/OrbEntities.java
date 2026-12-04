package com.voidjam.wmc.port.orb;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class OrbEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "wmc");
    public static final Map<OrbKind, RegistryObject<EntityType<OrbEntity>>> TYPES = new EnumMap<>(OrbKind.class);
    static {
        for (OrbKind kind : OrbKind.values()) {
            TYPES.put(kind, ENTITIES.register(kind.id(), () -> EntityType.Builder
                .<OrbEntity>of((type, level) -> new OrbEntity(type, level, kind), MobCategory.MISC)
                .sized(.25F, .25F).fireImmune().clientTrackingRange(8).updateInterval(2)
                .build("wmc:" + kind.id())));
        }
    }
    private OrbEntities() {}
}
