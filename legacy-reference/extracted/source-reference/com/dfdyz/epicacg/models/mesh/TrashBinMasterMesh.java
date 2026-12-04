/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  yesman.epicfight.api.client.model.AnimatedMesh
 *  yesman.epicfight.api.client.model.Mesh$RenderProperties
 *  yesman.epicfight.api.client.model.ModelPart
 *  yesman.epicfight.api.client.model.VertexIndicator$AnimatedVertexIndicator
 */
package com.dfdyz.epicacg.models.mesh;

import java.util.Map;
import yesman.epicfight.api.client.model.AnimatedMesh;
import yesman.epicfight.api.client.model.Mesh;
import yesman.epicfight.api.client.model.ModelPart;
import yesman.epicfight.api.client.model.VertexIndicator;

public class TrashBinMasterMesh
extends AnimatedMesh {
    public TrashBinMasterMesh(Map<String, float[]> arrayMap, AnimatedMesh parent, Mesh.RenderProperties properties, Map<String, ModelPart<VertexIndicator.AnimatedVertexIndicator>> parts) {
        super(arrayMap, parent, properties, parts);
    }
}

