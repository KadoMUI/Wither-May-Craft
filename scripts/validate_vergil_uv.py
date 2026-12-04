"""Audit face identity and UV corners against Blockbench Bedrock/BoxGeometry.

The independent table uses raw GEO corner bits, before the import reflection.
Fixtures cover signed sizes, collapsed UVs, and every supported UV rotation.
"""
import itertools, json, math, pathlib
from convert_vergil_geo import convert

ROOT = pathlib.Path(__file__).resolve().parents[1]
FACES = {
    'north': [(0,1,0),(0,0,0),(1,0,0),(1,1,0)],
    'south': [(1,1,1),(1,0,1),(0,0,1),(0,1,1)],
    'west': [(1,1,0),(1,0,0),(1,0,1),(1,1,1)],
    'east': [(0,1,1),(0,0,1),(0,0,0),(0,1,0)],
    'up': [(1,1,0),(1,1,1),(0,1,1),(0,1,0)],
    'down': [(1,0,1),(1,0,0),(0,0,0),(0,0,1)],
}

def imported_corner(cube, bits):
    raw = [cube['origin'][i]+bits[i]*cube['size'][i] for i in range(3)]
    pivot = cube.get('pivot',[0,0,0])
    vector = [-(raw[0]-pivot[0]),raw[1]-pivot[1],raw[2]-pivot[2]]
    for axis, degrees in enumerate(cube.get('rotation',[0,0,0])):
        angle = math.radians(degrees * (-1 if axis != 2 else 1))
        c,s = math.cos(angle),math.sin(angle)
        matrices = [[[1,0,0],[0,c,-s],[0,s,c]],
                    [[c,0,s],[0,1,0],[-s,0,c]],
                    [[c,-s,0],[s,c,0],[0,0,1]]]
        vector = [sum(matrices[axis][i][j]*vector[j] for j in range(3)) for i in range(3)]
    vector = [vector[0]-pivot[0],vector[1]+pivot[1],vector[2]+pivot[2]]
    return [vector[2]/16,vector[0]/16,(vector[1]-8)/16]

def audit(source, mesh):
    geo=source['minecraft:geometry'][0];v=mesh['vertices'];offset=0;faces=0
    width,height=geo['description']['texture_width'],geo['description']['texture_height']
    for bone in geo['bones']:
        assert not any(bone.get('rotation',[])), 'Extend independent parent-rotation audit'
        for cube in bone.get('cubes',[]):
            assert not cube.get('inflate',bone.get('inflate',0)), 'Extend inflate audit'
            for face, bits in FACES.items():
                if face not in cube['uv']: continue
                f=cube['uv'][face];u0,v0=f['uv'];du,dv=f['uv_size'];u1,v1=u0+du,v0+dv
                if face in ('up','down'): u0,v0,u1,v1=u1,v1,u0,v0
                # Three BoxGeometry grid indices: TL, TR, BL, BR.
                grid=[(u0,v0),(u1,v0),(u0,v1),(u1,v1)]
                for _ in range(f.get('uv_rotation',0)//90):
                    grid=[grid[2],grid[0],grid[3],grid[1]]
                for index, grid_index in enumerate([0,2,3,1]):
                    vertex=offset+index
                    expected=imported_corner(cube,bits[index])
                    actual=v['positions']['array'][vertex*3:vertex*3+3]
                    assert all(abs(a-b)<1e-12 for a,b in zip(actual,expected)),(bone['name'],face,index)
                    uv=v['uvs']['array'][vertex*2:vertex*2+2]
                    expected_uv=[grid[grid_index][0]/width,grid[grid_index][1]/height]
                    assert uv==expected_uv,(bone['name'],face,index,uv,expected_uv)
                offset+=4;faces+=1
    assert offset==v['positions']['count']
    return faces

source=json.loads((ROOT/'model-source/geo/vergil.geo.json').read_text())
mesh=json.loads((ROOT/'src/main/resources/assets/wmc/animmodels/entity/vergil.json').read_text())
faces=audit(source,mesh)
fixtures=0
for du,dv,rotation in itertools.product([-3,0,3],[-2,0,2],[0,90,180,270]):
    fixture={'minecraft:geometry':[{'description':{'texture_width':256,'texture_height':240},
        'bones':[{'name':'0-head.base','pivot':[0,0,0],'cubes':[
            {'origin':[-2,10,-3],'size':[4,6,8],'pivot':[1,11,2],
             'rotation':[23,-37,51],
             'uv':{face:{'uv':[12,20],'uv_size':[du,dv],'uv_rotation':rotation} for face in FACES}}]}]}]}
    baked,_=convert(fixture);assert audit(fixture,baked)==6;fixtures+=1
print(f'PASS: all {faces} faces preserve raw GEO face identity, rotated geometry and Blockbench UV corners; {fixtures} signed/collapsed/rotated UV fixtures.')
