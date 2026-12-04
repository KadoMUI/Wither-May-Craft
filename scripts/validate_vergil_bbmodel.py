"""Independently audit saved BB coordinates/UVs, embedded PNG and update isolation."""
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
import base64,hashlib,json,math,sys,zipfile
from PIL import Image
from convert_vergil_geo import GROUPS,convert
from convert_vergil_bbmodel import to_bedrock
r=Path(__file__).resolve().parents[1];a=r/'src/main/resources/assets/wmc'
p=json.loads((MODEL_SOURCE / 'geo/Vergil_DMC4_Detailed_Remapped.bbmodel').read_text());geo=json.loads((MODEL_SOURCE / 'geo/vergil.geo.json').read_text());mesh=json.loads((a/'animmodels/entity/vergil.json').read_text());v=mesh['vertices']
report=json.loads((r/'legacy-reference/vergil-dmc4-pass/provenance.json').read_text())
for key,path in [('bbmodel_sha256',MODEL_SOURCE / 'geo/Vergil_DMC4_Detailed_Remapped.bbmodel'),('geo_sha256',MODEL_SOURCE / 'geo/vergil.geo.json'),('atlas_sha256',a/'textures/entities/vergil.png'),('mesh_sha256',a/'animmodels/entity/vergil.json')]:
 assert hashlib.sha256(path.read_bytes()).hexdigest()==report[key],key
assert (a/'textures/entities/vergil.png').read_bytes()==base64.b64decode(p['textures'][0]['source'].split(',',1)[1])
assert Image.open(a/'textures/entities/vergil.png').size==(2048,1920)
assert geo==to_bedrock(p) and mesh==convert(geo)[0]
elements={e['uuid']:e for e in p['elements']};parents={}
def visit(node,chain):
 chain=[node]+chain
 for child in node.get('children',[]):
  if isinstance(child,dict):visit(child,chain)
  else:parents[child]=chain
for node in p['outliner']:visit(node,[])
def rotate(q,pivot,angles):
 d=[q[i]-pivot[i] for i in range(3)]
 for axis,angle in enumerate(angles):
  c,s=math.cos(math.radians(angle)),math.sin(math.radians(angle))
  m=[[[1,0,0],[0,c,-s],[0,s,c]],[[c,0,s],[0,1,0],[-s,0,c]],[[c,-s,0],[s,c,0],[0,0,1]]][axis]
  d=[sum(m[i][k]*d[k] for k in range(3)) for i in range(3)]
 return [d[i]+pivot[i] for i in range(3)]
# BB's west/east names reflect its already-imported Bedrock coordinates.
order=['north','south','east','west','up','down'];offset=faces=0;seen=set()
for bone in geo['minecraft:geometry'][0]['bones']:
 for cube in bone.get('cubes',[]):
  uid=cube['occ_source_uuid'];e=elements[uid];assert uid not in seen;seen.add(uid)
  x,y,z=e['from'];X,Y,Z=e['to']
  corners={'north':[(X,Y,z),(X,y,z),(x,y,z),(x,Y,z)],'south':[(x,Y,Z),(x,y,Z),(X,y,Z),(X,Y,Z)],'east':[(x,Y,z),(x,y,z),(x,y,Z),(x,Y,Z)],'west':[(X,Y,Z),(X,y,Z),(X,y,z),(X,Y,z)],'up':[(x,Y,z),(x,Y,Z),(X,Y,Z),(X,Y,z)],'down':[(x,y,Z),(x,y,z),(X,y,z),(X,y,Z)]}
  joint=next(GROUPS[n['name']][1] for n in parents[uid] if n['name'] in GROUPS)
  for f in order:
   face=e['faces'][f]
   if face.get('texture') is None:continue
   u0,t0,u1,t1=face['uv'];uv=[(u0,t0),(u0,t1),(u1,t1),(u1,t0)];rotation=face.get('rotation',0)//90
   for i,q in enumerate(corners[f]):
    q=rotate(q,e.get('origin',[0,0,0]),e.get('rotation',[0,0,0]))
    for n in parents[uid]:q=rotate(q,n.get('origin',[0,0,0]),n.get('rotation',[0,0,0]))
    expected=[q[2]/16,q[0]/16,(q[1]-8)/16];actual=v['positions']['array'][offset*3:offset*3+3]
    assert all(abs(a-b)<1e-12 for a,b in zip(actual,expected)),(e['name'],f,i)
    U,V=uv[(i+rotation)%4];actual_uv=v['uvs']['array'][offset*2:offset*2+2]
    assert all(abs(a-b)<1e-12 for a,b in zip(actual_uv,[U/256,V/240])),(e['name'],f,i)
    assert v['vindices']['array'][offset*2]==joint,(e['name'],joint)
    offset+=1
   faces+=1
assert len(seen)==312 and faces==1872 and offset==7488
constants=(r/'src/main/java/com/voidjam/wmc/port/vergil/VergilEntities.java').read_text()
assert 'HITBOX_WIDTH = .95F' in constants and 'HITBOX_HEIGHT = 2.18F' in constants
assert report['horizontal_radius']*2<=.95 and report['maximum_height']<=2.18
baseline=Path(sys.argv[1]) if len(sys.argv)>1 else r.parents[2]/'OCC-0.13.22-Combat-Music-Complete-Source.zip'
assert hashlib.sha256(baseline.read_bytes()).hexdigest()=='b73a653cda6bfbe137b9ed0612e32442f172d9bb92fb7649111e91af45f71516'
allowed=set('''README.md
CURRENT_SOURCE_README.txt
VERGIL_DMC4_MODEL.md
scripts/convert_vergil_bbmodel.py
scripts/validate_vergil_bbmodel.py
scripts/validate_vergil.py
model-source/geo/Vergil_DMC4_Detailed_Remapped.bbmodel
model-source/geo/vergil.geo.json
src/main/resources/assets/wmc/animmodels/entity/vergil.json
src/main/resources/assets/wmc/textures/entities/vergil.png
legacy-reference/vergil-dmc4-pass/provenance.json'''.splitlines())
with zipfile.ZipFile(baseline) as z:
 assert z.testzip() is None
 previous={n.removeprefix('wmc-port/'):z.read(n) for n in z.namelist() if not n.endswith('/')}
 current={str(p.relative_to(r)):p.read_bytes() for p in r.rglob('*') if p.is_file() and not any(x in {'.git','.gradle','build','run','run-server','run-gametest','__pycache__'} for x in p.relative_to(r).parts)}
 assert not previous.keys()-current.keys()
 changed={n for n in current if n not in previous or current[n]!=previous[n]};assert changed<=allowed,changed-allowed
 print(f'PASS: all 312 BB cubes / 1872 faces retain saved coordinates, UV orientation and biped bindings; embedded PNG exact; corrected hitbox still encloses rest model; {len(changed)} reviewed files only.')
 print('PASS: every Java source, audio file, Dante asset and unrelated resource remains byte-identical to the complete checkpoint.')
print('Static geometry/asset audits only; native animation, boss/clone rendering and multiplayer need in-game verification.')
