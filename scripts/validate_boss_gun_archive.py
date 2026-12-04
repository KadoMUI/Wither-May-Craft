"""Ensure this fix changes only its reviewed files relative to the prior checkpoint."""
from pathlib import Path
import sys,zipfile,hashlib
r=Path(__file__).resolve().parents[1]
baseline=Path(sys.argv[1]) if len(sys.argv)>1 else r.parents[2]/'OCC-0.13.22-DSD-CTRL-Right-Click-Judgement-Cut-Source.zip'
assert hashlib.sha256(baseline.read_bytes()).hexdigest()=='e5dc4569bbd9c4bc410bb9d93d9e2450fa2d930040ae25c2c87151cef3064293','Wrong baseline bytes'
allowed=set('''CURRENT_SOURCE_README.txt
DANTE_BOSS.md
NERO_BOSS.md
README.md
SELECTED_MOVESETS.md
BOSS_GUN_FIXES.md
scripts/TestDanteCombatState.java
scripts/validate_dante.py
scripts/validate_enderblaster_input.py
scripts/validate_nero.py
scripts/validate_resources.py
scripts/validate_boss_gun_fixes.py
scripts/validate_boss_gun_archive.py
src/main/java/com/voidjam/wmc/port/dante/DanteCombatState.java
src/main/java/com/voidjam/wmc/port/dante/DantePatch.java
src/main/java/com/voidjam/wmc/port/epicfight/EnderblasterFireInput.java
src/main/java/com/voidjam/wmc/port/epicfight/client/EbonyIvoryRenderer.java
src/main/java/com/voidjam/wmc/port/nero/DevilBringer.java
src/main/java/com/voidjam/wmc/port/nero/DevilBringerPull.java
src/main/java/com/voidjam/wmc/port/epicfight/EbonyIvoryCombo.java
src/main/java/com/voidjam/wmc/port/epicfight/EbonyIvoryAttackInput.java
src/main/resources/assets/wmc/item_skins/ebony.json
src/main/resources/data/wmc/capabilities/weapons/ebony.json'''.splitlines())
with zipfile.ZipFile(baseline) as z:
 assert z.testzip() is None
 previous={n.removeprefix('wmc-port/'):z.read(n) for n in z.namelist() if not n.endswith('/')}
 current={str(p.relative_to(r)):p.read_bytes() for p in r.rglob('*') if p.is_file() and not any(x in {'.git','.gradle','build','run','run-server','run-gametest','__pycache__'} for x in p.relative_to(r).parts) and not str(p.relative_to(r)).startswith('src/main/resources/assets/wmc/sounds/')}
 assert not previous.keys()-current.keys(),'Prior files removed'
 changed={n for n in current if n not in previous or current[n]!=previous[n]}
 assert changed<=allowed,changed-allowed
 assert not any('/textures/' in n or '/animmodels/' in n for n in changed),'Original assets changed'
 print(f'PASS: {len(changed)} reviewed update files; every other prior source/resource byte preserved; no removed files.')
