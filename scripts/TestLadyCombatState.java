import com.voidjam.wmc.port.lady.LadyCombatState;
public class TestLadyCombatState {
 static void check(boolean condition,String message){if(!condition)throw new AssertionError(message);}
 public static void main(String[] args){
  var s=new LadyCombatState();check(s.dodge(false)==LadyCombatState.Dodge.NONE,"Ineligible dodge doesn't spend cooldown");check(s.dodge(true)==LadyCombatState.Dodge.STEP,"First Step");check(s.dodge(true)==LadyCombatState.Dodge.NONE,"Cooldown blocks second dodge");for(int i=0;i<35;i++)s.tick(i);check(s.dodge(true)==LadyCombatState.Dodge.ROLL,"Next Roll");
  var copy=new LadyCombatState();copy.restore(s.save());for(int i=0;i<35;i++)copy.tick(i);check(copy.dodge(true)==LadyCombatState.Dodge.STEP,"Dodge selection persisted");
  s=new LadyCombatState();check(s.startGuard(100,true),"Guard starts");check(s.defend(101,10,true,-1,true)==LadyCombatState.Defense.NONE,"Rear strike not blocked");check(s.defend(101,10,false,1,true)==LadyCombatState.Defense.NONE,"Unblockable not blocked");check(s.defend(101,10,true,1,true)==LadyCombatState.Defense.PARRY,"Active window parries");check(s.defend(109,10,true,1,true)==LadyCombatState.Defense.GUARD,"Later window guards");check(s.defend(110,1000,true,1,true)==LadyCombatState.Defense.BREAK,"Guard breaks on resource exhaustion");check(!s.guarding(110),"Break clears guard");
  s.restore(new LadyCombatState.Saved(999,-9,Float.NaN,true));check(s.save().dodges()==35&&s.save().parries()==0&&s.save().stamina()==100&&!s.guarding(0),"Reload clamps corrupt state and clears guard");System.out.println("PASS: Lady Step/Roll alternation, cooldown and reload, directional Guard/Parry, bypass damage and guard break.");
 }
}
