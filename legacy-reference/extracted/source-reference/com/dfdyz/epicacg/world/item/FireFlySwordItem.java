/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.Tier
 *  net.minecraftforge.client.IItemRenderProperties
 */
package com.dfdyz.epicacg.world.item;

import com.dfdyz.epicacg.client.render.item.ItemRenderProperties;
import com.dfdyz.epicacg.world.item.SpecialWeaponItem;
import java.util.function.Consumer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraftforge.client.IItemRenderProperties;

public class FireFlySwordItem
extends SpecialWeaponItem {
    public FireFlySwordItem(Item.Properties builder, Tier tier, int EnchantmentValue) {
        super(builder, tier, EnchantmentValue);
    }

    public void initializeClient(Consumer<IItemRenderProperties> consumer) {
        consumer.accept(ItemRenderProperties.firefly_sword());
    }
}

