import com.voidjam.wmc.port.nero.*;
import static com.voidjam.wmc.port.nero.NeroCombatState.*;
public class TestNeroCombatState {
 static void eq(Object a,Object b){if(!java.util.Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
 public static void main(String[] args){
  var s=new NeroCombatState();eq(s.select(Weapon.RED_QUEEN,49,false),Weapon.BLUE_ROSE);eq(s.select(Weapon.BLUE_ROSE,1,false),Weapon.BLUE_ROSE);
  for(int i=0;i<30;i++)s.tick(i,true);eq(s.select(Weapon.BLUE_ROSE,1,true),Weapon.BLUE_ROSE);eq(s.select(Weapon.BLUE_ROSE,1,false),Weapon.RED_QUEEN);
  eq(s.step(false),false);eq(s.step(true),true);eq(s.step(true),false);
  eq(s.startGuard(30,true),true);eq(s.defend(30,10,true,-1,true),Defense.NONE);eq(s.defend(30,10,false,1,true),Defense.NONE);
  eq(s.defend(30,10,true,1,true),Defense.PARRY);eq(s.defend(31,10,true,1,true),Defense.GUARD);
  eq(s.defend(39,1000,true,1,true),Defense.BREAK);eq(s.guarding(39),false);
  eq(s.startGuard(39,true),false);for(int i=40;i<65;i++)s.tick(i,true);eq(s.startGuard(65,true),true);eq(s.guarding(89),false);
  eq(s.beginBringer(false),false);eq(s.beginBringer(true),true);eq(s.beginBringer(true),false);eq(s.guarding(65),false);
  var saved=s.save();var copy=new NeroCombatState();copy.restore(saved);eq(copy.save(),saved);eq(copy.guarding(65),false);
  eq(copy.ascent(true,true,true),false);copy.groundJump();eq(copy.ascent(false,true,true),true);eq(copy.ascent(false,true,true),false);eq(copy.protectFall(2),true);eq(copy.protectFall(2),false);
  copy.restore(new Saved(-1,999,999,999,999,999,Float.NaN,false));eq(copy.save(),new Saved(0,35,20,120,160,2,100,false));
  eq(DevilBringerRules.canStart(16,true,true),true);eq(DevilBringerRules.canStart(144,true,true),true);eq(DevilBringerRules.canStart(145,true,true),false);eq(DevilBringerRules.canStart(16,false,true),false);eq(DevilBringerRules.canStart(16,true,false),false);
  eq(DevilBringerRules.progress(0),0D);eq(DevilBringerRules.progress(6),.5D);eq(DevilBringerRules.progress(12),1D);
  eq(DevilBringerRules.hit(2.25,true,true),true);eq(DevilBringerRules.hit(2.26,true,true),false);
  eq(DevilBringerRules.keepPulling(64,23,true,true),true);eq(DevilBringerRules.keepPulling(64,24,true,true),false);eq(DevilBringerRules.keepPulling(4,1,true,true),false);eq(DevilBringerRules.keepPulling(257,1,true,true),false);eq(DevilBringerRules.keepPulling(64,1,false,true),false);
  eq(DevilBringerRules.speed(20),.85D);eq(DevilBringerRules.speed(2),0D);
  System.out.println("PASS: native-weapon tactics, cooldowns, finite guard resource/parry window/break, double jump, reload clamps, reach/contact/pull boundaries, miss and occlusion.");
 }
}
