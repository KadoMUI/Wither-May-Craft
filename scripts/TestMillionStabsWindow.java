import com.voidjam.wmc.port.epicfight.heartpiercer.MillionStabsWindow;
public class TestMillionStabsWindow {
 static void check(boolean ok) { if(!ok) throw new AssertionError(); }
 public static void main(String[] args) {
  var w=new MillionStabsWindow(10);check(!w.canLoop(11));check(!w.hasMashed());check(!w.stingerWaitExpired(31));w.reachedStinger(32);check(!w.stingerWaitExpired(43));check(w.stingerWaitExpired(44));
  check(w.releaseStingerOnce()&&!w.releaseStingerOnce());check(w.releaseStabsOnce()&&!w.releaseStabsOnce());
  double distance=0;for(int i=0;i<20;i++)distance+=MillionStabsWindow.slideDistance(i*.05f,(i+1)*.05f);
  check(Math.abs(distance-5)<.0001);check(MillionStabsWindow.slideDistance(.66f,.38f)==0);
  for(int i=0;i<5;i++)check(w.groundedOrBriefAirborne(false));check(!w.groundedOrBriefAirborne(false));check(w.groundedOrBriefAirborne(true));
  check(!w.click(10));check(w.click(11));check(w.hasMashed());check(w.canLoop(11));
  check(w.canLoop(18));check(!w.canLoop(19));
  for(int t=12;t<110;t++) w.click(t);
  check(w.canLoop(109));check(w.expired(110));check(!w.canLoop(110));check(!w.click(110));
  var released=new MillionStabsWindow(0);released.click(1);released.release();check(!released.canLoop(2));
  check(!released.click(2));
  var ended=new MillionStabsWindow(0);ended.click(1);ended.finish();check(!ended.canLoop(2));check(!ended.click(2));
  System.out.println("PASS: initial click cannot sustain; duplicate throttling, mash freshness, release, interruption and exact 100-tick ceiling.");
 }
}
