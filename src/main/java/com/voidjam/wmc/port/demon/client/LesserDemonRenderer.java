package com.voidjam.wmc.port.demon.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.voidjam.wmc.port.demon.LesserDemonEntity;
import com.voidjam.wmc.port.mephisto.client.MephistoRenderer.Bone;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public final class LesserDemonRenderer extends EntityRenderer<LesserDemonEntity> {
    private record Rig(float scale,float minimumY,float duration,Bone root) {}
    private final ResourceLocation texture;
    private final Map<String,Rig> rigs=new HashMap<>();
    private final String name;

    public LesserDemonRenderer(EntityRendererProvider.Context context,String name,String... clips){
        super(context);
        this.name=name;
        texture=new ResourceLocation("wmc","textures/entities/"+name+".png");
        shadowRadius=.5F;
        for (String clip:clips){
            var location=new ResourceLocation("wmc","demons/"+name+"/"+clip+".bin");
            try (var in=new DataInputStream(new BufferedInputStream(
                    Minecraft.getInstance().getResourceManager().getResourceOrThrow(location).open()))){
                rigs.put(clip,new Rig(in.readFloat(),in.readFloat(),in.readFloat(),Bone.read(in)));
            } catch(IOException exception){throw new UncheckedIOException("Unable to load "+location,exception);}
        }
    }

    @Override public ResourceLocation getTextureLocation(LesserDemonEntity entity){return texture;}

    @Override public void render(LesserDemonEntity entity,float yaw,float partialTick,PoseStack stack,
                                 MultiBufferSource buffers,int light){
        String clip=switch(entity.move()){
            case SLASH_LEFT->"swing_left";
            case SLASH_RIGHT->"swing_right";
            case OVERHEAD,STYGIAN_SLAM->"overhead_slam";
            case STYGIAN_SLASH->"swipe_left";
            case BLOCK->"block";
            default->name.equals("empusa")?"idle":"neutral";
        };
        Rig rig=rigs.get(clip);
        boolean idle=entity.move()==LesserDemonEntity.Move.IDLE;
        boolean pounce=entity.move()==LesserDemonEntity.Move.POUNCE;
        float time=(idle||pounce) ? ((entity.tickCount+partialTick)/20F)%rig.duration
            : Math.min(rig.duration,(entity.elapsed()+partialTick)/20F);
        stack.pushPose();
        stack.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(partialTick,entity.yRotO,entity.getYRot())-90));
        if (pounce){
            float elapsed=entity.elapsed()+partialTick;
            // Compression before takeoff; pitch the body forward during the leap.
            if (elapsed<6) stack.scale(1,1-.25F*(elapsed/6F),1);
            else if (!entity.onGround()) stack.mulPose(Axis.ZP.rotationDegrees(-15));
        }
        stack.scale(rig.scale,rig.scale,rig.scale);
        stack.translate(0,-rig.minimumY,0);
        int overlay=OverlayTexture.pack(OverlayTexture.u(0),OverlayTexture.v(entity.hurtTime>0||entity.deathTime>0));
        float gait=idle ? 18F*Mth.sin((entity.tickCount+partialTick)*.65F)
            * Math.min(1F,(float)entity.getDeltaMovement().horizontalDistance()*12F) : 0F;
        rig.root.render(stack,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),light,overlay,time,true,false,gait);
        stack.popPose();
        super.render(entity,yaw,partialTick,stack,buffers,light);
    }
}
