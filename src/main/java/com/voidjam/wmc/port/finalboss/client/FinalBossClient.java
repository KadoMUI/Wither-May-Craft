package com.voidjam.wmc.port.finalboss.client;

import com.voidjam.wmc.port.finalboss.*;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PHumanoidRenderer;

public final class FinalBossClient {
    public static void vanilla(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FinalBossEntities.ARIUS.get(), context -> new BaseRenderer(context,"arius"));
        event.registerEntityRenderer(FinalBossEntities.ARGOSAX.get(), context -> new BaseRenderer(context,"argosax"));
        event.registerEntityRenderer(FinalBossEntities.MUNDUS.get(), context -> new BaseRenderer(context,"mundus"));
        event.registerEntityRenderer(FinalBossEntities.FIREBALL.get(), context -> new ThrownItemRenderer<>(context,1.25F,true));
    }

    public static void patched(PatchedRenderersEvent.Add event) {
        register(event,FinalBossEntities.ARIUS.get(),"arius");
        register(event,FinalBossEntities.ARGOSAX.get(),"argosax");
        register(event,FinalBossEntities.MUNDUS.get(),"mundus");
    }

    private static void register(PatchedRenderersEvent.Add event,net.minecraft.world.entity.EntityType<?> type,String name) {
        var mesh=Meshes.getOrCreate(new ResourceLocation("wmc","entity/"+name),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
        event.addPatchedEntityRenderer(type,entityType->new BossRenderer(mesh,event.getContext(),entityType));
    }

    private static final class BaseRenderer extends HumanoidMobRenderer<FinalBossEntity,PlayerModel<FinalBossEntity>> {
        private final ResourceLocation texture;
        BaseRenderer(EntityRendererProvider.Context context,String name) {
            super(context,new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER),false),
                name.equals("argosax") ? FinalBossRules.ARGOSAX_WIDTH*.5F
                    : name.equals("mundus") ? FinalBossRules.MUNDUS_WIDTH*.5F : .5F);
            texture=new ResourceLocation("wmc","textures/entities/"+name+"_model.png");
        }
        @Override public ResourceLocation getTextureLocation(FinalBossEntity entity){return texture;}
    }

    private static final class BossRenderer extends PHumanoidRenderer<FinalBossEntity,FinalBossPatch,PlayerModel<FinalBossEntity>,BaseRenderer,HumanoidMesh> {
        BossRenderer(AssetAccessor<HumanoidMesh> mesh,EntityRendererProvider.Context context,net.minecraft.world.entity.EntityType<?> type){super(mesh,context,type);}
    }
    private FinalBossClient(){}
}
