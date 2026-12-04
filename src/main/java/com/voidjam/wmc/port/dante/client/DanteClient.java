package com.voidjam.wmc.port.dante.client;
import com.voidjam.wmc.port.dante.*;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.client.model.Meshes;
import yesman.epicfight.client.mesh.HumanoidMesh;
import yesman.epicfight.client.renderer.patched.entity.PHumanoidRenderer;
import yesman.epicfight.api.asset.AssetAccessor;
public final class DanteClient {
 private static final ResourceLocation TEXTURE=new ResourceLocation("wmc","textures/entities/dante_human.png");
 private static final ResourceLocation DT_TEXTURE=new ResourceLocation("wmc","textures/entities/dante_dt_model.png");
 private static final ResourceLocation SDT_TEXTURE=new ResourceLocation("wmc","textures/entities/dante_sdt_model.png");
 public static void vanilla(EntityRenderersEvent.RegisterRenderers event){event.registerEntityRenderer(DanteEntities.DANTE.get(),BaseRenderer::new);}
 public static void patched(PatchedRenderersEvent.Add event){
  var human=Meshes.getOrCreate(new ResourceLocation("wmc","entity/dante_human"),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
  var dt=Meshes.getOrCreate(new ResourceLocation("wmc","entity/dante_dt"),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
  var sdt=Meshes.getOrCreate(new ResourceLocation("wmc","entity/dante_sdt"),loader->loader.loadSkinnedMesh(HumanoidMesh::new));
  event.addPatchedEntityRenderer(DanteEntities.DANTE.get(),type->new BossRenderer(human,dt,sdt,event.getContext(),type));
 }
 private static final class BaseRenderer extends HumanoidMobRenderer<DanteEntity,PlayerModel<DanteEntity>> {
  BaseRenderer(EntityRendererProvider.Context context){super(context,new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER),false),.5F);}
  @Override public ResourceLocation getTextureLocation(DanteEntity entity){return entity.phase()==4?SDT_TEXTURE:entity.phase()==2?DT_TEXTURE:TEXTURE;}
 }
 private static final class BossRenderer extends PHumanoidRenderer<DanteEntity,DantePatch,PlayerModel<DanteEntity>,BaseRenderer,HumanoidMesh> {
  private final AssetAccessor<HumanoidMesh> human,dt,sdt;
  BossRenderer(AssetAccessor<HumanoidMesh> human,AssetAccessor<HumanoidMesh> dt,AssetAccessor<HumanoidMesh> sdt,EntityRendererProvider.Context context,net.minecraft.world.entity.EntityType<?> type){super(human,context,type);this.human=human;this.dt=dt;this.sdt=sdt;}
  @Override public AssetAccessor<HumanoidMesh> getMeshProvider(DantePatch patch){
   return switch(patch.getOriginal().phase()){case 2 -> dt;case 4 -> sdt;default -> human;};
  }
  @Override protected void prepareModel(HumanoidMesh mesh,DanteEntity entity,DantePatch patch,BaseRenderer renderer){
   super.prepareModel(mesh,entity,patch,renderer);
   // All three custom meshes have baked body detail.
   mesh.head.setHidden(false);mesh.hat.setHidden(false);mesh.torso.setHidden(false);mesh.jacket.setHidden(false);
   mesh.leftArm.setHidden(false);mesh.rightArm.setHidden(false);mesh.leftLeg.setHidden(false);mesh.rightLeg.setHidden(false);
   mesh.leftSleeve.setHidden(false);mesh.rightSleeve.setHidden(false);mesh.leftPants.setHidden(false);mesh.rightPants.setHidden(false);
  }
 }
 private DanteClient(){}
}
