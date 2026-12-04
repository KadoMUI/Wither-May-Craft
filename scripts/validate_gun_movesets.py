"""Compare firearm bindings and resources with the recovered WMC/WoM originals."""
from pathlib import Path
import json,re,hashlib
root=Path(__file__).resolve().parents[1]
ref=root/'legacy-reference'
original=json.loads((ref/'extracted/original-movesets.json').read_text())['weapons']
s=(root/'src/main/java/com/voidjam/wmc/port/epicfight/LegacyWeaponPresets.java').read_text()
for weapon,field,namespace in [('bluerose','ROSE','blue_rose'),('coyote','COYOTE','coyote'),('rpg','RPG','notkalina')]:
 body=s.split(' '+field+' = item -> {')[1].split('return builder;')[0]
 actual={style:[x.strip().split('.')[-1] for x in names.split(',')] for style,names in re.findall(r'newStyleCombo\(\(Style\)CapabilityItem.Styles.(\w+), new AnimationAccessor\[\]\{([^}]+)\}',body)}
 expected={v['style']:[x.split('.')[-1] for x in v['animations']] for v in original[weapon]['combos']}
 assert actual==expected,(weapon,actual,expected)
 for v in original[weapon]['living_motions']:
  target=v['animation'].split('.')[-1]
  assert re.search(r'Styles\.'+v['style']+r', \(LivingMotion\)LivingMotions\.'+v['motion']+r', \w+\.'+target+r'\)',body),v
 assert '.category((WeaponCategory)CapabilityItem.WeaponCategories.FIST)' in body
 assert '.styleProvider(playerpatch -> CapabilityItem.Styles.TWO_HAND)' in body
 assert '.collider(LegacyColliders.PUNCH)' in body
 assert '.comboCancel(style -> false)' in body and '.canBePlacedOffhand(false)' in body
 assert '.innateSkill(' not in body and '.passiveSkill(' not in body
 assert f'new ResourceLocation("wmc", "{namespace}"), {field}' in s
 old=json.loads((ref/f'guns-pass/resources/data/wmc/capabilities/weapons/{weapon}.json').read_text())
 new=json.loads((root/f'src/main/resources/data/wmc/capabilities/weapons/{weapon}.json').read_text())
 old['type']='wmc:'+namespace
 assert old==new,(weapon,old,new)
clip='biped/skill/enderblaster_onehand_shoot_3.json'
a=(ref/'extracted/resources/assets/wom/animmodels/animations'/clip).read_bytes()
b=(root/'src/main/resources/assets/wmc/animmodels/animations/legacy'/clip).read_bytes()
assert a==b
print('PASS: all original Blue Rose/Coyote/RPG ground, dash, air, mount, living motions, category, stance, collider, offhand/cancel rules and capability attributes preserved; charged laser clip byte-identical.')
print('Runtime build, registered capability tests and visual laser parity remain unverified in this pass.')
