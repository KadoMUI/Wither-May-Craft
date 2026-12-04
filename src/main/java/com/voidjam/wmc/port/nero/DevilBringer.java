package com.voidjam.wmc.port.nero;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
/** Server reach/contact/pull with collision-resolved authoritative player movement. */
public final class DevilBringer {
 private static final DustParticleOptions CYAN=new DustParticleOptions(new Vector3f(.05F,.95F,1F),1.4F);
 private final NeroEntity owner;
 private final NeroPatch patch;
 private final LivingEntity victim;
 private int age,pullTicks;
 private boolean caught,canceled;
 DevilBringer(NeroEntity owner,NeroPatch patch,LivingEntity victim){this.owner=owner;this.patch=patch;this.victim=victim;}
 private static Vec3 center(LivingEntity e){return e.position().add(0,e.getBbHeight()*.55,0);}
 private static boolean valid(NeroEntity owner,LivingEntity target){return owner.isAlive()&&target!=null&&target.isAlive()&&!target.isRemoved()&&target!=owner&&target.level()==owner.level()&&!target.isPassenger()&&!target.isSpectator()&&(!(target instanceof Player player)||!player.isCreative());}
 public static boolean canStart(NeroEntity owner,NeroPatch patch,LivingEntity target){return target!=null&&DevilBringerRules.canStart(owner.distanceToSqr(target),owner.hasLineOfSight(target)&&clear(owner,hand(owner,patch),center(target)),valid(owner,target));}
 public static Vec3 hand(NeroEntity owner,NeroPatch patch){
  var matrix=patch.getArmature().getBoundTransformFor(patch.getAnimator().getPose(1F),Armatures.BIPED.get().toolR)
   .mulFront(OpenMatrix4f.createTranslation((float)owner.getX(),(float)owner.getY(),(float)owner.getZ())
   .mulBack(OpenMatrix4f.createRotatorDeg(180F,Vec3f.Y_AXIS).mulBack(patch.getModelMatrix(1F))));
  return new Vec3(matrix.m30,matrix.m31,matrix.m32);
 }
 private static boolean clear(NeroEntity owner,Vec3 from,Vec3 to){return owner.level().clip(new ClipContext(from,to,ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,owner)).getType()==HitResult.Type.MISS;}
 public void cancel(){canceled=true;}
 public boolean tick(){
  if(canceled||!valid(owner,victim)||owner.getTarget()!=victim||!(owner.level() instanceof ServerLevel server))return false;
  Vec3 origin=hand(owner,patch);age++;
  if(!caught){
   if(owner.distanceToSqr(victim)>256)return false;
   Vec3 aimed=center(victim); // The reaching arm follows the live target, not its old position.
   if(!clear(owner,origin,aimed))return false;
   Vec3 tip=origin.lerp(aimed,DevilBringerRules.progress(age));trail(server,origin,tip);
   if(age<DevilBringerRules.REACH_TICKS)return true;
   if(!DevilBringerRules.hit(center(victim).distanceToSqr(aimed),clear(owner,origin,center(victim)),valid(owner,victim)))return false;
   caught=true;
  }
  double squared=owner.distanceToSqr(victim);
  if(!DevilBringerRules.keepPulling(squared,pullTicks,clear(owner,origin,center(victim)),valid(owner,victim)))return false;
  Vec3 tether=center(victim);trail(server,origin,tether);grip(server,tether);
  // Stop two blocks out. Each player step is collision-resolved and its result synchronized.
  Vec3 delta=owner.position().subtract(victim.position());double distance=delta.length();
  Vec3 motion=delta.normalize().scale(DevilBringerRules.speed(distance));motion=new Vec3(motion.x,Math.max(-.45,Math.min(.45,motion.y+.08)),motion.z);
  DevilBringerPull.apply(victim,motion);
  ++pullTicks;return true;
 }
 private static void trail(ServerLevel server,Vec3 from,Vec3 to){int count=Math.max(1,Math.min(64,(int)Math.ceil(from.distanceTo(to)*4)));
  for(int i=0;i<=count;i++){var p=from.lerp(to,i/(double)count);server.sendParticles(CYAN,p.x,p.y,p.z,1,.025,.025,.025,0);}}
 private static void grip(ServerLevel server,Vec3 center){for(int i=0;i<12;i++){double a=i*Math.PI/6;server.sendParticles(CYAN,center.x+Math.cos(a)*.4,center.y,center.z+Math.sin(a)*.4,1,0,.1,0,0);}}
}
