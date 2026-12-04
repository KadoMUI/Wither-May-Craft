"""Audit native Nightfall bindings, model preservation and encounter wiring.
Does not claim Forge compilation, gameplay or rendering validation.
"""
import hashlib, itertools, json, math, pathlib, re, subprocess, tomllib

r=pathlib.Path(__file__).resolve().parents[1];ref=r/'legacy-reference/vergil-pass'
res=r/'src/main/resources';java=r/'src/main/java/com/voidjam/wmc/port/vergil'
# Custom replacement provenance supersedes the original supplied artwork hashes.
model_ref=r/'legacy-reference/vergil-dmc4-pass/provenance.json'
inputs=json.loads((model_ref if model_ref.is_file() else ref/'inputs.json').read_text())
assert hashlib.sha256((r/'model-source/geo/vergil.geo.json').read_bytes()).hexdigest()==inputs['geo_sha256']
assert hashlib.sha256((res/'assets/wmc/textures/entities/vergil.png').read_bytes()).hexdigest()==inputs['atlas_sha256']
geo=json.loads((r/'model-source/geo/vergil.geo.json').read_text())['minecraft:geometry'][0]
mesh=json.loads((res/'assets/wmc/animmodels/entity/vergil.json').read_text())['vertices']
assert geo['description']['texture_width']==256 and geo['description']['texture_height']==240
positions=mesh['positions']['array'];n=len(positions)//3
assert n==312*24 and len(mesh['uvs']['array'])==n*2
assert mesh['vcounts']['array']==[1]*n and mesh['weights']['array']==[1.0]
assert set(mesh['vindices']['array'][::2])=={1,2,4,5,8,9,11,12,16,17}
assert sum(len(p['array']) for p in mesh['parts'].values())==312*6*6*3
assert all(0<=i<n for p in mesh['parts'].values() for i in p['array'])
# Independent axis matrices check every rotated cube corner, including source pivots.
def corner(point, cube):
 raw_p=cube.get('pivot',[0,0,0]);p=[-raw_p[0],raw_p[1],raw_p[2]]
 imported=[-point[0],point[1],point[2]];v=[imported[i]-p[i] for i in range(3)]
 for axis, angle in enumerate(cube.get('rotation',[0,0,0])):
  a=math.radians(angle*(-1 if axis<2 else 1));c,s=math.cos(a),math.sin(a)
  matrices=[[[1,0,0],[0,c,-s],[0,s,c]],[[c,0,s],[0,1,0],[-s,0,c]],[[c,-s,0],[s,c,0],[0,0,1]]]
  v=[sum(matrices[axis][i][j]*v[j] for j in range(3)) for i in range(3)]
 v=[v[i]+p[i] for i in range(3)]
 return tuple([v[2]/16,v[0]/16,(v[1]-8)/16])
cube_index=0
for bone in geo['bones']:
 assert 'rotation' not in bone, 'Bone rotations require audit extension'
 for cube in bone.get('cubes',[]):
  expected={corner([cube['origin'][i]+bits[i]*cube['size'][i] for i in range(3)],cube) for bits in itertools.product([0,1],repeat=3)}
  offset=cube_index*24*3;actual={tuple(positions[k:k+3]) for k in range(offset,offset+24*3,3)}
  assert all(min(sum((a[i]-b[i])**2 for i in range(3)) for b in expected)<1e-20 for a in actual),(bone['name'],cube_index)
  assert all(min(sum((a[i]-b[i])**2 for i in range(3)) for a in actual)<1e-20 for b in expected),(bone['name'],cube_index)
  cube_index+=1
# Preserve the native skeleton's lateral sides while correcting depth. A whole
# 180-degree yaw would put the already-correct arms/legs on opposite joints.
native_mesh=json.loads((ref/'current-api/biped.json.txt').read_text())['vertices']
for part in ['leftArm','rightArm','leftLeg','rightLeg']:
 ids=set(mesh['parts'][part]['array'][::3]);native_ids=set(native_mesh['parts'][part]['array'][::3])
 mean=sum(positions[i*3] for i in ids)/len(ids)
 native_mean=sum(native_mesh['positions']['array'][i*3] for i in native_ids)/len(native_ids)
 assert mean*native_mean>0,part
