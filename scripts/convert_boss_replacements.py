"""Convert supplied boss model projects, retaining their visible geometry."""
import base64
import hashlib
import json
import math
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
from convert_vergil_bbmodel import to_bedrock
from convert_vergil_geo import convert

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/wmc"
MODELS = {
    "lady": "Lady_DMC3_v1",
    "trish": "Trish_v1",
    "dante_dt": "Dante_Devil_Trigger_v1",
    "dante_sdt": "Dante_SDT_v1",
}

def visible_project(project):
    """Resolve BB5 group UUID references, excluding hidden prop subtrees."""
    groups = {group["uuid"]: group for group in project.get("groups", [])}
    hidden = set()

    def expand(node, excluded=False):
        if isinstance(node, str):
            if excluded:
                hidden.add(node)
            return node
        group = {**groups.get(node["uuid"], {}), **node}
        excluded = excluded or not group.get("visibility", True) or not group.get("export", True)
        group["children"] = [expand(child, excluded) for child in node["children"]]
        if excluded:
            group["export"] = False
        return group

    project["outliner"] = [expand(node) for node in project["outliner"]]
    for element in project["elements"]:
        # These authored packs use conventional east=+X face names (the
        # eye/face atlas is on east), unlike the imported Nero BB project.
        # Normalize to the saved Bedrock-import convention of our bridge.
        faces = element["faces"]
        faces["east"], faces["west"] = faces["west"], faces["east"]
        if element["uuid"] in hidden:
            element["export"] = False
    return project

def main():
    reports = {}
    for key, name in MODELS.items():
        source = MODEL_SOURCE / f"geo/{name}.bbmodel"
        project = visible_project(json.loads(source.read_text()))
        geo = to_bedrock(project)
        mesh, report = convert(geo)
        geo_path = MODEL_SOURCE / f"geo/{key}.geo.json"
        mesh_path = ASSETS / f"animmodels/entity/{key}.json"
        atlas_path = ASSETS / f"textures/entities/{key}_model.png"
        geo_path.write_text(json.dumps(geo, indent=2) + "\n")
        mesh_path.write_text(json.dumps(mesh, separators=(",", ":")) + "\n")
        embedded = project["textures"][0]["source"]
        assert embedded.startswith("data:image/png;base64,")
        atlas_path.write_bytes(base64.b64decode(embedded.split(",", 1)[1], validate=True))
        v = mesh["vertices"]["positions"]["array"]
        report["maximum_height"] = max(v[2::3])
        report["horizontal_radius"] = max(math.hypot(v[i], v[i+1]) for i in range(0, len(v), 3))
        report["excluded_hidden_cubes"] = len(project["elements"]) - report["cubes"]
        report["hashes"] = {str(p.relative_to(ROOT)): hashlib.sha256(p.read_bytes()).hexdigest()
                            for p in (source, geo_path, mesh_path, atlas_path)}
        reports[key] = report
        print(key, report["cubes"], report["faces"], report["maximum_height"], report["horizontal_radius"])
    (ROOT / "legacy-reference/boss-model-replacements.json").write_text(json.dumps(reports, indent=2) + "\n")

if __name__ == "__main__":
    main()
