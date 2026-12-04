"""Bake authored Blockbench cubes into a rigid hierarchical quad mesh."""
import json
import math
import struct
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
from convert_vergil_geo import rotate

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/wmc"
project = json.loads((MODEL_SOURCE / "geo/Mephisto_v1.bbmodel").read_text())
animations = json.loads((MODEL_SOURCE / "geo/mephisto.animation.json").read_text())
clip = animations["animations"]["animation.mephisto.idle_hover"]
elements = {element["uuid"]: element for element in project["elements"]}
all_vertices = []

def cube_vertices(cube):
    x,y,z = [v-cube.get("inflate",0) for v in cube["from"]]
    X,Y,Z = [v+cube.get("inflate",0) for v in cube["to"]]
    faces = {
        "north": [(X,Y,z),(X,y,z),(x,y,z),(x,Y,z)],
        "south": [(x,Y,Z),(x,y,Z),(X,y,Z),(X,Y,Z)],
        "west": [(x,Y,z),(x,y,z),(x,y,Z),(x,Y,Z)],
        "east": [(X,Y,Z),(X,y,Z),(X,y,z),(X,Y,z)],
        "up": [(x,Y,z),(x,Y,Z),(X,Y,Z),(X,Y,z)],
        "down": [(x,y,Z),(x,y,z),(X,y,z),(X,y,Z)],
    }
    for face, points in faces.items():
        data = cube["faces"].get(face)
        if not data or data.get("texture") is None:
            continue
        u,v,U,V = data["uv"]
        tex = [(u,v),(u,V),(U,V),(U,v)]
        for _ in range(data.get("rotation",0)//90):
            tex = tex[1:]+tex[:1]
        points = [rotate(point,cube["origin"],cube.get("rotation",[0,0,0])) for point in points]
        a = [points[1][i]-points[0][i] for i in range(3)]
        b = [points[2][i]-points[0][i] for i in range(3)]
        normal = [a[1]*b[2]-a[2]*b[1], a[2]*b[0]-a[0]*b[2], a[0]*b[1]-a[1]*b[0]]
        length = math.sqrt(sum(n*n for n in normal))
        if length < 1e-9:
            continue
        normal = [n/length for n in normal]
        for point,uv in zip(points,tex):
            all_vertices.append(point)
            yield [*point,uv[0]/1024,uv[1]/1024,*normal]

def convert(node):
    vertices = []
    children = []
    for child in node["children"]:
        if isinstance(child,str):
            vertices.extend(cube_vertices(elements[child]))
        else:
            children.append(convert(child))
    assert not any(node.get("rotation",[0,0,0])), "unexpected rest bone rotation"
    return node["name"],node["origin"],vertices,children

root = convert(project["outliner"][0])
minimum = min(v[1] for v in all_vertices)
maximum = max(v[1] for v in all_vertices)
scale = 2/(maximum-minimum)
radius = max(math.hypot(v[0],v[2]) for v in all_vertices)*scale
print(f"Mesh: {len(all_vertices)} vertices, scale={scale:.6f}, radius={radius:.3f}, minY={minimum:.3f}")

output = ASSETS / "mephisto/model.bin"
output.parent.mkdir(exist_ok=True)
with output.open("wb") as stream:
    def write(fmt,*values):
        stream.write(struct.pack(">"+fmt,*values))
    def name(value):
        encoded = value.encode("ascii")
        write("H",len(encoded))
        stream.write(encoded)
    def bone(data):
        label,pivot,vertices,children = data
        name(label)
        write("3f",*pivot)
        tracks = clip["bones"].get(label,{})
        for key in ("position","rotation"):
            frames = sorted((float(t),v) for t,v in tracks.get(key,{}).items())
            write("i",len(frames))
            for time,value in frames:
                write("4f",time,*value)
        write("i",len(vertices))
        for vertex in vertices:
            write("8f",*vertex)
        write("i",len(children))
        for child in children:
            bone(child)
    write("3f",scale,minimum,clip["animation_length"])
    bone(root)
