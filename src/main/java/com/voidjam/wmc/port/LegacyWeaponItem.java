package com.voidjam.wmc.port;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

public class LegacyWeaponItem extends SwordItem {
    private final String id;

    public LegacyWeaponItem(String id, int durability, float damage, int bonus, float speed, boolean fireproof) {
        super(new Tier() {
            public int getUses() { return durability; }
            public float getSpeed() { return 4F; }
            public float getAttackDamageBonus() { return damage; }
            public int getLevel() { return 1; }
            public int getEnchantmentValue() { return 2; }
            public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
        }, bonus, speed, properties(fireproof));
        this.id = id;
    }

    private static Item.Properties properties(boolean fireproof) {
        Item.Properties properties = new Item.Properties();
        return fireproof ? properties.fireResistant() : properties;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("item.wmc." + id + ".tooltip"));
        if (!(this instanceof FirearmItem) && !java.util.Set.of("rebellion", "forceedge", "sparda", "redqueen", "devil_sword_dante").contains(id)) tooltip.add(Component.translatable("item.wmc.pending_combat"));
    }
}
