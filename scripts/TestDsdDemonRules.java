import com.voidjam.wmc.port.vergil.*;
public class TestDsdDemonRules {
 static void check(boolean value,String why){if(!value)throw new AssertionError(why);}
 static void move(String previous,int input,boolean ground,float stamina,String expected){var m=DsdDemonRules.choose(previous,input,ground,stamina);check(m!=null&&m.id().equals(expected),previous+" input "+input+" => "+expected);}
 public static void main(String[] args){
  move("Yamato_root",1,true,20,"v11");move("v11",1,true,20,"v12");move("v12",1,true,20,"v13");move("v13",1,true,20,"v11");
  move("Yamato_root",1,false,20,"v16");move("v11",1,false,20,"v16");
  move("Yamato_root",3,true,3,"v14");check(DsdDemonRules.choose("Yamato_root",3,true,2.99F)==null,"Native Volcano three-stamina prerequisite");
  move("Yamato_root",3,false,20,"v18");move("v18",3,false,0,"v19");move("v18",3,true,0,"v19");
  move("v11",13,true,20,"v14");move("v13",13,true,20,"v11");
  move("Volcano_hold",1,true,20,"v11");move("v19",1,true,20,"v11");
  check(!DsdDemonRules.charge("v14",.69F,true,true,4)&&!DsdDemonRules.charge("v14",.7F,true,true,3),"Charge boundaries");
  check(DsdDemonRules.charge("v14",.7F,true,true,4)&&!DsdDemonRules.charge("v14",.7F,false,true,4)&&!DsdDemonRules.charge("v14",.7F,true,false,4),"Charge requires held mode plus native four-tick special hold");
  check(DsdDemonRules.bounce("v16",true,false)&&!DsdDemonRules.bounce("v16",true,true)&&!DsdDemonRules.bounce("v16",false,false)&&!DsdDemonRules.bounce("v11",true,false),"Killer Bee bounce only after releasing Demon and actual contact");
  check(DsdDemonRules.choose("Yamato_root",1,false,false,20)==null,"Strict native airborne condition can reject a shallow jump");
  check(DsdDemonRules.choose("Yamato_root",3,false,false,20).id().equals("v14"),"Any-state Volcano remains valid without strict airborne eligibility");
  check(DsdDemonRules.fresh(20,0)&&!DsdDemonRules.fresh(21,0),"Lost input expires");
  for(String id:DsdDemonRules.ATTACKS)check(YamatoRepertoire.get(id)!=null,"Native registered graph move "+id);
  check(YamatoRepertoire.get("v11").damage()==2&&YamatoRepertoire.get("v12").damage()==2.5F&&YamatoRepertoire.get("v13").damage()==3,"Native primary damage factors");
  System.out.println("PASS: DSD native Demon chain, air/ground/special priorities, stamina, charge/release-hit boundaries and stale-input expiry.");
 }
}
