"""Audit full native action coverage against supplied Nightfall bytecode."""
from pathlib import Path
import json,re
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port/vergil';ref=r/'legacy-reference/vergil-pass/nightfall'
resolver=(j/'YamatoNativeAnimations.java').read_text();patch=(j/'VergilPatch.java').read_text();catalog=(j/'YamatoRepertoire.java').read_text()
for cls,pattern in [('EFNYamatoAnimations','YAMATO_'),('EFNDodgeAnimations','YAMATO_STEP_')]:
 native=(ref/('gameasset.animations.'+cls+'.txt')).read_text()
 fields=set(re.findall(r'public static [^\n]*AnimationAccessor[^\n]* ('+pattern+r'\w+);',native))
 used=set(re.findall(cls+r'\.('+pattern+r'\w+)',resolver+patch))
 assert fields<=used,(cls,fields-used)
 assert used<=fields,(cls,used-fields)
assert 'EFNAnimations.DMC5_V_JC' in resolver
source=json.loads((r/'legacy-reference/vergil-pass/yamato-graph.json').read_text())
assert len(source['nodes'])==35
for node in source['nodes']:
 line=next(l for l in catalog.splitlines() if 'moves.put("'+node['id']+'"' in l)
 assert '"'+node['animation']+'"' in line
 assert str(node['damage'])+'F' in line and str(node['convert'])+'F' in line
 for event in node['events']:
  assert '"'+event['kind']+'"' in line
  assert 'case "'+event['kind']+'"' in patch or ', "'+event['kind']+'" ->' in patch
for token in ['4, 5, 2, 1','5, 5, 2, 2','7, 1, 5','{{1, 0}, {3, .8}, {4, 1.6}, {3, 2.5}}','ultimateCooldown = 1200','pendingEchoMove = selected','!original.isEcho() && move.id().equals("Judgement_Cut")','result.resultType.dealtDamage()', 'new SummonedSwordEntity_In(original, target, 1.6F, Vec3.ZERO)', 'new SummonedSwordEntity_Out(original, 1.6F, Vec3.ZERO)', 'swords.markForRemoval()']:
 assert token in patch,token
params=json.loads((ref/'judgementcutend-parameters.json').read_text());assert params['cooldown']==1200
assert 'ticks <= 7' in catalog and 'ticks <= 13' in catalog
assert 'new AttackAnimation' not in patch+resolver
print('PASS: every native Yamato attack/living accessor, six dodge accessors and Judgement Cut End bound; 35 graph variants; native damage/offset/event names, sword formation constants, 7/13 charge boundaries and 1200-tick ultimate cooldown.')
print('This is source coverage, not runtime or complete player-passive parity evidence.')
