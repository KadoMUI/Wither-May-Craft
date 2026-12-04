/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.UseAnim
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 *  yesman.epicfight.world.capabilities.item.CapabilityItem$Builder
 *  yesman.epicfight.world.capabilities.item.WeaponCapability
 */
package com.dfdyz.epicacg.efmextra.weapon;

import net.minecraft.world.item.UseAnim;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCapability;

public class GenShinBow
extends WeaponCapability {
    public GenShinBow(CapabilityItem.Builder builder) {
        super(builder);
    }

    public UseAnim getUseAnimation(LivingEntityPatch<?> playerpatch) {
        return UseAnim.NONE;
    }
}

