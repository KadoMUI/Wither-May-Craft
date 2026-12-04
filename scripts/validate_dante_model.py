"""Audit the current Dante BB project, generated mesh, phase scope and isolation."""
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
import base64
import hashlib
import json
import math
import re
import subprocess
import sys
import tempfile
import zipfile

from PIL import Image
from convert_vergil_bbmodel import to_bedrock
from convert_vergil_geo import GROUPS, convert


root = Path(__file__).resolve().parents[1]
assets = root / "src/main/resources/assets/wmc"
java = root / "src/main/java/com/voidjam/wmc/port"
source_path = MODEL_SOURCE / "geo/Dante_Smirk_v3.bbmodel"
geo_path = MODEL_SOURCE / "geo/dante.geo.json"
mesh_path = assets / "animmodels/entity/dante_human.json"
texture_path = assets / "textures/entities/dante_human.png"

project = json.loads(source_path.read_text())
geo = json.loads(geo_path.read_text())
mesh = json.loads(mesh_path.read_text())
vertices = mesh["vertices"]
report = json.loads((root / "legacy-reference/dante-model-pass/provenance.json").read_text())

for key, path in [
    ("bbmodel_sha256", source_path),
    ("geo_sha256", geo_path),
    ("texture_sha256", texture_path),
    ("mesh_sha256", mesh_path),
]:
    assert hashlib.sha256(path.read_bytes()).hexdigest() == report[key], key

embedded = base64.b64decode(project["textures"][0]["source"].split(",", 1)[1])
assert texture_path.read_bytes() == embedded
assert Image.open(texture_path).size == (1295, 1214)
assert geo == to_bedrock(project)
assert mesh == convert(geo)[0]
assert report["phase_scope"] == [1, 3]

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
        x, y, z = element["from"]
        X, Y, Z = element["to"]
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
                assert all(abs(a - b) < 1e-12 for a, b in zip(actual_uv, [U / 256, V / 240])), (element["name"], face_name, index)
                assert vertices["vindices"]["array"][offset * 2] == joint
                offset += 1
            faces += 1

assert len(seen) == report["cubes"] == 220
assert faces == report["faces"] == 1315
assert offset == report["vertices"] == 5260

# Existing phase-specific dimensions still enclose the updated rest silhouette.
rules = (java / "dante/DanteModelRules.java").read_text()
entity = (java / "dante/DanteEntity.java").read_text()
width = float(re.search(r"HUMAN_WIDTH=([.\d]+)F", rules).group(1))
height = float(re.search(r"HUMAN_HEIGHT=([.\d]+)F", rules).group(1))
assert width == math.ceil(report["horizontal_radius"] * 200) / 100
assert height == math.ceil(report["maximum_height"] * 100) / 100
assert "DanteModelRules.width(phase()),DanteModelRules.height(phase())" in entity
assert "PHASE.equals(key))refreshDimensions()" in entity
assert "onSynchedDataUpdated" not in entity
assert "super.onSyncedDataUpdated(key)" in entity

# Compile and exercise the actual mapped dimension-refresh callback.
callback = entity.split(" @Override public void onSyncedDataUpdated", 1)[1].split(" @Override protected void defineSynchedData()", 1)[0]
callback = " @Override public void onSyncedDataUpdated" + callback
with tempfile.TemporaryDirectory() as temporary:
    temp = Path(temporary)
    key = temp / "net/minecraft/network/syncher/EntityDataAccessor.java"
    key.parent.mkdir(parents=True)
    key.write_text("package net.minecraft.network.syncher;public class EntityDataAccessor<T>{}")
    check = temp / "CallbackTest.java"
    check.write_text(
        "public class CallbackTest extends CallbackBase {private boolean modelDimensionsReady;"
        "private static final Object PHASE=new net.minecraft.network.syncher.EntityDataAccessor<>();"
        + callback
        + "public static void main(String[] args){var c=new CallbackTest();"
        "c.onSyncedDataUpdated((net.minecraft.network.syncher.EntityDataAccessor<?>)PHASE);"
        "if(c.calls!=1||c.refreshes!=0)throw new AssertionError();c.modelDimensionsReady=true;"
        "c.onSyncedDataUpdated(new net.minecraft.network.syncher.EntityDataAccessor<>());"
        "if(c.calls!=2||c.refreshes!=0)throw new AssertionError();"
        "c.onSyncedDataUpdated((net.minecraft.network.syncher.EntityDataAccessor<?>)PHASE);"
        "if(c.calls!=3||c.refreshes!=1)throw new AssertionError();}}"
        " class CallbackBase {int calls,refreshes;public void onSyncedDataUpdated("
        "net.minecraft.network.syncher.EntityDataAccessor<?> key){calls++;}"
        "public void refreshDimensions(){refreshes++;}}"
    )
    subprocess.run(["java", "-m", "jdk.compiler/com.sun.tools.javac.Main", "-d", temporary, str(key), str(check)], check=True)
    subprocess.run(["java", "-cp", temporary, "CallbackTest"], check=True)

with tempfile.TemporaryDirectory() as temporary:
    subprocess.run([
        "java", "-m", "jdk.compiler/com.sun.tools.javac.Main", "-d", temporary,
        str(java / "dante/DanteModelRules.java"), str(root / "scripts/TestDanteModelRules.java")
    ], check=True)
    subprocess.run(["java", "-cp", temporary, "TestDanteModelRules"], check=True)

print("PASS: human Dante geometry, UVs, phase dimensions and mapped callback preserved.")
