package com.voidjam.wmc.port.epicfight.heartpiercer;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.ServerPlayer;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.property.AnimationProperty.StaticAnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
/** Original attack phases/hits; repeat only the supplied middle stab passage. */
public final class MillionStabsAnimation extends AttackAnimation {
 private final java.util.Map<net.minecraft.world.entity.player.Player,StingerSlide> slides=new java.util.WeakHashMap<>();
 private final java.util.Map<net.minecraft.world.entity.player.Player,Integer> clientStage=new java.util.WeakHashMap<>();
 public void acceptSeek(net.minecraft.world.entity.player.Player player,float time){
  if(time>=.68f)clientStage.put(player,2);
  else if(time>=.38f)clientStage.put(player,1);
 }
 public MillionStabsAnimation(float transition,AnimationAccessor<? extends AttackAnimation> accessor,
   AssetAccessor<? extends Armature> armature,Phase... phases) {
  super(transition,accessor,armature,phases);
  addProperty(StaticAnimationProperty.ELAPSED_TIME_MODIFIER,(self,patch,speed,previous,current)-> {
   if(!self.isLinkAnimation() && patch.isLogicalClient()
      && patch.getOriginal() instanceof net.minecraft.world.entity.player.Player player){
    int stage=clientStage.getOrDefault(player,0);
    float boundary=stage==0?.37f:stage==1?.66f:Float.POSITIVE_INFINITY;
    if(current>=boundary)return Pair.of(Math.min(previous,boundary),boundary);
   }
   if(!self.isLinkAnimation() && patch.getOriginal() instanceof ServerPlayer stinger
     && HeartpiercerNetwork.holdStinger(stinger) && current>=0.37f)
    return Pair.of(Math.min(previous,0.37f),0.37f);
   // Finish the native contact sweep before rewinding, including high attack speeds.
   if(!self.isLinkAnimation() && patch.getOriginal() instanceof ServerPlayer player
     && previous<0.66f && current>=0.66f && HeartpiercerNetwork.canLoop(player))
    return Pair.of(previous,0.66f);
   if(!self.isLinkAnimation() && patch.getOriginal() instanceof com.voidjam.wmc.port.dante.DanteEntity
     && previous<0.66f && current>=0.66f
     && patch instanceof com.voidjam.wmc.port.dante.DantePatch dante && dante.canLoopStabs())
    return Pair.of(previous,0.66f);
   return Pair.of(previous,current);
  });
 }
 @Override public void begin(LivingEntityPatch<?> patch) {
  super.begin(patch);
  if(patch.isLogicalClient()&&patch.getOriginal() instanceof net.minecraft.world.entity.player.Player player){
   slides.put(player,new StingerSlide(player));
   clientStage.put(player,0);
  }
 }
 @Override public float getPlaySpeed(LivingEntityPatch<?> patch,yesman.epicfight.api.animation.types.DynamicAnimation animation) {
  // Preserve the same contact timing for all four swords and match the slide.
  return patch.getOriginal() instanceof net.minecraft.world.entity.player.Player ? 1F : super.getPlaySpeed(patch,animation);
 }
 @Override protected net.minecraft.world.phys.Vec3 getCoordVector(LivingEntityPatch<?> patch,
   AssetAccessor<? extends yesman.epicfight.api.animation.types.DynamicAnimation> accessor) {
  // Use EF's normal player action movement on its authoritative movement side,
  // instead of teleporting the player on each server tick.
  if(patch.getOriginal() instanceof net.minecraft.world.entity.player.Player player){
   if(accessor.get().isLinkAnimation())return net.minecraft.world.phys.Vec3.ZERO;
   var animation=patch.getAnimator().getPlayerFor(HeartpiercerAnimations.HEARTPIERCER);
   return slides.computeIfAbsent(player,StingerSlide::new).motion(player,animation.getElapsedTime());
  }
  return super.getCoordVector(patch,accessor);
 }
 @Override public void tick(LivingEntityPatch<?> patch) {
  super.tick(patch);
  if(patch.getOriginal() instanceof ServerPlayer player) HeartpiercerNetwork.afterAttackTick(player);
  if(!patch.isLogicalClient() && patch instanceof com.voidjam.wmc.port.dante.DantePatch dante && dante.canLoopStabs()) {
   var animation=patch.getAnimator().getPlayerFor(HeartpiercerAnimations.HEARTPIERCER);
   if(!animation.getAnimation().get().isLinkAnimation() && animation.getElapsedTime()>=0.66f) {
    animation.setElapsedTime(0.38f);patch.updateEntityState();
    HeartpiercerNetwork.CHANNEL.send(net.minecraftforge.network.PacketDistributor.TRACKING_ENTITY.with(()->patch.getOriginal()),
     new HeartpiercerNetwork.Seek(patch.getOriginal().getId(),0.38f));
   }
  }
 }
}
