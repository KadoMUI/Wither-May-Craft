package com.voidjam.wmc.port.deviltrigger;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

/** World-wide gauge capacity, persisted with the overworld's saved data. */
public final class DevilTriggerSettings extends SavedData {
    private int capacity = (int) DevilTriggerMeter.CAPACITY;

    public static DevilTriggerSettings get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
            DevilTriggerSettings::load, DevilTriggerSettings::new, "occ_devil_trigger_settings");
    }
    private static DevilTriggerSettings load(CompoundTag tag) {
        var settings = new DevilTriggerSettings();
        if (tag.contains("capacity")) settings.capacity = DevilTriggerMeter.clampCapacity(tag.getInt("capacity"));
        return settings;
    }
    public int capacity() { return capacity; }
    public void capacity(int points) {
        capacity = DevilTriggerMeter.clampCapacity(points);
        setDirty();
    }
    @Override public CompoundTag save(CompoundTag tag) {
        tag.putInt("capacity", capacity);
        return tag;
    }
}
