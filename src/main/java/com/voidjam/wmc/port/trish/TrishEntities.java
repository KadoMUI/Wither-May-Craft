package com.voidjam.wmc.port.trish;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;
public final class TrishEntities {
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"wmc");
 public static final RegistryObject<EntityType<TrishEntity>> TRISH=ENTITIES.register("trish",()->EntityType.Builder.<TrishEntity>of(TrishEntity::new,MobCategory.MONSTER)
  .fireImmune().sized(0.73F,1.94F).clientTrackingRange(16).updateInterval(3).build("wmc:trish"));
 public static void attributes(EntityAttributeCreationEvent event){event.put(TRISH.get(),TrishEntity.attributes()
  .add(EpicFightAttributes.IMPACT.get(),4).add(EpicFightAttributes.ARMOR_NEGATION.get(),.5).add(EpicFightAttributes.MAX_STRIKES.get(),3).build());}
 public static void patches(EntityPatchRegistryEvent event){Armatures.registerEntityTypeArmature(TRISH.get(),Armatures.BIPED);event.getTypeEntry().put(TRISH.get(),entity->TrishPatch::new);}
 private TrishEntities(){}
}
