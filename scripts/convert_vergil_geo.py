"""Bake supplied GEO through Blockbench Bedrock import into an EF biped mesh.

Reflect imported cube bounds/pivots on X, negate X/Y Euler angles, and reverse
up/down UV endpoints exactly as Blockbench does. Preserve all source geometry,
signed UV sizes and face names before mapping imported +X front to EF model -Z (world +Z after renderer yaw).
"""
import json, math, pathlib

ROOT = pathlib.Path(__file__).resolve().parents[1]
GROUPS = {
    '0-head.base': ('head', 9), '1-chest.base': ('torso', 8),
    '2-chest.leftArm': ('leftArm', 16), '3-chest.leftArm2': ('leftArm', 17),
    '4-chest.rightArm': ('rightArm', 11), '5-chest.rightArm2': ('rightArm', 12),
    '6-legs.leftLeg': ('leftLeg', 4), '7-legs.leftLeg2': ('leftLeg', 5),
    '8-legs.rightLeg': ('rightLeg', 1), '9-legs.rightLeg2': ('rightLeg', 2),
    '10-feet.leftFoot': ('leftLeg', 5), '11-feet.rightFoot': ('rightLeg', 2),
}

def import_pivot(p): return [-p[0],p[1],p[2]]
def import_rotation(r): return [-r[0],-r[1],r[2]]

def rotate(v, pivot, angles):
    x,y,z = [v[i]-pivot[i] for i in range(3)]
    # Blockbench ModelFormat defaults to Three Euler ZYX: Rz * Ry * Rx.
    for axis, deg in enumerate(angles):
        a=math.radians(deg); c,s=math.cos(a),math.sin(a)
        if axis==0: y,z=y*c-z*s,y*s+z*c
        elif axis==1: x,z=x*c+z*s,-x*s+z*c
        else: x,y=x*c-y*s,x*s+y*c
    return [x+pivot[0],y+pivot[1],z+pivot[2]]

