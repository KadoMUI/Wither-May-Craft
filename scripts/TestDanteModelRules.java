import com.voidjam.wmc.port.dante.DanteModelRules;
public class TestDanteModelRules {
 public static void main(String[] args){
  for(int phase:new int[]{1,2,3,4,1,3,2,4})
   if(DanteModelRules.human(phase)!=(phase==1||phase==3))throw new AssertionError("Wrong phase model");
  if(DanteModelRules.human(0)||DanteModelRules.human(5))throw new AssertionError("Only phases 1 and 3");
  System.out.println("PASS: production human-model selector covers only phases 1 and 3 through repeated transitions.");
 }
}
