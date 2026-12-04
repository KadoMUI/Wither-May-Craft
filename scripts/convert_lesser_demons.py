"""Bake authored demon model/animation data for the shared rigid renderer, and retarget Proto Angelo to EF."""
import json, math, struct, zipfile
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
from convert_vergil_geo import rotate
from convert_vergil_bbmodel import to_bedrock

ROOT=Path(__file__).resolve().parents[1]
ASSETS=ROOT/'src/main/resources/assets/wmc'
SPECS={'empusa':('Empusa',1.8), 'hell_caina':('Hell_Caina',2.2),
       'stygian':('Stygian',2.3), 'proto_angelo':('Proto_Angelo',2.8)}

def quad_vertices(cube):
    x,y,z=[v-cube.get('inflate',0) for v in cube['from']]
    X,Y,Z=[v+cube.get('inflate',0) for v in cube['to']]
    faces={'north':[(X,Y,z),(X,y,z),(x,y,z),(x,Y,z)],
           'south':[(x,Y,Z),(x,y,Z),(X,y,Z),(X,Y,Z)],
           'west':[(x,Y,z),(x,y,z),(x,y,Z),(x,Y,Z)],
           'east':[(X,Y,Z),(X,y,Z),(X,y,z),(X,Y,z)],
           'up':[(x,Y,z),(x,Y,Z),(X,Y,Z),(X,Y,z)],
           'down':[(x,y,Z),(x,y,z),(X,y,z),(X,y,Z)]}
    for face,points in faces.items():
        f=cube['faces'].get(face)
        if not f or f.get('texture') is None: continue
        u,v,U,V=f['uv']
        tex=[(u,v),(u,V),(U,V),(U,v)]
        for _ in range(f.get('rotation',0)//90): tex=tex[1:]+tex[:1]
        points=[rotate(p,cube['origin'],cube.get('rotation',[0,0,0])) for p in points]
        a=[points[1][i]-points[0][i] for i in range(3)]
        b=[points[2][i]-points[0][i] for i in range(3)]
        n=[a[1]*b[2]-a[2]*b[1],a[2]*b[0]-a[0]*b[2],a[0]*b[1]-a[1]*b[0]]
        length=math.sqrt(sum(v*v for v in n))
        if length<1e-9: continue
        for p,t in zip(points,tex): yield [*p,t[0]/1024,t[1]/1024,*[v/length for v in n]]

def tree(project):
    elements={e['uuid']:e for e in project['elements']}
    def visit(node):
        assert not any(node.get('rotation',[0,0,0]))
        vertices=[];children=[]
        for child in node['children']:
            if isinstance(child,str): vertices.extend(quad_vertices(elements[child]))
            else: children.append(visit(child))
        return node['name'],node['origin'],vertices,children
    return visit(project['outliner'][0])

def flatten(node):
    yield node
    for child in node[3]: yield from flatten(child)

def rigid(key,project,clips,height):
    root=tree(project)
    # Exclude weapon from fitted character standing height.
    nodes=list(flatten(root))
    geometry=[v for name,_,verts,_ in nodes if not name.startswith('scythe') and name!='blade_arm' for v in verts]
    minimum=min(v[1] for v in geometry); maximum=max(v[1] for v in geometry)
    scale=height/(maximum-minimum)
    dest=ASSETS/'demons'/key
    dest.mkdir(parents=True,exist_ok=True)
    for clipid,clip in clips.items():
        name=clipid.split('.')[-1]
        with (dest/(name+'.bin')).open('wb') as stream:
            def write(fmt,*v): stream.write(struct.pack('>'+fmt,*v))
            def bone(node):
                label,pivot,vertices,children=node
                b=label.encode('ascii');write('H',len(b));stream.write(b)
                write('3f',*pivot)
                for kind in ('position','rotation'):
                    frames=sorted((float(t),v) for t,v in clip.get('bones',{}).get(label,{}).get(kind,{}).items())
                    write('i',len(frames))
                    for time,value in frames: write('4f',time,*value)
                write('i',len(vertices))
                for v in vertices: write('8f',*v)
                write('i',len(children))
                for child in children: bone(child)
            write('3f',scale,minimum,clip['animation_length'])
            bone(root)
    print(key,'standing height',height,'vertices',sum(len(n[2]) for n in nodes),'radius(body)',max(math.hypot(v[0],v[2]) for v in geometry)*scale)

def proto(project,height):
    import numpy as np
    root=tree(project); nodes={n[0]:n for n in flatten(root)}
    armature=json.loads((ROOT/'legacy-reference/vergil-pass/current-api/biped.json.txt').read_text())['armature']
    matrices={}
    def visit(n,parent):
        m=parent@np.array(n['transform']).reshape(4,4);matrices[n['name']]=m
        for child in n['children']:visit(child,m)
    visit(armature['hierarchy'][0],np.eye(4))
    groups={
        'root':('torso','Root'),'pelvis':('torso','Root'),'torso':('torso','Chest'),
        'head':('head','Head'),'crimson_collar':('torso','Chest'),'torn_indigo_cape':('torso','Chest'),
        'right_arm':('rightArm','Arm_R'),'right_forearm':('rightArm','Hand_R'),'right_hand':('rightArm','Tool_R'),
        'left_arm':('leftArm','Arm_L'),'left_forearm':('leftArm','Hand_L'),'left_hand':('leftArm','Tool_L'),
        'right_leg':('rightLeg','Thigh_R'),'right_shin':('rightLeg','Leg_R'),'right_foot':('rightLeg','Leg_R'),
        'left_leg':('leftLeg','Thigh_L'),'left_shin':('leftLeg','Leg_L'),'left_foot':('leftLeg','Leg_L')}
    body=[v for name,_,verts,_ in nodes.values() if name not in ('greatsword','sword_blade','sword_hilt') for v in verts]
    # Normalize to EF rest rig (render scaling is separate). Map authored bent limbs
    # to the actual neutral limb axes before skinning.
    scale=1.95/(max(v[1] for v in body)-min(v[1] for v in body))
    minimum=min(v[1] for v in body)
    def coords(v):return np.array([v[2],v[0],v[1]-minimum])*scale
    def norm(v):return v/np.linalg.norm(v)
    def align(a,b):
        a,b=norm(a),norm(b); cross=np.cross(a,b); c=np.dot(a,b)
        if c>0.999999:return np.eye(3)
        if c<-.999999:
            axis=norm(np.cross(a,[1,0,0] if abs(a[0])<.9 else [0,1,0]));return 2*np.outer(axis,axis)-np.eye(3)
        K=np.array([[0,-cross[2],cross[1]],[cross[2],0,-cross[0]],[-cross[1],cross[0],0]])
        return np.eye(3)+K+K@K/(1+c)
    transforms={}
    for side,ef in [('left','L'),('right','R')]:
        for start,end,joint,nextjoint in [(side+'_arm',side+'_forearm','Arm_'+ef,'Hand_'+ef),
            (side+'_forearm',side+'_hand','Hand_'+ef,'Tool_'+ef),
            (side+'_leg',side+'_shin','Thigh_'+ef,'Leg_'+ef)]:
            a=coords(nodes[start][1]); b=coords(nodes[end][1]); A=matrices[joint][:3,3]; B=matrices[nextjoint][:3,3]
            r=align(b-a,B-A); ratio=np.linalg.norm(B-A)/np.linalg.norm(b-a)
            transforms[start]=(r*ratio,A-r@a*ratio)
        # Move the hand to the tool grip with the forearm's corrected orientation.
        r,_=transforms[side+'_forearm']; a=coords(nodes[side+'_hand'][1])
        transforms[side+'_hand']=(r,matrices['Tool_'+ef][:3,3]-r@a)
        a=coords(nodes[side+'_shin'][1]); b=coords(nodes[side+'_foot'][1]); A=matrices['Leg_'+ef][:3,3]
        r=align(b-a,np.array([0,0,-1])); ratio=(A[2]-.09)/np.linalg.norm(b-a)
        transforms[side+'_shin']=(r*ratio,A-r@a*ratio)
        transforms[side+'_foot']=transforms[side+'_shin']
    # Tool_R local -Z is the native sword collider axis. Keep blade attached to the grip.
    sword=['greatsword','sword_blade','sword_hilt']
    sword_vertices=np.array([coords(v) for n in sword for v in nodes[n][2]])
    grip=coords(nodes['greatsword'][1])
    tip=max(sword_vertices,key=lambda p:np.linalg.norm(p-grip))
    direction=matrices['Tool_R'][:3,:3]@np.array([0,0,-1])
    r=align(tip-grip,direction)
    for name in sword:
        groups[name]=('rightArm','Tool_R');transforms[name]=(r,matrices['Tool_R'][:3,3]-r@grip)
    positions=[];uvs=[];normals=[];counts=[];indices=[]
    parts={k:[] for k in ('head','torso','leftArm','rightArm','leftLeg','rightLeg','hat','jacket','leftSleeve','rightSleeve','leftPants','rightPants')}
    for name,_,verts,_ in nodes.values():
        part,joint=groups[name]
        r,t=transforms.get(name,(np.eye(3),np.zeros(3)))
        for i in range(0,len(verts),4):
            offset=len(counts)
            for v in verts[i:i+4]:
                positions.extend(r@coords(v)+t);uvs.extend(v[3:5])
                normals.extend(norm(r@np.array([v[7],v[5],v[6]])))
                counts.append(1);indices.extend([armature['joints'].index(joint),0])
            for k in (0,1,2,0,2,3):parts[part].extend([offset+k]*3)
    def arr(l,s):return {'stride':s,'count':len(l)//s,'array':l}
    data={k:arr(v,s) for k,v,s in [('positions',positions,3),('normals',normals,3),('uvs',uvs,2),('weights',[1.],1),('vcounts',counts,1),('vindices',indices,2)]}
    data['parts']={k:arr(v,3) for k,v in parts.items()}
    (ASSETS/'animmodels/entity/proto_angelo.json').write_text(json.dumps({'vertices':data},separators=(',',':'))+'\n')
    print('proto_angelo native EF mesh',len(counts),'vertices')

if __name__ == "__main__":
    for key,(title,height) in SPECS.items():
        project=json.loads((MODEL_SOURCE / 'geo'/f'{title}_v1.bbmodel').read_text())
        clips=json.loads((MODEL_SOURCE / 'geo'/f'{key}.animation.json').read_text())['animations']
        if key=='proto_angelo':proto(project,height)
        else:
            clips={'neutral':{'animation_length':1,'bones':{}},**clips}
            rigid(key,project,clips,height)
