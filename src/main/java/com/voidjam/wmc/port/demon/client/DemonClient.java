package com.voidjam.wmc.port.demon.client;

import com.voidjam.wmc.port.demon.*;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PHumanoidRenderer;

public final class DemonClient {
    public static void vanilla(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(DemonEntities.EMPUSA.get(),context->new LesserDemonRenderer(context,"empusa","idle"));
        event.registerEntityRenderer(DemonEntities.HELL_CAINA.get(),context->new LesserDemonRenderer(context,"hell_caina","neutral","swing_left","swing_right","overhead_slam"));
        event.registerEntityRenderer(DemonEntities.STYGIAN.get(),context->new LesserDemonRenderer(context,"stygian","neutral","swipe_left","overhead_slam","block"));
        event.registerEntityRenderer(DemonEntities.PROTO_ANGELO.get(),ProtoBase::new);
    }
    public static void patched(PatchedRenderersEvent.Add event){
        var mesh=Meshes.getOrCreate(new ResourceLocation("wmc","entity/proto_angelo"),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
        event.addPatchedEntityRenderer(DemonEntities.PROTO_ANGELO.get(),type->new ProtoRenderer(mesh,event.getContext(),type));
    }
    private static final class ProtoBase extends HumanoidMobRenderer<ProtoAngeloEntity,PlayerModel<ProtoAngeloEntity>>{
        private static final ResourceLocation TEXTURE=new ResourceLocation("wmc","textures/entities/proto_angelo.png");
        ProtoBase(EntityRendererProvider.Context context){super(context,new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER),false),.8F);}
        @Override public ResourceLocation getTextureLocation(ProtoAngeloEntity entity){return TEXTURE;}
    }
    private static final class ProtoRenderer extends PHumanoidRenderer<ProtoAngeloEntity,ProtoAngeloPatch,PlayerModel<ProtoAngeloEntity>,ProtoBase,HumanoidMesh>{
        ProtoRenderer(AssetAccessor<HumanoidMesh> mesh,EntityRendererProvider.Context context,net.minecraft.world.entity.EntityType<?> type){super(mesh,context,type);}
    }
    private DemonClient(){}
}
