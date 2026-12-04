package com.voidjam.wmc.port.nero;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;
public final class NeroEntities {
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"wmc");
 public static final RegistryObject<EntityType<NeroEntity>> NERO=ENTITIES.register("nero",()->EntityType.Builder.<NeroEntity>of(NeroEntity::new,MobCategory.MONSTER)
  .fireImmune().sized(.95F,2.04F).clientTrackingRange(16).updateInterval(3).build("wmc:nero"));
 public static void attributes(EntityAttributeCreationEvent event){event.put(NERO.get(),NeroEntity.attributes()
  .add(EpicFightAttributes.IMPACT.get(),4).add(EpicFightAttributes.ARMOR_NEGATION.get(),.5).add(EpicFightAttributes.MAX_STRIKES.get(),3).build());}
 public static void patches(EntityPatchRegistryEvent event){Armatures.registerEntityTypeArmature(NERO.get(),Armatures.BIPED);event.getTypeEntry().put(NERO.get(),entity->NeroPatch::new);}
 private NeroEntities(){}
}
