/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Tier
 *  yesman.epicfight.world.item.WeaponItem
 */
package com.dfdyz.epicacg.world.item;

import java.util.function.Consumer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import yesman.epicfight.world.item.WeaponItem;

public class SpecialWeaponItem
extends WeaponItem {
    protected final int EnchantmentValue;

    public SpecialWeaponItem(Item.Properties builder, Tier tier, int EnchantmentValue) {
        super(tier, 0, 0.0f, builder);
        this.EnchantmentValue = EnchantmentValue;
    }

    public int m_6473_() {
        return this.EnchantmentValue;
    }

    public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, T entity, Consumer<T> onBroken) {
        return 0;
    }

    public boolean m_41465_() {
        return false;
    }
}

