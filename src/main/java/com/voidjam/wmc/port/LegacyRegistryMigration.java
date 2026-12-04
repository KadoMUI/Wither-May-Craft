package com.voidjam.wmc.port;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.MissingMappingsEvent;

/** Preserve saved Forge registry entries from the former Obsidian Can Cry namespace. */
@Mod.EventBusSubscriber(modid=WMCContentPort.MOD_ID)
public final class LegacyRegistryMigration {
    private static final String OLD_NAMESPACE = "occ";

    @SubscribeEvent
    public static void onMissingMappings(MissingMappingsEvent event) {
        remap(event, event.getRegistry());
    }

    private static <T> void remap(MissingMappingsEvent event, IForgeRegistry<T> registry) {
        for (var mapping : event.getMappings(registry.getRegistryKey(), OLD_NAMESPACE)) {
            ResourceLocation replacement = new ResourceLocation(WMCContentPort.MOD_ID, mapping.getKey().getPath());
            if (registry.containsKey(replacement)) {
                T target = registry.getValue(replacement);
                if (target != null) mapping.remap(target);
            }
        }
    }

    private LegacyRegistryMigration() {}
}
