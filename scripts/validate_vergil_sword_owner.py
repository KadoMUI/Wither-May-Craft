"""Compile and execute the actual owner adapter with isolated API fixtures."""
from pathlib import Path
import json, subprocess, tempfile
root=Path(__file__).resolve().parents[1]
mixin=root/'src/main/java/com/voidjam/wmc/port/mixin/VergilSummonedSwordOwnerMixin.java'
assert 'VergilSummonedSwordOwnerMixin' in json.loads((root/'src/main/resources/wmc.mixins.json').read_text())['mixins']
reference=(root/'legacy-reference/vergil-sword-owner-fix/SummonedSwordPatch_In.txt').read_text()
assert 'class yesman/epicfight/world/capabilities/entitypatch/player/ServerPlayerPatch' in reference
assert 'LivingEntityPatch.attack:' in reference
fixtures={
'net.minecraft.world.entity.Entity':'public class Entity {}',
'net.minecraft.world.InteractionHand':'public enum InteractionHand { MAIN_HAND, OFF_HAND }',
'yesman.epicfight.world.damagesource.EpicFightDamageSource':'public class EpicFightDamageSource {}',
'yesman.epicfight.api.utils.AttackResult':'public class AttackResult { public static AttackResult missed(float damage) { return new AttackResult(); } }',
'yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch':'''public class LivingEntityPatch { public int calls; public Object source, target, hand; public final yesman.epicfight.api.utils.AttackResult result=new yesman.epicfight.api.utils.AttackResult(); public yesman.epicfight.api.utils.AttackResult attack(yesman.epicfight.world.damagesource.EpicFightDamageSource s, net.minecraft.world.entity.Entity t, net.minecraft.world.InteractionHand h) {calls++;source=s;target=t;hand=h;return result;} }''',
'com.voidjam.wmc.port.vergil.VergilPatch':'public class VergilPatch extends yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch {}',
'com.merlin204.avalon.entity.vfx.VFXEntityPatch':'''public class VFXEntityPatch<T> { public T original; public yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch ownerPatch; public boolean ownerAttack=true; protected yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch getOwnerPatch(){return ownerPatch;} protected boolean shouldUseOwnerAttack(){return ownerAttack;} }''',
'org.spongepowered.asm.mixin.Mixin':'public @interface Mixin { String[] targets(); boolean remap(); }',
'org.spongepowered.asm.mixin.Pseudo':'public @interface Pseudo {}',
'org.spongepowered.asm.mixin.injection.At':'public @interface At { String value(); }',
'org.spongepowered.asm.mixin.injection.Inject':'public @interface Inject { String method(); At at(); boolean cancellable(); int require(); boolean remap(); }',
'org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable':'public class CallbackInfoReturnable<T> { public boolean cancelled; public T result; public void setReturnValue(T r){cancelled=true;result=r;} }',
}
for name in ['SummonedSwordEntity_In','BlastSummonedSwordEntity']:
 fixtures['com.hm.efn.entity.effect.'+name]='public class '+name+' extends net.minecraft.world.entity.Entity { public net.minecraft.world.entity.Entity owner; public net.minecraft.world.entity.Entity getOwner(){return owner;} }'
fixtures['com.voidjam.wmc.port.mixin.OwnerAdapterTest']='''
import com.hm.efn.entity.effect.*;
import com.voidjam.wmc.port.vergil.VergilPatch;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.api.utils.AttackResult;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
public class OwnerAdapterTest extends VergilSummonedSwordOwnerMixin {
 static void check(boolean b) {if(!b)throw new AssertionError();}
 CallbackInfoReturnable<AttackResult> run(Entity target, EpicFightDamageSource source) throws Exception {
  var cb=new CallbackInfoReturnable<AttackResult>();
  var method=VergilSummonedSwordOwnerMixin.class.getDeclaredMethod("wmc$vergilOwnerAttack",EpicFightDamageSource.class,Entity.class,InteractionHand.class,CallbackInfoReturnable.class);
  method.setAccessible(true);method.invoke(this,source,target,InteractionHand.OFF_HAND,cb);return cb;
 }
 public static void main(String[] args) throws Exception {
  var adapter=new OwnerAdapterTest();adapter.original=new SummonedSwordEntity_In();
  var boss=new Entity();adapter.original.owner=boss;var patch=new VergilPatch();adapter.ownerPatch=patch;
  var source=new EpicFightDamageSource();var target=new Entity();var cb=adapter.run(target,source);
  check(cb.cancelled && cb.result==patch.result && patch.calls==1 && patch.source==source && patch.target==target && patch.hand==InteractionHand.OFF_HAND);
  var in=new SummonedSwordEntity_In();in.owner=boss;var blast=new BlastSummonedSwordEntity();blast.owner=boss;
  for(var excluded:new Entity[]{boss,in,blast}){check(adapter.run(excluded,source).cancelled);check(patch.calls==1);}
  in.owner=new Entity();adapter.run(in,source);check(patch.calls==2);
  blast.owner=new Entity();adapter.run(blast,source);check(patch.calls==3);
  adapter.ownerAttack=false;check(!adapter.run(target,source).cancelled);check(patch.calls==3);
  adapter.ownerAttack=true;adapter.ownerPatch=new LivingEntityPatch();check(!adapter.run(target,source).cancelled);
  adapter.ownerPatch=null;check(!adapter.run(target,source).cancelled);
  System.out.println("PASS: actual mixin handler delegates Vergil attacks unchanged, excludes native friendly targets and preserves other-owner, missing-owner and disabled-owner-attack paths.");
 }
}'''
with tempfile.TemporaryDirectory() as directory:
 temp=Path(directory);files=[]
 for name,body in fixtures.items():
  package,klass=name.rsplit('.',1);p=temp/(name.replace('.','/')+'.java');p.parent.mkdir(parents=True,exist_ok=True);p.write_text('package '+package+';\n'+body);files.append(str(p))
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',str(temp),str(mixin),*files],check=True)
 subprocess.run(['java','-cp',str(temp),'com.voidjam.wmc.port.mixin.OwnerAdapterTest'],check=True)
print('Pinned Nightfall bytecode contract and common-side registration verified. Full Forge/Mixin integration remains unverified.')
