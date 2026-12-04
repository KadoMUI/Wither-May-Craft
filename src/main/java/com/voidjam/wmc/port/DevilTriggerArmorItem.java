package com.voidjam.wmc.port;

import net.minecraft.core.particles.DustColorTransitionOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;

public final class DevilTriggerArmorItem extends ArmorItem {
    private static final ArmorMaterial MATERIAL = new ArmorMaterial() {
        public int getDurabilityForType(Type type) {
            return switch (type) {
                case BOOTS -> 13 * 25;
                case LEGGINGS -> 15 * 25;
                case CHESTPLATE -> 16 * 25;
                case HELMET -> 11 * 25;
            };
        }
        public int getDefenseForType(Type type) {
            return switch (type) {
                case BOOTS, HELMET -> 2;
                case LEGGINGS -> 5;
                case CHESTPLATE -> 6;
            };
        }
        public int getEnchantmentValue() { return 9; }
        public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_IRON; }
        public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
        public String getName() { return "wmc:dtarmor"; }
        public float getToughness() { return 10F; }
        public float getKnockbackResistance() { return 0.5F; }
    };
    private static final DustColorTransitionOptions AURA = new DustColorTransitionOptions(
        new Vector3f(0.502F, 0F, 1F), new Vector3f(1F, 0F, 0F), 1F);

    public DevilTriggerArmorItem(Type type) {
        super(MATERIAL, type, new Item.Properties());
    }

    @Override
    public boolean isFoil(ItemStack stack) { return false; }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return "wmc:textures/models/armor/dtarmor__layer_" + (slot == EquipmentSlot.LEGS ? "2" : "1") + ".png";
    }

    @Override
    public void onArmorTick(ItemStack stack, Level level, Player player) {
        if (!(level instanceof ServerLevel server)) return;
        // Original WMC emits four particles independently for every equipped piece.
        server.sendParticles(AURA, player.getX(), player.getY() + 0.5, player.getZ(), 4, 0.2, 1, 0.2, 0);
    }
}
