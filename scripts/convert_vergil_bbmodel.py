"""Lossless Blockbench Bedrock-project bridge into the existing EF biped converter.

BB project coordinates/UVs have already undergone Bedrock import. Undo that
import before using the shared converter, so reflection and UV reversals occur
exactly once. Embedded texture bytes are copied, never repainted or resized.
"""
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
import base64,hashlib,json,math
from convert_vergil_geo import convert
r=Path(__file__).resolve().parents[1];res=r/'src/main/resources/assets/wmc'

def to_bedrock(project):
 assert project['meta']['model_format']=='bedrock'
 textures=project['textures'];assert len(textures)==1
 cubes={e['uuid']:e for e in project['elements']};bones=[];seen=set()
 def pivot(v):return [-v[0],v[1],v[2]]
 def rotation(v):return [-v[0],-v[1],v[2]]
 def visit(node,parent=None):
  assert isinstance(node,dict),'Ungrouped cube needs an explicit biped group'
  if not node.get('export',True):return
  bone={'name':node['name'],'pivot':pivot(node.get('origin',[0,0,0]))}
  if parent is not None:bone['parent']=parent
  if any(node.get('rotation',[0,0,0])):bone['rotation']=rotation(node['rotation'])
  bones.append(bone)
  for child in node.get('children',[]):
   if isinstance(child,dict):visit(child,bone['name']);continue
   e=cubes[child]
   if not e.get('export',True):continue
   assert e.get('type','cube')=='cube' and e.get('visibility',True),e['name']
   assert child not in seen;seen.add(child)
   lo,hi=e['from'],e['to'];size=[hi[i]-lo[i] for i in range(3)]
   cube={'origin':[-hi[0],lo[1],lo[2]],'size':size,'uv':{},'occ_source_uuid':child}
   if any(e.get('rotation',[0,0,0])):
    cube['rotation']=rotation(e['rotation']);cube['pivot']=pivot(e.get('origin',[0,0,0]))
   if e.get('inflate',0):cube['inflate']=e['inflate']
   for face,f in e['faces'].items():
    if f.get('texture') is None:continue
    assert str(f['texture']) in {'0',str(textures[0]['uuid'])},'Unexpected texture'
    name={'east':'west','west':'east'}.get(face,face)
    u0,v0,u1,v1=f['uv']
    if face in {'up','down'}:u0,v0,u1,v1=u1,v1,u0,v0
    uv={'uv':[u0,v0],'uv_size':[u1-u0,v1-v0]}
    if f.get('rotation',0):uv['uv_rotation']=f['rotation']
    cube['uv'][name]=uv
   bone.setdefault('cubes',[]).append(cube)
 for node in project['outliner']:visit(node)
 assert len({b['name'] for b in bones})==len(bones)
 assert seen=={e['uuid'] for e in project['elements'] if e.get('export',True)}
 desc={'identifier':project.get('model_identifier','geometry.Vergil'),'texture_width':project['resolution']['width'],'texture_height':project['resolution']['height']}
 return {'format_version':'1.12.0','minecraft:geometry':[{'description':desc,'bones':bones}]}

if __name__=='__main__':
 source=MODEL_SOURCE / 'geo/Vergil_DMC4_Detailed_Remapped.bbmodel';project=json.loads(source.read_text())
 geo=to_bedrock(project);mesh,report=convert(geo)
 geo_path=MODEL_SOURCE / 'geo/vergil.geo.json';geo_path.write_text(json.dumps(geo,indent=2)+'\n')
 mesh_path=res/'animmodels/entity/vergil.json';mesh_path.write_text(json.dumps(mesh,separators=(',',':'))+'\n')
 texture_path=res/'textures/entities/vergil.png'
 data=project['textures'][0]['source'];assert data.startswith('data:image/png;base64,')
 texture_path.write_bytes(base64.b64decode(data.split(',',1)[1],validate=True))
 report.update(source=str(source.relative_to(r)),phase_scope=[1,2,3,4],doppelganger=True,texture_copied_verbatim=True)
 for name,p in [('bbmodel_sha256',source),('geo_sha256',geo_path),('atlas_sha256',texture_path),('mesh_sha256',mesh_path)]:report[name]=hashlib.sha256(p.read_bytes()).hexdigest()
 v=mesh['vertices']['positions']['array'];report['maximum_height']=max(v[2::3]);report['horizontal_radius']=max(math.hypot(v[i],v[i+1]) for i in range(0,len(v),3))
 ref=r/'legacy-reference/vergil-dmc4-pass';ref.mkdir(exist_ok=True)
 (ref/'provenance.json').write_text(json.dumps(report,indent=2)+'\n')
 print({k:report[k] for k in ['cubes','faces','vertices','maximum_height','horizontal_radius']})
