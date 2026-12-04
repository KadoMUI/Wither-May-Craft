package com.voidjam.wmc.port.lady;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.forgeevent.EntityPatchRegistryEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;
public final class LadyEntities {
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"wmc");
 public static final RegistryObject<EntityType<LadyEntity>> LADY=ENTITIES.register("lady",()->EntityType.Builder.<LadyEntity>of(LadyEntity::new,MobCategory.MONSTER)
  .fireImmune().sized(0.76F,1.94F).clientTrackingRange(16).updateInterval(3).build("wmc:lady"));
 public static void attributes(EntityAttributeCreationEvent event){event.put(LADY.get(),LadyEntity.attributes()
  .add(EpicFightAttributes.IMPACT.get(),4).add(EpicFightAttributes.ARMOR_NEGATION.get(),.5).add(EpicFightAttributes.MAX_STRIKES.get(),3).build());}
 public static void patches(EntityPatchRegistryEvent event){Armatures.registerEntityTypeArmature(LADY.get(),Armatures.BIPED);event.getTypeEntry().put(LADY.get(),entity->LadyPatch::new);}
 private LadyEntities(){}
}
