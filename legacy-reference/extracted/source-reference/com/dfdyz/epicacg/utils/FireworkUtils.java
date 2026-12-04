/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 */
package com.dfdyz.epicacg.utils;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

public class FireworkUtils {
    public static final CompoundTag Explode = FireworkUtils.getFireworks(FireworkUtils.getFirework(true, true, (byte)1, new int[]{0xFF6969}, new int[]{62463}));
    public static final CompoundTag Red = FireworkUtils.getFireworks(FireworkUtils.getFirework(true, true, (byte)0, new int[]{0xFF6969}, new int[]{13865361}));
    public static final CompoundTag Green = FireworkUtils.getFireworks(FireworkUtils.getFirework(true, true, (byte)0, new int[]{65290}, new int[]{16741632}));
    public static final CompoundTag Yellow = FireworkUtils.getFireworks(FireworkUtils.getFirework(true, true, (byte)0, new int[]{62463}, new int[]{13865361}));
    public static final CompoundTag Blue = FireworkUtils.getFireworks(FireworkUtils.getFirework(true, true, (byte)0, new int[]{0xF7FF00}, new int[]{16741632}));
    public static final CompoundTag[] GS_Yoimiya_SA = new CompoundTag[]{Green, Red, Yellow, Blue, Green, Red, Yellow, Blue, Green, Red, Yellow, Blue};

    public static CompoundTag getFireworks(CompoundTag ... tags) {
        ListTag listTag = new ListTag();
        for (CompoundTag t : tags) {
            listTag.m_7614_(0, (Tag)t);
        }
        CompoundTag tag = new CompoundTag();
        tag.m_128365_("Explosions", (Tag)listTag);
        return tag;
    }

    public static CompoundTag getFirework(boolean trail, boolean flicker, byte type, int[] colors, int[] fadeColors) {
        CompoundTag tag = new CompoundTag();
        tag.m_128379_("Trail", trail);
        tag.m_128379_("Flicker", flicker);
        tag.m_128344_("Type", type);
        tag.m_128385_("Colors", colors);
        tag.m_128385_("FadeColors", fadeColors);
        return tag;
    }
}

