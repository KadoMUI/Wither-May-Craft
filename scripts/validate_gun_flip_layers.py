"""Exercise actual aiming pose/mask methods while the base flip is playing."""
from pathlib import Path
import subprocess,tempfile
r=Path(__file__).resolve().parents[1];p=r/'src/main/java/com/voidjam/wmc/port/epicfight/LegacyAimAnimation.java';source=p.read_text()
def method(signature):
 start=source.index(signature);begin=source.index('{',start);depth=1;end=begin+1
 while depth:
  depth+=(source[end]=='{')-(source[end]=='}');end+=1
 return source[start:end]
methods='\n'.join(method(s) for s in ['public Pose getPoseByTime(', 'private boolean isGunFlip(', 'public Optional<JointMaskEntry> getJointMaskEntry('])
fixture='''import java.util.*;
class AimBase {
 public FlipFixture.Pose getPoseByTime(FlipFixture.LivingEntityPatch<?> p,float t,float partial){var pose=new FlipFixture.Pose();pose.aiming=true;return pose;}
 public Optional<FlipFixture.JointMaskEntry> getJointMaskEntry(FlipFixture.LivingEntityPatch<?> p,boolean current){return Optional.of(new FlipFixture.JointMaskEntry());}
}
public class FlipFixture extends AimBase {
 static class Pose {boolean aiming;static Pose interpolatePose(Pose a,Pose b,float ratio){return a;} }
 static class JointMaskEntry {}
 enum LivingMotions {IDLE, SWIM, FLY, CREATIVE_FLY}
 static class Entity {float getViewXRot(float partial){return 0;} }
 static class Player {Object real;Object getRealAnimation(){return real;} }
 static class Animator {Player player=new Player();Player getPlayerFor(Object ignored){return player;} }
 static class LivingEntityPatch<T> {Animator animator=new Animator();Animator getClientAnimator(){return animator;}boolean isFirstPerson(){return false;}LivingMotions getCurrentLivingMotion(){return LivingMotions.IDLE;}Entity getOriginal(){return new Entity();} }
 static class Minecraft {static Minecraft getInstance(){return new Minecraft();}float getFrameTime(){return 0;} }
 static class LegacyShootingAnimations {static final Object ENDERBLASTER_ONEHAND_AIRSHOOT=new Object(),ENDERBLASTER_TWOHAND_AIRSHOOT=new Object();}
 AimBase lookUp=new AimBase(),lookDown=new AimBase(),lying=new AimBase();
 void modifyPose(Object animation,Pose pose,LivingEntityPatch<?> patch,float time,float partial){}
'''+methods+'''
 static void check(boolean b){if(!b)throw new AssertionError();}
 public static void main(String[] args){
  var aiming=new FlipFixture();var patch=new LivingEntityPatch<>();
  for(var normal:new Object[]{null,new Object()}) {
   patch.animator.player.real=normal;
   check(aiming.getPoseByTime(patch,0,0).aiming && aiming.getJointMaskEntry(patch,true).isPresent());
  }
  for(var flip:new Object[]{LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT,LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT}){
   patch.animator.player.real=flip;
   for(float time:new float[]{0,.15f,.45f,1.3f}) {
    check(!aiming.getPoseByTime(patch,time,.5f).aiming);
    check(aiming.getJointMaskEntry(patch,true).isEmpty() && aiming.getJointMaskEntry(patch,false).isEmpty());
   }
  }
  patch.animator.player.real=new Object();check(aiming.getPoseByTime(patch,0,0).aiming && aiming.getJointMaskEntry(patch,true).isPresent());
  System.out.println("PASS: actual aiming methods yield no pose or bind mask for both real base air-shoot clips, then restore ordinary aiming/mask; other base actions retain prior behavior.");
 }
}'''
with tempfile.TemporaryDirectory() as directory:
 p=Path(directory)/'FlipFixture.java';p.write_text(fixture)
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',directory,str(p)],check=True)
 subprocess.run(['java','-cp',directory,'FlipFixture'],check=True)
# The modern compositor uses real animation masks even when a pose is empty.
ref=r/'legacy-reference/gun-flip-layer-fix/current-api'
assert 'baseLayer.baseLayerPriority.highers()' in (ref/'ClientAnimator.java.txt').read_text()
assert 'nowPlaying.get().getJointMaskEntry' in (ref/'ClientAnimator.java.txt').read_text()
assert 'getPlayerFor(null).getRealAnimation()' in source
print('API fixture, not native EF rendering: pinned compilation, transition rendering and multiplayer remain unverified.')
