/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.Tier
 *  yesman.epicfight.world.item.WeaponItem
 */
package com.dfdyz.epicacg.world.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import yesman.epicfight.world.item.WeaponItem;

public class SimpleWeaponItem
extends WeaponItem {
    protected final int EnchantmentValue;

    public SimpleWeaponItem(Item.Properties builder, Tier tier, int EnchantmentValue) {
        super(tier, 0, 0.0f, builder);
        this.EnchantmentValue = EnchantmentValue;
    }

    public int m_6473_() {
        return this.EnchantmentValue;
    }
}

