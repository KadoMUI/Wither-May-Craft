package com.voidjam.wmc.port.lady.client;
import com.voidjam.wmc.port.lady.*;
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
public final class LadyClient {
 private static final ResourceLocation TEXTURE=new ResourceLocation("wmc","textures/entities/lady_model.png");
 public static void vanilla(EntityRenderersEvent.RegisterRenderers event){event.registerEntityRenderer(LadyEntities.LADY.get(),BaseRenderer::new);}
 public static void patched(PatchedRenderersEvent.Add event){
  var mesh=Meshes.getOrCreate(new ResourceLocation("wmc","entity/lady"),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
  event.addPatchedEntityRenderer(LadyEntities.LADY.get(),type->new BossRenderer(mesh,event.getContext(),type));
 }
 private static final class BaseRenderer extends HumanoidMobRenderer<LadyEntity,PlayerModel<LadyEntity>> {
  BaseRenderer(EntityRendererProvider.Context context){super(context,new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER),false),.5F);}
  @Override public ResourceLocation getTextureLocation(LadyEntity entity){return TEXTURE;}
 }
 private static final class BossRenderer extends PHumanoidRenderer<LadyEntity,LadyPatch,PlayerModel<LadyEntity>,BaseRenderer,HumanoidMesh> {
  BossRenderer(AssetAccessor<HumanoidMesh> mesh,EntityRendererProvider.Context context,net.minecraft.world.entity.EntityType<?> type){super(mesh,context,type);}
  @Override protected void prepareModel(HumanoidMesh mesh,LadyEntity entity,LadyPatch patch,BaseRenderer renderer){
   super.prepareModel(mesh,entity,patch,renderer);
   // Custom body mesh with baked detail.
   mesh.head.setHidden(false);mesh.hat.setHidden(false);mesh.torso.setHidden(false);mesh.jacket.setHidden(false);
   mesh.leftArm.setHidden(false);mesh.rightArm.setHidden(false);mesh.leftLeg.setHidden(false);mesh.rightLeg.setHidden(false);
   mesh.leftSleeve.setHidden(false);mesh.rightSleeve.setHidden(false);mesh.leftPants.setHidden(false);mesh.rightPants.setHidden(false);
  }
 }
 private LadyClient(){}
}
