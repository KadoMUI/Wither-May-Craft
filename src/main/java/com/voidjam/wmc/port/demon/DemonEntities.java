package com.voidjam.wmc.port.demon;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;

public final class DemonEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"wmc");
    public static final RegistryObject<EntityType<LesserDemonEntity>> EMPUSA=lesser("empusa",1.8F,1.8F);
    public static final RegistryObject<EntityType<LesserDemonEntity>> HELL_CAINA=lesser("hell_caina",1.3F,2.2F);
    public static final RegistryObject<EntityType<LesserDemonEntity>> STYGIAN=lesser("stygian",1.0F,2.3F);
    public static final RegistryObject<EntityType<ProtoAngeloEntity>> PROTO_ANGELO=ENTITIES.register("proto_angelo",
        () -> EntityType.Builder.<ProtoAngeloEntity>of(ProtoAngeloEntity::new,MobCategory.MONSTER)
            .fireImmune().sized(1.65F,2.8F).clientTrackingRange(10).updateInterval(2).build("wmc:proto_angelo"));

    private static RegistryObject<EntityType<LesserDemonEntity>> lesser(String id,float width,float height) {
        return ENTITIES.register(id,()->{
            var builder=EntityType.Builder.<LesserDemonEntity>of(LesserDemonEntity::new,MobCategory.MONSTER)
                .sized(width,height).clientTrackingRange(10).updateInterval(2);
            if (id.equals("stygian")) builder.fireImmune();
            return builder.build("wmc:"+id);
        });
    }

    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(EMPUSA.get(),LesserDemonEntity.attributes(24,4,.28).build());
        event.put(HELL_CAINA.get(),LesserDemonEntity.attributes(40,6,.27,48).build());
        event.put(STYGIAN.get(),LesserDemonEntity.attributes(50,7,.29).build());
        event.put(PROTO_ANGELO.get(),LesserDemonEntity.attributes(100,8,.28)
            .add(EpicFightAttributes.IMPACT.get(),2)
            .add(EpicFightAttributes.ARMOR_NEGATION.get(),0)
            .add(EpicFightAttributes.MAX_STRIKES.get(),1).build());
    }

    public static void patches(EntityPatchRegistryEvent event) {
        Armatures.registerEntityTypeArmature(PROTO_ANGELO.get(),Armatures.BIPED);
        event.getTypeEntry().put(PROTO_ANGELO.get(),entity->ProtoAngeloPatch::new);
    }

    private DemonEntities() {}
}
