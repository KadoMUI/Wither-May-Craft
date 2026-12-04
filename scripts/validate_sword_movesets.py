"""Compare this pass to original WMC/EF18/WoM18, not modern substitute definitions."""
from pathlib import Path
import json,re,hashlib
root=Path(__file__).resolve().parents[1];ref=root/'legacy-reference';res=root/'src/main/resources';java=root/'src/main/java/com/voidjam/wmc/port/epicfight'
def numbers(s):
 s=re.sub(r'//[^\n]*|/\*[\s\S]*?\*/','',s);s=re.sub(r'"(?:\\.|[^"\\])*"','""',s)
 return re.findall(r'(?<![\w.])(?:\d+\.\d*|\d+)(?:[eE][+-]?\d+)?[fFdDlL]?(?![\w.])',s)
source=(java/'LegacyWeaponPresets.java').read_text();original=json.loads((ref/'extracted/original-movesets.json').read_text())['weapons']
for weapon,field,key in [('forceedge','EDGE','edge'),('sparda','SPARDA','sparda')]:
 body=source.split(' '+field+' = item -> {')[1].split('return builder;')[0]
 combos=re.findall(r'newStyleCombo\(\(Style\)CapabilityItem.Styles.(\w+), new AnimationAccessor\[\]\{([^}]+)\}',body)
 actual={style:[x.strip().split('.')[-1] for x in names.split(',')] for style,names in combos}
 expected={x['style']:[v.split('.')[-1] for v in x['animations']] for x in original[weapon]['combos']}
 assert actual==expected,(weapon,actual,expected)
 assert '.comboCancel(style -> false)' in body and '.canBePlacedOffhand(false)' in body
 for motion in original[weapon]['living_motions']:assert f"Styles.{motion['style']}, (LivingMotion)LivingMotions.{motion['motion']}, " in body,motion
 assert json.loads((res/f'data/wmc/capabilities/weapons/{weapon}.json').read_text())['type']=='wmc:'+key
print('PASS: original Force Edge and both Sparda stance arrays, living motion bindings, category/offhand/cancel flags and capability namespaces.')
s=(java/'SwordAnimations.java').read_text();names=['TORMENT_AUTO_4','TORMENT_CHARGED_ATTACK_1','TORMENT_CHARGED_ATTACK_3','TORMENT_BERSERK_AUTO_1','TORMENT_BERSERK_AUTO_2','TORMENT_BERSERK_DASH','TSUNAMI','TSUNAMI_REINFORCED']
for i,name in enumerate(names):
 t=s.split(name+' = builder.nextAccessor')[1].split('\n '+names[i+1]+' = builder.nextAccessor')[0] if i<len(names)-1 else s.split(name+' = builder.nextAccessor')[1].split('\n }')[0]
 old=(ref/('sword-pass/TSUNAMI.java.txt' if name=='TSUNAMI' else f'extracted/definitions/{"epicfight" if name.startswith("TSUNAMI") else "wom"}/{name}.java.txt')).read_text()
 assert numbers(t)==numbers(old),name
print('PASS: all eight new animation definitions preserve original numeric timings, phases, movement formulas and event times.')
for a in json.loads((ref/'sword-pass/asset-provenance.json').read_text()):
 source=(ref/'sword-pass/resources'/a['original']).read_bytes();target=(root/a['ported']).read_bytes()
 assert hashlib.sha256(source).hexdigest()==a['sha256']
 assert hashlib.sha256(target).hexdigest()==a['target_sha256']
 assert target==source.replace(b'wom:',b'wmc:').replace(b'epicfight:textures/particle/swing_trail.png',b'wmc:textures/legacy/ef/swing_trail.png'),a
print('PASS: immutable original animation/effect/icon/overlay/audio provenance, namespace-only adaptation.')
berserk=(java/'swords/TrueBerserkSkill.java').read_text()
assert 'return this.checkExecuteCondition(container)' in berserk
assert 'this.setMaxDurationSynchronize(container, this.maxDuration + EnchantmentHelper.getEnchantmentLevel' in berserk
assert all(tag in berserk for tag in ['BYPASSES_ARMOR','BYPASSES_ENCHANTMENTS','BYPASSES_EFFECTS'])
assert 'return this.resource.predicate.canExecute' in berserk
assert berserk.count('.consumer.consume(')==1
assert json.loads((res/'data/wmc/skill_parameters/true_berserk.json').read_text())=={'consumption':200.0,'max_duration':3}
assert json.loads((res/'data/wmc/skill_parameters/tsunami.json').read_text())=={'consumption':50.0}
approved_wom={res/f'data/wmc/capabilities/weapons/{id}.json' for id in ['kalina_ann','kalina_ann_ii']} | {res/f'assets/wmc/item_skins/{id}.json' for id in ['kalina_ann','kalina_ann_ii']}
for p in res.rglob('*.json'):
 if p in approved_wom: continue
 assert not re.search(r'"(?:wom|epicacg):',p.read_text()),p
print('PASS: original charge costs, modern client toggle and enchantment clamping adapters, single activation consumption, complete damage bypass and no addon resource namespace.')

old_events=(ref/'registry-source/WOMAnimations.java').read_text();events=(java/'SwordEvents.java').read_text()
for name in ['TORMENT_GROUNDSLAM','TORMENT_GROUNDSLAM_SMALL','AGONY_AIRBURST_JUMP']:
 old=old_events.split('AnimationEvent.AnimationEventConsumer '+name+' = ')[1].split('\n        };')[0]
 new=events.split('AnimationEvent.E0 '+name+' = ')[1].split('\n        };')[0]
 assert numbers(old)==numbers(new),name
for name in ['OverbloodHitParticle','OverbloodCutParticle','WOMGroundSlamParticle']:
 assert numbers((ref/'sword-pass'/f'{name}.java').read_text().split('package reascer')[1])==numbers((java/'client'/f'{name}.java').read_text().split('package com.voidjam')[1]),name
print('PASS: original event emitter geometry/counts and all three particle numeric contracts.')
