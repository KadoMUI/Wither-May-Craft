/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package reascer.wom.world.entity.projectile;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import reascer.wom.world.entity.projectile.AntitheusDarkness;
import reascer.wom.world.entity.projectile.EnderBullet;

public class WOMEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ENTITIES, (String)"wom");
    public static final RegistryObject<EntityType<EnderBullet>> ENDERBLAST = ENTITIES.register("enderblast", () -> EntityType.Builder.m_20704_(EnderBullet::new, (MobCategory)MobCategory.MISC).m_20699_(1.0f, 1.0f).m_20702_(12).m_20717_(20).m_20712_("enderblast"));
    public static final RegistryObject<EntityType<AntitheusDarkness>> ANTITHEUS_DARKNESS = ENTITIES.register("antitheus_darkness", () -> EntityType.Builder.m_20704_(AntitheusDarkness::new, (MobCategory)MobCategory.MISC).m_20699_(1.0f, 1.0f).m_20702_(12).m_20717_(20).m_20712_("antitheus_darkness"));
}

