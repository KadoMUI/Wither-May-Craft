/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer
 *  net.minecraftforge.client.IItemRenderProperties
 */
package com.dfdyz.epicacg.client.render.item;

import com.dfdyz.epicacg.client.render.item.FireFlySwordRenderer;
import com.dfdyz.epicacg.client.render.item.MyISTER;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraftforge.client.IItemRenderProperties;

public class ItemRenderProperties {
    public static IItemRenderProperties firefly_sword() {
        return new IRProperty(FireFlySwordRenderer.INSTANCE);
    }

    public static class IRProperty
    implements IItemRenderProperties {
        private final MyISTER ister;

        public IRProperty(MyISTER ister) {
            this.ister = ister;
        }

        public BlockEntityWithoutLevelRenderer getItemStackRenderer() {
            return this.ister;
        }
    }
}

