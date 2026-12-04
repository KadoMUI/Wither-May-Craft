package com.voidjam.wmc.port.mephisto.client;

import com.voidjam.wmc.port.mephisto.MephistoEntities;
import net.minecraftforge.client.event.EntityRenderersEvent;

public final class MephistoClient {
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MephistoEntities.MEPHISTO.get(),MephistoRenderer::new);
    }
    private MephistoClient() {}
}
