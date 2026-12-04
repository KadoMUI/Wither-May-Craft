/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.TextComponent
 *  net.minecraft.network.chat.TranslatableComponent
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  yesman.epicfight.world.damagesource.ExtraDamageInstance
 *  yesman.epicfight.world.damagesource.ExtraDamageInstance$ExtraDamage
 */
package reascer.wom.world.damagesources;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;

public class WOMExtraDamageInstance
extends ExtraDamageInstance {
    public static final ExtraDamageInstance.ExtraDamage WOM_TARGET_MAX_HEALTH = new ExtraDamageInstance.ExtraDamage((attacker, itemstack, target, baseDamage, params) -> target.m_21233_() * params[0], (itemstack, tooltips, baseDamage, params) -> tooltips.m_7220_((Component)new TranslatableComponent("damage.wom.target_max_health", new Object[]{new TextComponent(ItemStack.f_41584_.format(params[0] * 100.0f) + "%").m_130940_(ChatFormatting.RED)}).m_130940_(ChatFormatting.DARK_GRAY)));
    public static final ExtraDamageInstance.ExtraDamage WOM_TARGET_CURRENT_HEALTH = new ExtraDamageInstance.ExtraDamage((attacker, itemstack, target, baseDamage, params) -> target.m_21223_() * params[0], (itemstack, tooltips, baseDamage, params) -> tooltips.m_7220_((Component)new TranslatableComponent("damage.wom.target_current_health", new Object[]{new TextComponent(ItemStack.f_41584_.format(params[0] * 100.0f) + "%").m_130940_(ChatFormatting.RED)}).m_130940_(ChatFormatting.DARK_GRAY)));
    public static final ExtraDamageInstance.ExtraDamage WOM_SWEEPING_EDGE_ENCHANTMENT = new ExtraDamageInstance.ExtraDamage((attacker, itemstack, target, baseDamage, params) -> {
        int i = EnchantmentHelper.m_44843_((Enchantment)Enchantments.f_44983_, (ItemStack)itemstack);
        float modifier = i > 0 ? (float)i / ((float)i + 1.0f) : 0.0f;
        return baseDamage * modifier * params[0];
    }, (itemstack, tooltips, baseDamage, params) -> {
        int i = EnchantmentHelper.m_44843_((Enchantment)Enchantments.f_44983_, (ItemStack)itemstack);
        if (i > 0) {
            double modifier = (double)i / ((double)i + 1.0);
            double damage = baseDamage * modifier * (double)params[0];
            tooltips.m_7220_((Component)new TranslatableComponent("damage.wom.sweeping_edge_enchant", new Object[]{new TextComponent(ItemStack.f_41584_.format(damage)).m_130940_(ChatFormatting.DARK_PURPLE), i}).m_130940_(ChatFormatting.DARK_GRAY));
        }
    });

    public WOMExtraDamageInstance(ExtraDamageInstance.ExtraDamage calculator, float[] params) {
        super(calculator, params);
    }
}

