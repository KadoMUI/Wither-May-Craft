"""Compile the actual registration method against the generic contract in build(4).log.
This small API fixture tests Java inference, not complete Forge/EF compatibility.
The previous broken assignment is a negative control and must fail compilation.
"""
from pathlib import Path
import subprocess,tempfile
r=Path(__file__).resolve().parents[1]
source=(r/'src/main/java/com/voidjam/wmc/port/epicfight/redqueen/RedQueenSkills.java').read_text()
method=source[source.index(' public static void register('):source.rindex('\n}')]
prefix='''import java.util.function.Function;
public class RegistrationFixture {
 static class Skill {}
 static class SkillBuilder<S extends Skill> {
  Object category;
  public SkillBuilder<S> setCategory(Object category) { this.category=category; return this; }
 }
 static class DodgeSkill extends Skill {
  static class Builder extends SkillBuilder<DodgeSkill> {
   Object[] animations;
   public Builder setAnimations(Object... animations) { this.animations=animations; return this; }
  }
  static Builder createDodgeBuilder() { return new Builder(); }
 }
 static class DodgeMasterSkill extends DodgeSkill {
  final DodgeSkill.Builder builder;
  DodgeMasterSkill(DodgeSkill.Builder builder) { this.builder=builder; }
 }
 static class SkillCategories { static final Object WEAPON_PASSIVE=new Object(); }
 static class Worker {
  // Exact type-variable bounds reported by the real compiler in build(4).log.
  public <S extends Skill,B extends SkillBuilder<S>> S build(String name,Function<B,S> factory,B builder) {
   return factory.apply(builder);
  }
 }
 static class SkillBuildEvent { Worker createRegistryWorker(String namespace) { return new Worker(); } }
 static final Object BACK=new Object(),RIGHT=new Object(),LEFT=new Object();
 static DodgeMasterSkill DODGEMASTER;
'''
suffix='''
 public static void main(String[] args) {
  register(new SkillBuildEvent());
  if(DODGEMASTER==null || DODGEMASTER.builder.category!=SkillCategories.WEAPON_PASSIVE)
   throw new AssertionError("Concrete factory result and passive category");
  var animations=DODGEMASTER.builder.animations;
  if(animations.length!=4 || animations[0]!=BACK || animations[1]!=BACK || animations[2]!=RIGHT || animations[3]!=LEFT)
   throw new AssertionError("Original animation order");
 }
}
'''
with tempfile.TemporaryDirectory() as temporary:
 directory=Path(temporary);fixture=directory/'RegistrationFixture.java'
 fixture.write_text(prefix+method+suffix)
 cmd=['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temporary,str(fixture)]
 result=subprocess.run(cmd,text=True,capture_output=True)
 assert result.returncode==0,result.stderr
 subprocess.run(['java','-cp',temporary,'RegistrationFixture'],check=True)
 broken=method.replace('(DodgeMasterSkill)event.createRegistryWorker("wmc").<DodgeSkill,DodgeSkill.Builder>build(',
                       'event.createRegistryWorker("wmc").build(')
 assert broken!=method,'Negative control must reconstruct the failed assignment'
 fixture.write_text(prefix+broken+suffix)
 result=subprocess.run(cmd,text=True,capture_output=True)
 assert result.returncode!=0 and 'incompatible bounds' in result.stderr,result.stderr
print('PASS: actual registration method compiles against reported generic contract; factory/category/animation order retained; previous assignment fails the negative control.')
print('Focused Java type-contract fixture, not a full Forge build.')
