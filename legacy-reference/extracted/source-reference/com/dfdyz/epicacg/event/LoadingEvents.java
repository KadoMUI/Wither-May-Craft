/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.BlockModelRotation
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.client.resources.model.ModelState
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.dfdyz.epicacg.event;

import com.dfdyz.epicacg.EpicACG;
import com.dfdyz.epicacg.client.model.item.BakedModelWithISTER;
import com.dfdyz.epicacg.client.render.item.FireFlySwordRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@OnlyIn(value=Dist.CLIENT)
@Mod.EventBusSubscriber(modid="epicacg", value={Dist.CLIENT})
public class LoadingEvents {
    @SubscribeEvent
    public static void RegisterModelLoader(ModelRegistryEvent event) {
    }

    public static void onModelBaked(ModelBakeEvent event) {
        EpicACG.LOGGER.info("Reg Item Renderer");
        ModelResourceLocation location = new ModelResourceLocation("epicacg:firefly_sword#inventory");
        BakedModel existingModel = (BakedModel)event.getModelRegistry().get(location);
        if (existingModel != null && !(existingModel instanceof BakedModelWithISTER)) {
            BakedModelWithISTER isterModel = new BakedModelWithISTER(existingModel);
            event.getModelRegistry().put(location, isterModel);
            event.getModelLoader().m_119341_(new ResourceLocation("epicacg:item/firefly_sword_emissive"));
            FireFlySwordRenderer.layer1 = event.getModelLoader().m_119349_(new ResourceLocation("epicacg:item/firefly_sword_emissive"), (ModelState)BlockModelRotation.X0_Y0);
            event.getModelLoader().m_119341_(new ResourceLocation("epicacg:item/firefly_sword_unlit"));
            FireFlySwordRenderer.layer0 = event.getModelLoader().m_119349_(new ResourceLocation("epicacg:item/firefly_sword_unlit"), (ModelState)BlockModelRotation.X0_Y0);
            EpicACG.LOGGER.info("OK.");
        } else {
            EpicACG.LOGGER.info("Error while baking model.");
        }
    }

    public static void RegItemModelOverride() {
        try {
            EpicACG.LOGGER.info("Reg Item Model Override");
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