def convert(source):
    geo=source['minecraft:geometry'][0]; desc=geo['description']
    bones={b['name']:b for b in geo['bones']}
    positions=[];normals=[];uvs=[];counts=[];joints=[]
    parts={s:[] for s in ['head','torso','leftArm','rightArm','leftLeg','rightLeg',
                         'hat','jacket','leftSleeve','rightSleeve','leftPants','rightPants']}
    cube_count=0; face_count=0
    for b in bones.values():
        chain=[]; cur=b
        while cur:
            chain.append(cur);cur=bones.get(cur.get('parent'))
        group=next((GROUPS[x['name']] for x in chain if x['name'] in GROUPS),None)
        if b.get('cubes') and group is None: raise ValueError('Unbound bone '+b['name'])
        for cube in b.get('cubes',[]):
            cube_count+=1
            if not isinstance(cube['uv'],dict): raise ValueError('Per-face UV required')
            size=cube['size'];raw=cube['origin']
            # Match Blockbench's Bedrock parseCube, retaining face names.
            o=[-raw[0]-size[0],raw[1],raw[2]]
            i=cube.get('inflate',b.get('inflate',0))
            x,y,z=[v-i for v in o];X,Y,Z=[o[k]+size[k]+i for k in range(3)]
            # Clockwise screen UV order; outward CCW geometry.
            faces={
                'north': [(X,Y,z),(X,y,z),(x,y,z),(x,Y,z)],
                'south': [(x,Y,Z),(x,y,Z),(X,y,Z),(X,Y,Z)],
                'west': [(x,Y,z),(x,y,z),(x,y,Z),(x,Y,Z)],
                'east': [(X,Y,Z),(X,y,Z),(X,y,z),(X,Y,z)],
                'up': [(x,Y,z),(x,Y,Z),(X,Y,Z),(X,Y,z)],
                'down': [(x,y,Z),(x,y,z),(X,y,z),(X,y,Z)],
            }
            for face, points in faces.items():
                if face not in cube['uv']: continue
                face_count+=1; f=cube['uv'][face];u,v=f['uv'];du,dv=f['uv_size']
                # Blockbench/Three BoxGeometry assigns U0 to the first top
                # corner on every face. Our perimeter order is 0,2,3,1 in
                # BoxGeometry's grid, so retain that UV-to-corner association.
                # Signed sizes intentionally reverse UVs; do not normalize them.
                if face in ('up','down'):
                    u,v,du,dv=u+du,v+dv,-du,-dv
                tex=[(u,v),(u,v+dv),(u+du,v+dv),(u+du,v)]
                rotation=f.get('uv_rotation',0)
                if rotation not in (0,90,180,270): raise ValueError('Invalid face rotation')
                for _ in range(rotation//90): tex=tex[1:]+tex[:1]
                transformed=[]
                for point in points:
                    q=rotate(point,import_pivot(cube.get('pivot',[0,0,0])),import_rotation(cube.get('rotation',[0,0,0])))
                    for parent in chain:
                        q=rotate(q,import_pivot(parent.get('pivot',[0,0,0])),import_rotation(parent.get('rotation',[0,0,0])))
                    # Blender coordinates: EF loader rotates -90 degrees about X.
                    # Imported +X faces model -Z; EF renderer adds 180 degrees Y.
                    # Keep source Z as lateral X so left/right joints stay aligned.
                    transformed.append([q[2]/16,q[0]/16,(q[1]-8)/16])
                a=[transformed[1][k]-transformed[0][k] for k in range(3)]
                c=[transformed[2][k]-transformed[0][k] for k in range(3)]
                n=[a[1]*c[2]-a[2]*c[1],a[2]*c[0]-a[0]*c[2],a[0]*c[1]-a[1]*c[0]]
                length=math.sqrt(sum(t*t for t in n))
                n=[t/length for t in n] if length else [0,0,1]
                offset=len(counts)
                for q,t in zip(transformed,tex):
                    positions.extend(q);normals.extend(n)
                    uvs.extend([t[0]/desc['texture_width'],t[1]/desc['texture_height']])
                    counts.append(1);joints.extend([group[1],0])
                # Final imported axes are a cyclic permutation, preserving winding.
                for k in [0,1,2,0,2,3]: parts[group[0]].extend([offset+k]*3)
    def array(a,stride):return {'stride':stride,'count':len(a)//stride,'array':a}
    vertices={k:array(a,s) for k,a,s in [('positions',positions,3),('normals',normals,3),
             ('uvs',uvs,2),('weights',[1.0],1),('vcounts',counts,1),('vindices',joints,2)]}
    vertices['parts']={k:array(v,3) for k,v in parts.items()}
    return {'vertices':vertices}, {'cubes':cube_count,'faces':face_count,'vertices':len(counts),
           'texture_size':[desc['texture_width'],desc['texture_height']],
           'origin_translation_pixels':[0,-8,0],
           'coordinate_transform':{'bedrock_source_front':'-X','blockbench_front':'+X','minecraft_model_front':'-Z','renderer_yaw_degrees':180,'world_yaw_zero_front':'+Z',
               'blender_mesh_axes':['blockbenchZ','blockbenchX','blockbenchY-8'],
               'handedness_reflection':False},
           'bedrock_import':{'reflect_x_bounds_and_pivots':True,'rotation_signs':[-1,-1,1],
               'euler_order':'ZYX','reverse_up_down_uv_endpoints':True,
               'preserve_signed_uv_sizes':True,'face_uv_rotation':True},
           'bindings':GROUPS, 'geometry_simplified':False}

if __name__=='__main__':
    src=ROOT/'model-source/geo/vergil.geo.json'
    mesh,report=convert(json.loads(src.read_text()))
    dst=ROOT/'src/main/resources/assets/wmc/animmodels/entity/vergil.json'
    dst.parent.mkdir(parents=True,exist_ok=True);dst.write_text(json.dumps(mesh,separators=(',',':'))+'\n')
    (ROOT/'legacy-reference/vergil-pass/model-conversion.json').write_text(json.dumps(report,indent=2)+'\n')
    print(json.dumps(report))
