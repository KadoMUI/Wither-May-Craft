"""Audit the real supplied mesh against registered dimensions and preserve prior gameplay."""
from pathlib import Path
import hashlib,json,math,re,struct,sys,zipfile
root=Path(__file__).resolve().parents[1]
java=root/'src/main/java/com/voidjam/wmc/port/vergil/VergilEntities.java'
source=java.read_text()
def value(name):
 match=re.search(r'public static final float '+name+r' = ([.\d]+)F;',source)
 assert match,name
 return struct.unpack('f',struct.pack('f',float(match.group(1))))[0]
width,height=value('HITBOX_WIDTH'),value('HITBOX_HEIGHT')
assert source.count('.sized(HITBOX_WIDTH, HITBOX_HEIGHT)')==2
assert '.sized(.6F, 1.8F)' not in source
mesh=json.loads((root/'src/main/resources/assets/wmc/animmodels/entity/vergil.json').read_text())
positions=mesh['vertices']['positions']['array']
vertices=[tuple(positions[i:i+3]) for i in range(0,len(positions),3)]
# Mesh coordinates are Blender X/lateral, Y/depth, Z/up; EF loads -90° about X.
maximum_height=max(z for x,y,z in vertices)
radius=max(math.hypot(x,y) for x,y,z in vertices)
assert width>=2*radius and height>=maximum_height,(width,height,radius,maximum_height)
assert abs(width-math.ceil(200*radius)/100)<1e-6
assert abs(height-math.ceil(100*maximum_height)/100)<1e-6
above_ground=[v for v in vertices if v[2]>=0]
# A square of this width contains the entire horizontal circle swept by any yaw.
assert all(math.hypot(x,y)<=width/2 and z<=height for x,y,z in above_ground)
old_misses=sum(abs(x)>.3 or abs(y)>.3 or z>1.8 for x,y,z in above_ground)
assert old_misses>0
assert any(z>1.8 for x,y,z in above_ground)
assert any(abs(x)>.3 or abs(y)>.3 for x,y,z in above_ground)
# Probe contacts represent small attacks, not artificial enlargement of an attack collider.
def overlap(c,half,w,h):
 x,y,z=c
 return x+half>-w/2 and x-half<w/2 and y+half>0 and y-half<h and z+half>-w/2 and z-half<w/2
for c in [(0,2.1,0),(.44,1,0),(0,1,.44)]:
 assert not overlap(c,.01,.6,1.8) and overlap(c,.01,width,height),c
for c in [(.6,1,0),(0,2.3,0)]:assert not overlap(c,.01,width,height),c
baseline=Path(sys.argv[1]) if len(sys.argv)>1 else root.parents[1]/'OCC-0.13.22-Nero-Dante-Ebony-Ivory-Fixes-Source.zip'
assert hashlib.sha256(baseline.read_bytes()).hexdigest()=='7b2b3db64799bae9742f12669ef8631c08d19362e212523dd26ff79937ab001d'
allowed={'src/main/java/com/voidjam/wmc/port/vergil/VergilEntities.java','src/combatgametest/java/com/voidjam/wmc/port/epicfight/VergilGameTests.java','scripts/validate_vergil_hitbox.py','README.md','CURRENT_SOURCE_README.txt','VERGIL_HITBOX_FIX.md'}
with zipfile.ZipFile(baseline) as archive:
 assert archive.testzip() is None
 previous={n.removeprefix('wmc-port/'):archive.read(n) for n in archive.namelist() if not n.endswith('/')}
 current={str(p.relative_to(root)):p.read_bytes() for p in root.rglob('*') if p.is_file() and not any(x in {'.git','.gradle','build','run','run-server','run-gametest','__pycache__'} for x in p.relative_to(root).parts) and not str(p.relative_to(root)).startswith('src/main/resources/assets/wmc/sounds/')}
 assert not previous.keys()-current.keys(),'Previous files removed'
 changed={n for n in current if n not in previous or current[n]!=previous[n]}
 assert changed<=allowed,changed-allowed
 print(f'PASS: model top {maximum_height:.9f}, horizontal radius {radius:.9f}; {old_misses} above-ground rest vertices outside old box; new dimensions enclose all above-ground rest vertices at every yaw.')
 print('PASS: upper/side small-contact regressions, near-miss boundaries and both entity registrations; all unrelated gameplay, assets, parry and dodge code remain byte-identical.')
 print('Geometry/source audit only. Forge GameTests, precise native attack collisions and live combat have not run.')
