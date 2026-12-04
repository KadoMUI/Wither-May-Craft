package com.voidjam.wmc.port.finalboss;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;

public final class FinalBossEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "wmc");
    public static final RegistryObject<EntityType<FinalBossEntity>> ARIUS = boss("arius", .94F, 2.05F);
    public static final RegistryObject<EntityType<FinalBossEntity>> ARGOSAX = boss("argosax", FinalBossRules.ARGOSAX_WIDTH, FinalBossRules.ARGOSAX_HEIGHT);
    public static final RegistryObject<EntityType<FinalBossEntity>> MUNDUS = boss("mundus", FinalBossRules.MUNDUS_WIDTH, FinalBossRules.MUNDUS_HEIGHT);
    public static final RegistryObject<EntityType<ChaosFireball>> FIREBALL = ENTITIES.register("chaos_fireball",
        () -> EntityType.Builder.<ChaosFireball>of(ChaosFireball::new, MobCategory.MISC)
            .sized(.65F, .65F).clientTrackingRange(12).updateInterval(1).build("wmc:chaos_fireball"));

    private static RegistryObject<EntityType<FinalBossEntity>> boss(String name, float width, float height) {
        return ENTITIES.register(name, () -> EntityType.Builder.<FinalBossEntity>of(FinalBossEntity::new, MobCategory.MONSTER)
            .fireImmune().sized(width, height).clientTrackingRange(16).updateInterval(2).build("wmc:" + name));
    }

    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(ARIUS.get(), attributes(250).build());
        event.put(ARGOSAX.get(), attributes(1200).build());
        event.put(MUNDUS.get(), attributes(650).build());
    }

    private static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder attributes(int health) {
        return FinalBossEntity.attributes(health).add(EpicFightAttributes.IMPACT.get(), 4)
            .add(EpicFightAttributes.ARMOR_NEGATION.get(), .5).add(EpicFightAttributes.MAX_STRIKES.get(), 3);
    }

    public static void patches(EntityPatchRegistryEvent event) {
        for (var type : java.util.List.of(ARIUS.get(), ARGOSAX.get(), MUNDUS.get())) {
            Armatures.registerEntityTypeArmature(type, Armatures.BIPED);
            event.getTypeEntry().put(type, entity -> FinalBossPatch::new);
        }
    }

    private FinalBossEntities() {}
}
