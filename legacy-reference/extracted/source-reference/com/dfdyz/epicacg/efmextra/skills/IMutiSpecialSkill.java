/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 */
package com.dfdyz.epicacg.efmextra.skills;

import java.util.ArrayList;
import net.minecraft.resources.ResourceLocation;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;

public interface IMutiSpecialSkill {
    public ArrayList<ResourceLocation> getSkillTextures(PlayerPatch<?> var1);

    public boolean isSkillActive(PlayerPatch<?> var1, int var2);
}

