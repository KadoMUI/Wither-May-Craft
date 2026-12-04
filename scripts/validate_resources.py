"""Check resource closure and legacy player-Yamato exclusion; Nightfall boss use is allowed."""
import json
from pathlib import Path
import re
import tomllib

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / 'src/main/resources'
SOURCE = (ROOT / 'src/main/java/com/voidjam/wmc/port/WMCContentPort.java').read_text()
ITEMS = set(re.findall(r'(?:weapon|armor|firearm|ITEMS\.register)\("([a-z_]+)"', SOURCE))
errors = []
# GeckoLib enumerates every JSON under assets/<namespace>/geo, including
# animation exports. WMC consumes generated meshes and binaries instead.
for geo_path in (RES / 'assets').glob('*/geo'):
    if any(geo_path.rglob('*.json')):
        errors.append(f'Authoring JSON in runtime geometry scan path: {geo_path.relative_to(RES)}')

def check(location, kind='', suffix=''):
    namespace, name = location.split(':', 1) if ':' in location else ('minecraft', location)
    if namespace != 'wmc' or name.startswith('#'):
        return
    path = RES / 'assets' / namespace / kind / (name + suffix)
    if not path.is_file():
        errors.append(f'Missing resource: {path.relative_to(RES)}')

def walk(obj):
    if isinstance(obj, dict):
        for key, value in obj.items():
            if key == 'textures':
                for texture in value.values():
                    if not texture.startswith('#'):
                        check(texture, 'textures', '.png')
            elif key in ('model', 'mtl_override'):
                check(value)
            elif key == 'parent':
                check(value, 'models', '.json')
            else:
                walk(value)
        if obj.get('loader') == 'forge:separate-perspective' or 'flip-v' in obj or 'materialLibraryOverride' in obj:
            errors.append('Legacy Forge model-loader key remains')
    elif isinstance(obj, list):
        for entry in obj:
            walk(entry)

for path in RES.rglob('*.json'):
    obj = json.loads(path.read_text())
    if 'models' in path.parts:
        walk(obj)
    relative = path.relative_to(RES).parts
    if len(relative) >= 4 and relative[0] == 'data' and relative[2] == 'recipes':
        for ingredient in list(obj.get('key', {}).values()) + [obj['result']]:
            item = ingredient.get('item', '')
            if item.startswith('wmc:') and item.split(':')[1] not in ITEMS:
                errors.append(f'Unregistered recipe item: {item}')
    if 'weapons' in path.parts:
        if path.stem not in ITEMS or obj['type'] not in ('epicfight:longsword', 'epicfight:greatsword') and not (obj['type'] == {'forceedge':'wmc:edge','sparda':'wmc:sparda','redqueen':'wmc:redqueen_solar','rebellion':'wmc:rebellion','ivory':'wmc:ebony_and_ivory','ebony':'wmc:ebony_and_ivory','bluerose':'wmc:blue_rose','rpg':'wmc:notkalina','coyote':'wmc:coyote','devil_sword_dante':'wmc:rebellion','kalina_ann':'wom:napoleon','kalina_ann_ii':'wom:napoleon'}.get(path.stem)):
            errors.append(f'Invalid weapon capability: {path.name}')
for path in RES.rglob('*.obj'):
    for material in re.findall(r'^mtllib\s+(.+)$', path.read_text(), re.M):
        if not (path.parent / material.strip()).is_file():
            errors.append(f'Missing OBJ material: {material}')
for path in RES.rglob('*.mtl'):
    for texture in re.findall(r'^map_Kd\s+(.+)$', path.read_text(), re.M):
        texture = texture.strip()
        if not texture.startswith('#'):
            check(texture.removesuffix('.png'), 'textures', '.png')
for item in ITEMS:
    if not (RES / f'assets/wmc/models/item/{item}.json').is_file():
        errors.append(f'Missing item model: {item}')
for path in RES.rglob('*'):
    if 'yamato' in path.name.lower():
        errors.append(f'Yamato resource included: {path}')
for path in (ROOT / 'src/main').rglob('*'):
    boss_java = path.suffix == '.java' and 'vergil' in path.parts
    content = path.read_text() if path.is_file() and path.suffix in ('.java', '.json', '.mtl', '.obj') else ''
    # Only this existing Vergil gear-initialization call is allowed in the NPC challenge item.
    if path == ROOT / 'src/main/java/com/voidjam/wmc/port/boss/BossChallengeItem.java':
        content = content.replace('  if(mob instanceof com.voidjam.wmc.port.vergil.VergilEntity boss)boss.equipYamato();', '')
    if path == ROOT / 'src/main/java/com/voidjam/wmc/port/finalboss/FinalBossEntity.java':
        content = content.replace('EFNItem.YAMATO_DMC.get()', '')
    if path.suffix in ('.java', '.json', '.mtl', '.obj') and not boss_java and 'yamato' in content.lower():
        errors.append(f'Yamato runtime reference: {path}')
tomllib.loads((RES / 'META-INF/mods.toml').read_text())
json.loads((RES / 'pack.mcmeta').read_text())
lang = json.loads((RES / 'assets/wmc/lang/en_us.json').read_text())
for item in ITEMS:
    if f'item.wmc.{item}' not in lang:
        errors.append(f'Missing item translation: {item}')
if errors:
    raise SystemExit('\n'.join(errors))
print(f'PASS: {len(ITEMS)} items; models, OBJ materials, textures, recipes, metadata, translations and legacy player-Yamato exclusion verified; Nightfall boss bindings audited separately.')
