"""Verify the selected replacement's source/data contract, not client visual parity."""
from pathlib import Path
import hashlib,json
r=Path(__file__).resolve().parents[1];ref=r/'legacy-reference/solar-special'
for a in json.loads((ref/'ported-assets.json').read_text()):
 assert hashlib.sha256((r/a['ported']).read_bytes()).hexdigest()==a['sha256'],a['ported']
s=(r/'src/main/java/com/voidjam/wmc/port/epicfight/solar/RedQueenSolarSpecial.java').read_text()
for token in ['new OBBCollider(7.0,7.0,7.0,0.0,0.0,0.0)','new SolarBraseroAnimation(0.3f','new AttackAnimation.Phase(0.0f,0.45f,0.65f,1.0f,Float.MAX_VALUE','IMPACT_MODIFIER,ValueModifier.multiplier(4.0f)','MAX_STRIKES_MODIFIER,ValueModifier.multiplier(4.0f)','STUN_TYPE,StunType.HOLD','BASIS_ATTACK_SPEED,1.2f','FIXED_MOVE_DISTANCE,true']:
 assert token in s,token
res=r/'src/main/resources'
assert json.loads((res/'data/wmc/capabilities/weapons/redqueen.json').read_text())['type']=='wmc:redqueen_solar'
assert json.loads((res/'data/wmc/skill_parameters/redqueen_solar_brasero.json').read_text())=={'consumption':50.0}
old=json.loads((r/'legacy-reference/extracted/original-movesets.json').read_text())
effective=json.loads((r/'legacy-reference/effective-movesets.json').read_text())
# Authorization changes the selected innate only; original records remain untouched.
for weapon in old["weapons"]:
 if weapon != "redqueen": assert effective["weapons"][weapon] == old["weapons"][weapon]
for key in ["combos", "passive_skills", "collider", "living_motion_modifiers"]:
 if key in old["weapons"]["redqueen"]: assert effective["weapons"]["redqueen"][key] == old["weapons"]["redqueen"][key]
assert all(x["skill"]=="RedQueenSolarSpecial.SKILL" for x in effective["weapons"]["redqueen"]["innate_skills"])
assert len(json.loads((ref/'ported-assets.json').read_text()))==9
assert (res/'assets/wmc/textures/gui/skills/weapon_innate/redqueen_solar_brasero.png').is_file()
registration=(r/'src/main/java/com/voidjam/wmc/port/WMCContentPort.java').read_text()
assert 'RedQueenSolarSpecial::skills' in registration and 'LegacyACGSkill::register' not in registration
assert 'LegacyACGAnimations.register' not in (r/'src/main/java/com/voidjam/wmc/port/epicfight/LegacyLivingAnimations.java').read_text()
print('PASS: Brasero phase/property/collider contract; nine unchanged WoM assets; Red Queen binding, cost 50, and retired ACG registration.')
print('Thermal/passive variants intentionally excluded. Client parity remains unverified.')
