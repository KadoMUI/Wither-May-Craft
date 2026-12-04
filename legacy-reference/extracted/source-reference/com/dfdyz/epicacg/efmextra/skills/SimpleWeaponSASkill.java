/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.TextComponent
 *  net.minecraft.network.chat.TranslatableComponent
 *  net.minecraft.world.item.ItemStack
 *  yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill
 *  yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill$Builder
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.item.CapabilityItem
 */
package com.dfdyz.epicacg.efmextra.skills;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.item.ItemStack;
import yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;

public class SimpleWeaponSASkill
extends SimpleWeaponInnateSkill {
    public SimpleWeaponSASkill(SimpleWeaponInnateSkill.Builder builder) {
        super(builder);
    }

    public List<Component> getTooltipOnItem(ItemStack itemStack, CapabilityItem cap, PlayerPatch<?> playerCap) {
        ArrayList list = Lists.newArrayList();
        String traslatableText = this.getTranslationKey();
        list.add(new TranslatableComponent(traslatableText).m_130940_(ChatFormatting.WHITE).m_7220_((Component)new TextComponent(String.format("[%.0f]", Float.valueOf(this.consumption))).m_130940_(ChatFormatting.AQUA)));
        list.add(new TranslatableComponent(traslatableText + ".tooltip").m_130940_(ChatFormatting.DARK_GRAY));
        return list;
    }
}

