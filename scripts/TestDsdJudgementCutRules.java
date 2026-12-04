import com.voidjam.wmc.port.vergil.DsdJudgementCutRules;
import com.voidjam.wmc.port.vergil.YamatoRepertoire;
public final class TestDsdJudgementCutRules {
 static void check(boolean ok,String reason){if(!ok)throw new AssertionError(reason);}
 static void close(float wanted,float actual){check(Math.abs(wanted-actual)<.0001F,wanted+" != "+actual);}
 public static void main(String[] args){
  for(int ticks=0;ticks<=210;ticks++){
   String expected=ticks<=7?"quick_cut":ticks<=13?"perfect_cut":"charged_cut";
   check(expected.equals(DsdJudgementCutRules.release(ticks)),"Native release boundary at "+ticks);
   check(!YamatoRepertoire.get(expected).animation().equals("DMC5_V_JC"),"No ultimate accessor");
   check(YamatoRepertoire.get(expected).convert()==.05F,"Native release conversion");
  }
  close(8,DsdJudgementCutRules.stamina(7,10,20));
  close(20,DsdJudgementCutRules.stamina(8,10,20));
  close(20,DsdJudgementCutRules.stamina(13,10,20));
  close(16,DsdJudgementCutRules.stamina(14,10,20));
  close(0,DsdJudgementCutRules.stamina(1,1,20));
  close(40,DsdJudgementCutRules.stamina(10,35,40));
  close(31,DsdJudgementCutRules.stamina(210,19,40));
  close(15,DsdJudgementCutRules.stamina(0,18,30));
  check(DsdJudgementCutRules.duration(101,100)==1,"Server tick duration");
  check(DsdJudgementCutRules.duration(99,100)==0,"Nonnegative duration");
  check(DsdJudgementCutRules.duration(400,100)==210,"Native maximum charge");
  check(DsdJudgementCutRules.fresh(120,100)&&!DsdJudgementCutRules.fresh(121,100),"Stale input boundary");
  System.out.println("PASS: 211 native release timings, stamina scaling/clamping, .05 conversion, 210-tick cap, heartbeat expiry and no End accessor.");
 }
}
