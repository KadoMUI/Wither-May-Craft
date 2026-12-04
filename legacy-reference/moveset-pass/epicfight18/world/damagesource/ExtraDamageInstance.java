/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.TextComponent
 *  net.minecraft.network.chat.TranslatableComponent
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  yesman.epicfight.world.damagesource.ExtraDamageInstance$ExtraDamage
 */
package yesman.epicfight.world.damagesource;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;

public class ExtraDamageInstance {
    public static final ExtraDamage TARGET_LOST_HEALTH = new ExtraDamage((attacker, itemstack, target, baseDamage, params) -> (target.m_21233_() - target.m_21223_()) * params[0], (itemstack, tooltips, baseDamage, params) -> tooltips.m_7220_((Component)new TranslatableComponent("damage_source.epicfight.target_lost_health", new Object[]{new TextComponent(ItemStack.f_41584_.format(params[0] * 100.0f) + "%").m_130940_(ChatFormatting.RED)}).m_130940_(ChatFormatting.DARK_GRAY)));
    public static final ExtraDamage SWEEPING_EDGE_ENCHANTMENT = new ExtraDamage((attacker, itemstack, target, baseDamage, params) -> {
        int i = EnchantmentHelper.m_44843_((Enchantment)Enchantments.f_44983_, (ItemStack)itemstack);
        float modifier = i > 0 ? (float)i / ((float)i + 1.0f) : 0.0f;
        return baseDamage * modifier;
    }, (itemstack, tooltips, baseDamage, params) -> {
        int i = EnchantmentHelper.m_44843_((Enchantment)Enchantments.f_44983_, (ItemStack)itemstack);
        if (i > 0) {
            double modifier = (double)i / ((double)i + 1.0);
            double damage = baseDamage * modifier;
            tooltips.m_7220_((Component)new TranslatableComponent("damage_source.epicfight.sweeping_edge_enchant_level", new Object[]{new TextComponent(ItemStack.f_41584_.format(damage)).m_130940_(ChatFormatting.DARK_PURPLE), i}).m_130940_(ChatFormatting.DARK_GRAY));
        }
    });
    private ExtraDamage calculator;
    private float[] params;

    public ExtraDamageInstance(ExtraDamage calculator, float ... params) {
        this.calculator = calculator;
        this.params = params;
    }

    public float[] getParams() {
        return this.params;
    }

    public Object[] toTransableComponentParams() {
        Object[] params = new Object[this.params.length];
        for (int i = 0; i < params.length; ++i) {
            params[i] = new TextComponent(ItemStack.f_41584_.format(this.params[i] * 100.0f) + "%").m_130940_(ChatFormatting.RED);
        }
        return params;
    }

    public float get(LivingEntity attacker, ItemStack hurtItem, LivingEntity target, float baseDamage) {
        return this.calculator.extraDamage.getBonusDamage(attacker, hurtItem, target, baseDamage, this.params);
    }

    public void setTooltips(ItemStack itemstack, MutableComponent tooltip, double baseDamage) {
        this.calculator.tooltip.setTooltip(itemstack, tooltip, baseDamage, this.params);
    }
}
