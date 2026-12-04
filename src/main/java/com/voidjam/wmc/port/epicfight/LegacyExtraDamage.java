package com.voidjam.wmc.port.epicfight;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;
public final class LegacyExtraDamage {
 public static final ExtraDamageInstance.ExtraDamage WOM_SWEEPING_EDGE_ENCHANTMENT = new ExtraDamageInstance.ExtraDamage((attacker, itemstack, target, baseDamage, params) -> {
  int i = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SWEEPING_EDGE, itemstack);
  float modifier = i > 0 ? (float)i / ((float)i + 1.0f) : 0.0f;
  return baseDamage * modifier * params[0];
 }, (itemstack, tooltips, baseDamage, params) -> {
  int i = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SWEEPING_EDGE, itemstack);
  if (i > 0) {
   double modifier = (double)i / ((double)i + 1.0);
   double damage = baseDamage * modifier * (double)params[0];
   tooltips.append(Component.translatable("damage.wom.sweeping_edge_enchant", Component.literal(ItemStack.ATTRIBUTE_MODIFIER_FORMAT.format(damage)).withStyle(ChatFormatting.DARK_PURPLE), i).withStyle(ChatFormatting.DARK_GRAY));
  }
 });
 public static final ExtraDamageInstance.ExtraDamage TARGET_LOST_HEALTH = new ExtraDamageInstance.ExtraDamage((attacker, stack, target, base, params) -> (target.getMaxHealth()-target.getHealth())*params[0], (stack, tooltip, base, params) -> tooltip.append(Component.translatable("damage_source.epicfight.target_lost_health", Component.literal(ItemStack.ATTRIBUTE_MODIFIER_FORMAT.format(params[0]*100)+"%").withStyle(ChatFormatting.RED)).withStyle(ChatFormatting.DARK_GRAY)));
 public static final ExtraDamageInstance.ExtraDamage WOM_TARGET_CURRENT_HEALTH = new ExtraDamageInstance.ExtraDamage(
  (attacker, stack, target, base, params) -> target.getHealth()*params[0],
  (stack, tooltip, base, params) -> tooltip.append(Component.translatable("damage.wom.target_current_health",
   Component.literal(ItemStack.ATTRIBUTE_MODIFIER_FORMAT.format(params[0]*100.0f)+"%").withStyle(ChatFormatting.RED)).withStyle(ChatFormatting.DARK_GRAY)));
 private LegacyExtraDamage() {}
}
