package com.voidjam.wmc.port.trish.client;
import com.voidjam.wmc.port.trish.*;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PHumanoidRenderer;
public final class TrishClient {
 private static final ResourceLocation TEXTURE=new ResourceLocation("wmc","textures/entities/trish_model.png");
 public static void vanilla(EntityRenderersEvent.RegisterRenderers event){event.registerEntityRenderer(TrishEntities.TRISH.get(),BaseRenderer::new);}
 public static void patched(PatchedRenderersEvent.Add event){
  var mesh=Meshes.getOrCreate(new ResourceLocation("wmc","entity/trish"),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
  event.addPatchedEntityRenderer(TrishEntities.TRISH.get(),type->new BossRenderer(mesh,event.getContext(),type));
 }
 private static final class BaseRenderer extends HumanoidMobRenderer<TrishEntity,PlayerModel<TrishEntity>> {
  BaseRenderer(EntityRendererProvider.Context context){super(context,new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER_SLIM),true),.5F);}
  @Override public ResourceLocation getTextureLocation(TrishEntity entity){return TEXTURE;}
 }
 private static final class BossRenderer extends PHumanoidRenderer<TrishEntity,TrishPatch,PlayerModel<TrishEntity>,BaseRenderer,HumanoidMesh> {
  BossRenderer(AssetAccessor<HumanoidMesh> mesh,EntityRendererProvider.Context context,net.minecraft.world.entity.EntityType<?> type){super(mesh,context,type);}
  @Override protected void prepareModel(HumanoidMesh mesh,TrishEntity entity,TrishPatch patch,BaseRenderer renderer){
   super.prepareModel(mesh,entity,patch,renderer);
   // Custom body mesh with baked detail.
   mesh.head.setHidden(false);mesh.hat.setHidden(false);mesh.torso.setHidden(false);mesh.jacket.setHidden(false);
   mesh.leftArm.setHidden(false);mesh.rightArm.setHidden(false);mesh.leftLeg.setHidden(false);mesh.rightLeg.setHidden(false);
   mesh.leftSleeve.setHidden(false);mesh.rightSleeve.setHidden(false);mesh.leftPants.setHidden(false);mesh.rightPants.setHidden(false);
  }
 }
 private TrishClient(){}
}
