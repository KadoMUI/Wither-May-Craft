package com.voidjam.wmc.port.epicfight;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public final class LegacyEntities {
 public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "wmc");
 public static final RegistryObject<EntityType<LegacyEnderBullet>> LEGACY_ENDERBLAST = ENTITIES.register("legacy_enderblast", () -> EntityType.Builder.<LegacyEnderBullet>of(LegacyEnderBullet::new, MobCategory.MISC).sized(1.0f, 1.0f).clientTrackingRange(12).updateInterval(20).build("wmc:legacy_enderblast"));
 private LegacyEntities() {}
}
