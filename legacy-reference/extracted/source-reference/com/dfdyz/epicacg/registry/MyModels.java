/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.forgeevent.ModelBuildEvent$MeshBuild
 */
package com.dfdyz.epicacg.registry;

import com.dfdyz.epicacg.client.particle.DMC.SpaceBrokenParticle;
import com.dfdyz.epicacg.models.mesh.TrashBinMasterMesh;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.forgeevent.ModelBuildEvent;

@OnlyIn(value=Dist.CLIENT)
public class MyModels {
    public static TrashBinMasterMesh TRASH_BIN_MASTER;
    public static SpaceBrokenParticle.OBJ_JSON SpaceBrokenModel;

    public static void OnMeshLoad(ModelBuildEvent.MeshBuild event) {
        TRASH_BIN_MASTER = (TrashBinMasterMesh)event.getAnimated("epicacg", "models/trash_bin_mob", TrashBinMasterMesh::new);
    }

    public static void LoadOtherModel() {
        SpaceBrokenModel = SpaceBrokenParticle.OBJ_JSON.loadFromJson(new ResourceLocation("epicacg", "models/effect/spacebroken.json"));
    }
}

