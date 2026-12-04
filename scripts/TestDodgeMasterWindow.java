import com.voidjam.wmc.port.epicfight.redqueen.DodgeMasterWindow;
public final class TestDodgeMasterWindow {
 static void check(boolean b,String s) { if(!b)throw new AssertionError(s); }
 public static void main(String[] args) {
  check(DodgeMasterWindow.WINDOW==14,"original window");
  for(int t=0;t<=14;t++) {
   check(DodgeMasterWindow.misses(t)==(t>=5),"hurt boundary "+t);
   check(DodgeMasterWindow.manualDodge(t,false)==(t>0),"manual window "+t);
   check(!DodgeMasterWindow.manualDodge(t,true),"no manual dodge after success");
   for(boolean success:new boolean[]{false,true})for(float stamina:new float[]{0,0.5f,3,8}) {
    check(DodgeMasterWindow.automaticDodge(t,success,stamina)==(stamina>0 && t<14 && success),"automatic threshold");
    check(DodgeMasterWindow.clearSuccess(t,success,stamina)==(stamina>0 && t>5 && success),"success reset threshold");
   }
  }
  int[][] slots={{1,1,1},{3,1,2},{0,0,0}};float[][] yaw={{-45,0,45},{0,0,0},{45,0,-45}};
  for(int v=-1;v<=1;v++)for(int h=-1;h<=1;h++) {
   check(DodgeMasterWindow.animation(v,h)==slots[v+1][h+1],"original input slot "+v+","+h);
   check(DodgeMasterWindow.yaw(v,h)==yaw[v+1][h+1],"original relative yaw");
  }
  System.out.println("PASS: compiled production Dodgemaster window; hurt/manual/automatic/reset boundaries, zero-stamina behavior and all nine movement inputs.");
 }
}
