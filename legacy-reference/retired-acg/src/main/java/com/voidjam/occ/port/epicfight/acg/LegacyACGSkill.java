package com.voidjam.occ.port.epicfight.acg;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
/** Original ACG SimpleWeaponSASkill: innate execution and its two-line tooltip. */
public final class LegacyACGSkill extends SimpleWeaponInnateSkill {
 public static LegacyACGSkill BATTLE_SCYTHE_SA;
 public LegacyACGSkill(Builder builder) { super(builder); }
 public static void register(SkillBuildEvent event) {
  BATTLE_SCYTHE_SA = (LegacyACGSkill)event.createRegistryWorker("occ").build("legacy_battle_scythe_sa", LegacyACGSkill::new,
   SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder().setAnimations(LegacyACGAnimations.BATTLE_SCYTHE_SA1));
 }
 // This legacy skill declares every property directly on its seven animation phases.
 // Modern EF reloads skill properties globally; its default implementation assumes a
 // shared property map and would overwrite those per-phase values or index an empty list.
 @Override public LegacyACGSkill registerPropertiesToAnimation() { return this; }
 @Override public List<Component> getTooltipOnItem(ItemStack stack, CapabilityItem cap, PlayerPatch<?> player) {
  List<Component> lines = new ArrayList<>();
  String key = getTranslationKey();
  lines.add(Component.translatable(key).withStyle(ChatFormatting.WHITE)
   .append(Component.literal(String.format("[%.0f]", consumption)).withStyle(ChatFormatting.AQUA)));
  lines.add(Component.translatable(key + ".tooltip").withStyle(ChatFormatting.DARK_GRAY));
  return lines;
 }
}
