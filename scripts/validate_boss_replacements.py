"""Audit exact visible cube geometry, UVs, texture and biped assignments."""
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
import base64, hashlib, json, math
from PIL import Image
from convert_boss_replacements import MODELS, visible_project
from convert_vergil_bbmodel import to_bedrock
from convert_vergil_geo import GROUPS, convert

root = Path(__file__).resolve().parents[1]
assets = root / "src/main/resources/assets/wmc"
reports = json.loads((root / "legacy-reference/boss-model-replacements.json").read_text())
expected = {"lady": (194,.76,1.94), "trish": (167,.73,1.94), "dante_dt": (233,.96,2.08), "dante_sdt": (709,1.87,2.76)}
for key, name in MODELS.items():
    expected_cubes, width, height = expected[key]
    project = visible_project(json.loads((MODEL_SOURCE / f"geo/{name}.bbmodel").read_text()))
    geo = json.loads((MODEL_SOURCE / f"geo/{key}.geo.json").read_text())
    mesh = json.loads((assets / f"animmodels/entity/{key}.json").read_text())
    vertices = mesh["vertices"]
    report = reports[key]
    for path, digest in report["hashes"].items():
        assert hashlib.sha256((root/path).read_bytes()).hexdigest() == digest
    texture = assets / f"textures/entities/{key}_model.png"
    assert texture.read_bytes() == base64.b64decode(project["textures"][0]["source"].split(",",1)[1])
    assert Image.open(texture).size == (1536,1536)
    assert geo == to_bedrock(project) and mesh == convert(geo)[0]
    elements = {element["uuid"]: element for element in project["elements"]}
    parents = {}


    def visit(node, chain):
        chain = [node] + chain
        for child in node.get("children", []):
            if isinstance(child, dict):
                visit(child, chain)
            else:
                parents[child] = chain


    for outliner_node in project["outliner"]:
        visit(outliner_node, [])


    def rotate(point, pivot, angles):
        delta = [point[i] - pivot[i] for i in range(3)]
        for axis, angle in enumerate(angles):
            cosine, sine = math.cos(math.radians(angle)), math.sin(math.radians(angle))
            matrix = [
                [[1, 0, 0], [0, cosine, -sine], [0, sine, cosine]],
                [[cosine, 0, sine], [0, 1, 0], [-sine, 0, cosine]],
                [[cosine, -sine, 0], [sine, cosine, 0], [0, 0, 1]],
            ][axis]
            delta = [sum(matrix[i][k] * delta[k] for k in range(3)) for i in range(3)]
        return [delta[i] + pivot[i] for i in range(3)]


    # Compare every saved BB face vertex and UV directly against the EF output.
    order = ["north", "south", "east", "west", "up", "down"]
    offset = faces = 0
    seen = set()
    for bone in geo["minecraft:geometry"][0]["bones"]:
        for cube in bone.get("cubes", []):
            uid = cube["occ_source_uuid"]
            element = elements[uid]
            assert uid not in seen
            seen.add(uid)
            inflate = element.get("inflate", 0)
            x, y, z = [value-inflate for value in element["from"]]
            X, Y, Z = [value+inflate for value in element["to"]]
            corners = {
                "north": [(X, Y, z), (X, y, z), (x, y, z), (x, Y, z)],
                "south": [(x, Y, Z), (x, y, Z), (X, y, Z), (X, Y, Z)],
                "east": [(x, Y, z), (x, y, z), (x, y, Z), (x, Y, Z)],
                "west": [(X, Y, Z), (X, y, Z), (X, y, z), (X, Y, z)],
                "up": [(x, Y, z), (x, Y, Z), (X, Y, Z), (X, Y, z)],
                "down": [(x, y, Z), (x, y, z), (X, y, z), (X, y, Z)],
            }
            joint = next(GROUPS[node["name"]][1] for node in parents[uid] if node["name"] in GROUPS)
            for face_name in order:
                face = element["faces"][face_name]
                if face.get("texture") is None:
                    continue
                u0, v0, u1, v1 = face["uv"]
                uv_corners = [(u0, v0), (u0, v1), (u1, v1), (u1, v0)]
                uv_rotation = face.get("rotation", 0) // 90
                for index, point in enumerate(corners[face_name]):
                    point = rotate(point, element.get("origin", [0, 0, 0]), element.get("rotation", [0, 0, 0]))
                    for node in parents[uid]:
                        point = rotate(point, node.get("origin", [0, 0, 0]), node.get("rotation", [0, 0, 0]))
                    expected_position = [point[2] / 16, point[0] / 16, (point[1] - 8) / 16]
                    actual_position = vertices["positions"]["array"][offset * 3:offset * 3 + 3]
                    assert all(abs(a - b) < 1e-12 for a, b in zip(actual_position, expected_position)), (element["name"], face_name, index)
                    U, V = uv_corners[(index + uv_rotation) % 4]
                    actual_uv = vertices["uvs"]["array"][offset * 2:offset * 2 + 2]
                    assert all(abs(a - b) < 1e-12 for a, b in zip(actual_uv, [U / project["resolution"]["width"], V / project["resolution"]["height"]])), (element["name"], face_name, index)
                    assert vertices["vindices"]["array"][offset * 2] == joint
                    offset += 1
                faces += 1

    assert len(seen) == report["cubes"] == expected_cubes
    assert faces == report["faces"] == expected_cubes*6
    assert offset == report["vertices"] == expected_cubes*24

    assert seen == {e["uuid"] for e in project["elements"] if e.get("export", True)}
    assert report["maximum_height"] <= height and 2*report["horizontal_radius"] <= width
    print(f"PASS: {key}, {expected_cubes} visible cubes, {faces} faces, exact vertices, UVs and joint assignments; fitted dimensions.")
