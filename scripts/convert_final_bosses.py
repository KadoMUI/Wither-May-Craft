"""Rebuild the supplied final-boss meshes using the shared authored-model adapter."""
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
import collections
import hashlib
import json
import math
from convert_boss_replacements import visible_project
from convert_vergil_bbmodel import to_bedrock
from convert_vergil_geo import convert

root = Path(__file__).resolve().parents[1]
assets = root / "src/main/resources/assets/wmc"
models = {"arius": "Arius_v1", "argosax": "Argosax_The_Chaos_v1", "mundus": "Mundus_v1"}

def geometry(project):
    project = visible_project(project)
    # Mundus repeats feather names in separate wing subtrees. The shared Bedrock
    # adapter requires globally unique bone names; keep pivots and ancestry.
    counts = collections.Counter()
    def visit(node):
        if isinstance(node, str):
            return
        name = node["name"]
        counts[name] += 1
        if counts[name] > 1:
            node["name"] = f"{name}_{counts[name]}"
        for child in node["children"]:
            visit(child)
    for node in project["outliner"]:
        visit(node)
    return to_bedrock(project)

def main():
    reports = {}
    for key, name in models.items():
        source = MODEL_SOURCE / "geo" / f"{name}.bbmodel"
        atlas = assets / "textures/entities" / f"{key}_model.png"
        # Runtime atlases are the exact separately supplied PNGs, including the
        # later Argosax color correction. Retain them during regeneration.
        geo = geometry(json.loads(source.read_text()))
        mesh, report = convert(geo)
        (MODEL_SOURCE / "geo" / f"{key}.geo.json").write_text(json.dumps(geo, indent=2) + "\n")
        (assets / "animmodels/entity" / f"{key}.json").write_text(json.dumps(mesh, separators=(",", ":")) + "\n")
        v = mesh["vertices"]["positions"]["array"]
        report.update(height=max(v[2::3]), radius=max(math.hypot(v[i], v[i+1]) for i in range(0,len(v),3)),
                      project_sha256=hashlib.sha256(source.read_bytes()).hexdigest(), texture_sha256=hashlib.sha256(atlas.read_bytes()).hexdigest())
        reports[key] = report
    (root / "legacy-reference/final-boss-models.json").write_text(json.dumps(reports,indent=2)+"\n")

if __name__ == "__main__":
    main()
