package com.voidjam.wmc.port.dante;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;
public final class DanteEntities {
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"wmc");
 public static final RegistryObject<EntityType<DanteEntity>> DANTE=ENTITIES.register("dante",()->EntityType.Builder.<DanteEntity>of(DanteEntity::new,MobCategory.MONSTER)
  .fireImmune().sized(.6F,1.8F).clientTrackingRange(16).updateInterval(3).build("wmc:dante"));
 public static void attributes(EntityAttributeCreationEvent event){event.put(DANTE.get(),DanteEntity.attributes()
  .add(EpicFightAttributes.IMPACT.get(),4).add(EpicFightAttributes.ARMOR_NEGATION.get(),.5).add(EpicFightAttributes.MAX_STRIKES.get(),3).build());}
 public static void patches(EntityPatchRegistryEvent event){Armatures.registerEntityTypeArmature(DANTE.get(),Armatures.BIPED);event.getTypeEntry().put(DANTE.get(),entity->DantePatch::new);}
 private DanteEntities(){}
}
