import com.voidjam.wmc.port.trish.TrishCombatState;
public class TestTrishCombatState {
 static void check(boolean condition,String message){if(!condition)throw new AssertionError(message);}
 public static void main(String[] args){
  var s=new TrishCombatState();var W=TrishCombatState.Weapon.class;
  var order=new TrishCombatState.Weapon[]{TrishCombatState.Weapon.SPARDA,TrishCombatState.Weapon.SPARDA,TrishCombatState.Weapon.SCYTHE,TrishCombatState.Weapon.SCYTHE,TrishCombatState.Weapon.SPARDA,TrishCombatState.Weapon.SPARDA,TrishCombatState.Weapon.SCYTHE,TrishCombatState.Weapon.SCYTHE,TrishCombatState.Weapon.SPARDA};
  for(int i=0;i<9;i++){check(s.combo()==i&&s.meleeWeapon()==order[i],"DSS/scythe stage "+i);s.attackFinished(false,false,true);check(s.combo()==i,"Interruption must not advance");s.attackFinished(i%2==0,i%2!=0,i%2==0);}check(s.combo()==0,"Combo loops to DSS");
  check(s.select(TrishCombatState.Weapon.SPARDA,100,true)==TrishCombatState.Weapon.SPARDA,"Busy attack can't swap");check(s.select(TrishCombatState.Weapon.SPARDA,100,false)==TrishCombatState.Weapon.PISTOLS,"Pistols at range");check(s.select(TrishCombatState.Weapon.PISTOLS,4,false)==TrishCombatState.Weapon.PISTOLS,"Swap cooldown");for(int i=0;i<30;i++)s.tick(i,true);check(s.select(TrishCombatState.Weapon.PISTOLS,25,false)==TrishCombatState.Weapon.PISTOLS,"Range hysteresis");check(s.select(TrishCombatState.Weapon.PISTOLS,4,false)==TrishCombatState.Weapon.SPARDA,"Return to combo");
  s.attackFinished(true,false,true);s.attackFinished(true,false,true);check(s.select(TrishCombatState.Weapon.SPARDA,4,false)==TrishCombatState.Weapon.SCYTHE,"Scythe segment ignores pistol swap cooldown");
  check(s.startGuard(100,true),"Guard");check(s.defend(101,10,true,-1,true)==TrishCombatState.Defense.NONE,"Rear strike");check(s.defend(101,10,false,1,true)==TrishCombatState.Defense.NONE,"Bypass");check(s.defend(101,10,true,1,true)==TrishCombatState.Defense.PARRY,"Parry");check(s.defend(110,10,true,1,true)==TrishCombatState.Defense.GUARD,"Guard hit");check(s.defend(111,1000,true,1,true)==TrishCombatState.Defense.BREAK,"Finite guard break");
  check(!s.step(false)&&s.step(true)&&!s.step(true),"Ender Step cooldown");s.groundJump();check(s.ascent(false,false,true)&&!s.ascent(false,true,true),"One extra jump");check(s.protectFall(1)&&!s.protectFall(1),"Single fall protection");
  var copy=new TrishCombatState();copy.restore(s.save());check(copy.combo()==s.combo()&&copy.save().jumps()==2&&!copy.guarding(0),"Persistent combo/resource/cooldowns with active guard cleared");copy.tick(200,true);copy.groundJump();check(copy.ascent(false,false,true),"Landing renews double jump");
  System.out.println("PASS: Trish integrated DSS/scythe combo, interruption handling, weapon hysteresis/cooldowns, finite Guard/Parry, Ender Step cooldown, Phantom Ascent and reload.");
 }
}
