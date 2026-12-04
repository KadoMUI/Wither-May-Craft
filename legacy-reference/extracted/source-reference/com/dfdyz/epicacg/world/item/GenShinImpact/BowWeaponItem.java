/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.NonNullList
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 */
package com.dfdyz.epicacg.world.item.GenShinImpact;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

public class BowWeaponItem
extends BowItem {
    public BowWeaponItem(Item.Properties properties) {
        super(properties);
    }

    public int m_6615_() {
        return 25;
    }

    public void m_6787_(CreativeModeTab tab, NonNullList<ItemStack> stacks) {
        if (this.m_41389_(tab)) {
            ItemStack stack = new ItemStack((ItemLike)this);
            this.InitItemStack(stack);
            stacks.add((Object)stack);
        }
    }

    private void InitItemStack(ItemStack itemStack) {
        itemStack.m_41663_(Enchantments.f_44952_, 1);
    }

    public void m_7836_(ItemStack itemStack, Level level, Player player) {
        super.m_7836_(itemStack, level, player);
        this.InitItemStack(itemStack);
    }
}

