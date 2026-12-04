package com.voidjam.wmc.port.deviltrigger;

import com.voidjam.wmc.port.DevilTriggerArmorItem;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Server-owned transformation equipment and the player's saved original armor. */
@Mod.EventBusSubscriber(modid = WMCContentPort.MOD_ID)
public final class DevilTriggerEquipment {
    private static final String BACKUP = "wmc.devil_trigger_armor";
    private static final EquipmentSlot[] SLOTS = {
        EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    private static Item armor(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> WMCContentPort.DT_HELMET.get();
            case CHEST -> WMCContentPort.DT_CHESTPLATE.get();
            case LEGS -> WMCContentPort.DT_LEGGINGS.get();
            case FEET -> WMCContentPort.DT_BOOTS.get();
            default -> throw new IllegalArgumentException("Not an armor slot: " + slot);
        };
    }

    public static boolean isTransformationArmor(ItemStack stack) {
        return stack.getItem() instanceof DevilTriggerArmorItem;
    }

    private static ItemStack createArmor(EquipmentSlot slot) {
        ItemStack stack = new ItemStack(armor(slot));
        stack.enchant(Enchantments.BINDING_CURSE, 1);
        stack.getOrCreateTag().putBoolean("Unbreakable", true);
        return stack;
    }

    public static void update(ServerPlayer player, boolean active) {
        if (!active) {
            restore(player);
            return;
        }
        var data = player.getPersistentData();
        if (!data.contains(BACKUP)) {
            CompoundTag saved = new CompoundTag();
            for (EquipmentSlot slot : SLOTS) {
                ItemStack original = player.getItemBySlot(slot);
                if (!isTransformationArmor(original))
                    saved.put(slot.getName(), original.save(new CompoundTag()));
            }
            data.put(BACKUP, saved);
            for (EquipmentSlot slot : SLOTS) player.setItemSlot(slot, createArmor(slot));
        }
        // Restore any transformation piece removed by external equipment changes.
        for (EquipmentSlot slot : SLOTS) {
            ItemStack current = player.getItemBySlot(slot);
            if (!current.is(armor(slot)) || !EnchantmentHelper.hasBindingCurse(current) || !current.getOrCreateTag().getBoolean("Unbreakable")) {
                player.setItemSlot(slot, createArmor(slot));
                returnItem(player, current);
            }
        }
        purgeLooseArmor(player);
    }

    private static void restore(ServerPlayer player) {
        var data = player.getPersistentData();
        if (data.contains(BACKUP)) {
            CompoundTag saved = data.getCompound(BACKUP);
            for (EquipmentSlot slot : SLOTS) {
                ItemStack current = player.getItemBySlot(slot);
                ItemStack original = ItemStack.of(saved.getCompound(slot.getName()));
                player.setItemSlot(slot, original);
                returnItem(player, current);
            }
            data.remove(BACKUP);
        } else {
            for (EquipmentSlot slot : SLOTS) {
                if (isTransformationArmor(player.getItemBySlot(slot)))
                    player.setItemSlot(slot, ItemStack.EMPTY);
            }
        }
        purgeLooseArmor(player);
    }

    private static void returnItem(ServerPlayer player, ItemStack stack) {
        if (!stack.isEmpty() && !isTransformationArmor(stack) && !player.getInventory().add(stack))
            player.drop(stack, false);
    }

    private static void purgeLooseArmor(ServerPlayer player) {
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.items.size(); i++) {
            if (isTransformationArmor(inventory.items.get(i))) inventory.items.set(i, ItemStack.EMPTY);
        }
        if (isTransformationArmor(player.getOffhandItem())) player.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY);
        if (isTransformationArmor(player.containerMenu.getCarried())) player.containerMenu.setCarried(ItemStack.EMPTY);
    }

    public static void recoverClone(ServerPlayer original, ServerPlayer replacement) {
        if (original.getPersistentData().contains(BACKUP))
            replacement.getPersistentData().put(BACKUP, original.getPersistentData().getCompound(BACKUP).copy());
        restore(replacement);
    }

    @SubscribeEvent
    public static void preventDroppedArmor(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide && event.getEntity() instanceof ItemEntity item
            && isTransformationArmor(item.getItem())) event.setCanceled(true);
    }

    private DevilTriggerEquipment() {}
}