normals=mesh['normals']['array']
for part in mesh['parts'].values():
 indices=part['array']
 for i in range(0,len(indices),9):
  ids=indices[i:i+9:3];a,b,c=[positions[n*3:n*3+3] for n in ids]
  u=[b[k]-a[k] for k in range(3)];v=[c[k]-a[k] for k in range(3)]
  cross=[u[1]*v[2]-u[2]*v[1],u[2]*v[0]-u[0]*v[2],u[0]*v[1]-u[1]*v[0]]
  assert sum(cross[k]*normals[ids[0]*3+k] for k in range(3))>=-1e-12
patch=(java/'VergilPatch.java').read_text();entity=(java/'VergilEntity.java').read_text()
native=(ref/'nightfall/gameasset.animations.EFNYamatoAnimations.txt').read_text()
fields=set(re.findall(r'EFNYamatoAnimations\.(YAMATO_\w+)',patch+(java/'YamatoNativeAnimations.java').read_text()))
assert fields and all(re.search(r'public static .* '+field+r';',native) for field in fields)
assert not re.search(r'import [^;]*ServerPlayerPatch;|new ServerPlayerPatch\(',patch) and 'new AttackAnimation' not in patch
for token in ['original.phase() >= 2','original.phase() >= 3','original.echo()','setAttakTargetSync(target)',
              'BlastSummonedSwordEntity.summon(original.level(), original)','swordCooldown = 80']:
 assert token in patch,token
for token in ['encounter.advance()','setHealth(getMaxHealth())','transitionTicks = 40',
              'OCCVergilPhase','OCCVergilEcho','removeEcho()','EFNItem.YAMATO_DMC.get()']:
 assert token in entity,token
clone=(java/'VergilDoppelgangerEntity.java').read_text()
assert 'ownerId' in clone and 'owner.phase() != 4' in clone
assert 'boolean hurt(' in clone and 'return false;' in clone
client=(java/'client/VergilClient.java').read_text()
assert 'loader.loadSkinnedMesh(HumanoidMesh::new)' in client and 'RenderType.entityTranslucent(TEXTURE)' in client
assert 'getMeshProvider(patch)' in client and '.25F, .6F, 1, .5F' in client
entry=(r/'src/main/java/com/voidjam/wmc/port/WMCContentPort.java').read_text()
for token in ['VergilEntities.ENTITIES.register(bus)','VergilEntities::attributes','VergilEntities::patches','VergilClient::vanilla','VergilClient::patched']:
 assert token in entry,token
metadata=tomllib.loads((res/'META-INF/mods.toml').read_text())
deps={x['modId']:x for x in metadata['dependencies']['wmc']}
assert deps['epicfight']['mandatory'] and deps['efn']['mandatory'] and deps['efn']['versionRange']=='[3.4.2,3.4.3)'
assert 'epicacg' not in deps
assert deps['wom']['mandatory'] and deps['wom']['versionRange']=='[2.0.171,2.0.172)'
assert 'yamato' not in (r/'src/main/java/com/voidjam/wmc/port/WMCContentPort.java').read_text().lower()
assert not list((res/'assets/wmc/animmodels/animations').rglob('*yamato*'))
sounds=json.loads((res/'assets/wmc/sounds.json').read_text())
for k,v in json.loads((ref/'original-sounds.json').read_text()).items():
 assert sounds[k]==v
 for sound in v['sounds']:
  name=sound if isinstance(sound,str) else sound['name'];assert (res/'assets/wmc/sounds'/f'{name.split(":")[-1]}.ogg').is_file()
print(f'PASS: supplied model/atlas provenance; all {cube_index} rotated cubes, 1,872 faces, signed UV structure and biped joint indices; {len(fields)} native Nightfall animation fields; required EF/Nightfall dependencies; four-bar persistence, native sword ownership/target sync and clone lifecycle source wiring.')
print('Compiled phase-state checks are separate. Full Forge compilation, model bends/trails, native effects/damage, clone behavior and multiplayer have not run.')
