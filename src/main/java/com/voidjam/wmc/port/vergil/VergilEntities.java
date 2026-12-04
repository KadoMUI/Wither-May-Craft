package com.voidjam.wmc.port.vergil;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;

public final class VergilEntities {
    // Supplied mesh: top 2.172723, maximum horizontal radius 0.474840.
    // Round outward to centimetres; the square AABB must fit every model yaw.
    public static final float HITBOX_WIDTH = .95F;
    public static final float HITBOX_HEIGHT = 2.18F;
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "wmc");
    public static final RegistryObject<EntityType<VergilEntity>> VERGIL = ENTITIES.register("vergil", () ->
        EntityType.Builder.<VergilEntity>of(VergilEntity::new, MobCategory.MONSTER).fireImmune().sized(HITBOX_WIDTH, HITBOX_HEIGHT).clientTrackingRange(16).updateInterval(3).build("wmc:vergil"));
    public static final RegistryObject<EntityType<VergilDoppelgangerEntity>> DOPPELGANGER = ENTITIES.register("vergil_doppelganger", () ->
        EntityType.Builder.<VergilDoppelgangerEntity>of(VergilDoppelgangerEntity::new, MobCategory.MONSTER).fireImmune().sized(HITBOX_WIDTH, HITBOX_HEIGHT).clientTrackingRange(16).updateInterval(3).build("wmc:vergil_doppelganger"));
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(VERGIL.get(), VergilEntity.attributes().add(EpicFightAttributes.IMPACT.get(), 4)
            .add(EpicFightAttributes.ARMOR_NEGATION.get(), .5).add(EpicFightAttributes.MAX_STRIKES.get(), 3).build());
        event.put(DOPPELGANGER.get(), VergilEntity.attributes().add(EpicFightAttributes.IMPACT.get(), 4)
            .add(EpicFightAttributes.ARMOR_NEGATION.get(), .5).add(EpicFightAttributes.MAX_STRIKES.get(), 3).build());
    }
    public static void patches(EntityPatchRegistryEvent event) {
        Armatures.registerEntityTypeArmature(VERGIL.get(), Armatures.BIPED);
        Armatures.registerEntityTypeArmature(DOPPELGANGER.get(), Armatures.BIPED);
        event.getTypeEntry().put(VERGIL.get(), entity -> VergilPatch::new);
        event.getTypeEntry().put(DOPPELGANGER.get(), entity -> VergilPatch::new);
    }
    private VergilEntities() {}
}
