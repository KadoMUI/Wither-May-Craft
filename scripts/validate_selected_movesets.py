"""Audit original texture/model closure and selected bindings against recovered originals."""
from pathlib import Path
import json,hashlib,re
root=Path(__file__).resolve().parents[1];res=root/'src/main/resources';ref=root/'legacy-reference'
for asset in json.loads((ref/'rebellion-combat-assets.json').read_text()):
 source=(ref/'extracted/resources'/asset['original']).read_bytes();target=(root/asset['ported']).read_bytes()
 assert hashlib.sha256(source).hexdigest()==asset['sha256']
 assert hashlib.sha256(target).hexdigest()==asset['target_sha256']
 assert target==source.replace(b'wom:textures/particle/agony/weapon_trail/thrust.png',b'wmc:textures/particle/agony/weapon_trail/thrust.png')
for asset in json.loads((ref/'moveset-pass/asset-provenance.json').read_text()):
 assert hashlib.sha256((root/asset['target']).read_bytes()).hexdigest()==asset['sha256'],asset['target']
source=(root/'src/main/java/com/voidjam/wmc/port/epicfight/LegacyWeaponPresets.java').read_text()
original=json.loads((ref/'extracted/original-movesets.json').read_text())['weapons']
for weapon,field in [('ivory','ENI'),('rebellion','REBELLION')]:
 body=source.split(' '+field+' = item -> {')[1].split('return builder;')[0]
 combos=re.findall(r'newStyleCombo\(\(Style\)CapabilityItem.Styles.(\w+), new AnimationAccessor\[\]\{([^}]+)\}',body)
 actual={style:[x.strip().split('.')[-1] for x in names.split(',')] for style,names in combos}
 expected={x['style']:[v.split('.')[-1] for v in x['animations']] for x in original[weapon]['combos']}
 assert actual==expected,(weapon,actual,expected)
 assert '.comboCancel(style -> false)' in body and '.canBePlacedOffhand(false)' in body
 for motion in original[weapon]['living_motions']:
  assert f"Styles.{motion['style']}, (LivingMotion)LivingMotions.{motion['motion']}, " in body,motion
# Textures must resolve independently of the removed addon.
for p in res.rglob('*.json'):
 for location in re.findall(r'"texture_path"\s*:\s*"([^"]+)"',p.read_text()):
  namespace,path=location.split(':')
  assert namespace!='epicacg',(p,location)
  if namespace=='wom':assert p.name in ('kalina_ann.json','kalina_ann_ii.json') and p.parent==res/'assets/wmc/item_skins' and location=='wom:textures/particle/staff/weapon_trail/basic.png',(p,location)
  if namespace=='wmc':assert (res/'assets/wmc'/path).exists(),(p,location)
print('PASS: original Ivory and both Rebellion ordered combos, living bindings, offhand/cancel rules, original clips and texture/effect provenance; only reviewed native Napoleon trail references.')

# Compare all numeric phases, movement formulas and event times to the original definitions.
def numbers(text):
 text=re.sub(r'"(?:\\.|[^"\\])*"','""',text)
 return re.findall(r'(?<![\w.])(?:\d+\.\d*|\d+)(?:[eE][+-]?\d+)?[fFdDlL]?(?![\w.])',text)
animations=(root/'src/main/java/com/voidjam/wmc/port/epicfight/RebellionAnimations.java').read_text()
for name in ['AGONY_AUTO_4','RUINE_AUTO_4','RUINE_PLUNDER','RUINE_EXPIATION','RUINE_REDEMPTION']:
 port=animations.split(name+' = builder.nextAccessor')[1].split('\n RUINE_')[0].split('\n }')[0]
 old=(ref/f'extracted/definitions/wom/{name}.java.txt').read_text()
 assert numbers(port)==numbers(old),name
print('PASS: all five added attacks preserve original numeric phases, movement formulas and event times.')

# 1.19.3+ block/item atlases need the original plural items directory explicitly.
atlas=json.loads((res/'assets/minecraft/atlases/blocks.json').read_text())
assert {'type':'minecraft:directory','source':'items','prefix':'items/'} in atlas['sources']
print('PASS: modern item atlas includes the unchanged original textures/items directory.')

material=json.loads((ref/'moveset-pass/forceedge-material-adaptation.json').read_text())
p=root/material['target'];assert hashlib.sha256(p.read_bytes()).hexdigest()==material['target_sha256']
assert p.read_text().count('map_Kd forge:white')==2
print('PASS: both Force Edge untextured materials preserve Forge 1.18 white fallback explicitly.')
