"""Convert the supplied Dante Blockbench project to Epic Fight's skinned mesh.

The project is in Blockbench's saved Bedrock coordinate system.  Reuse the
reviewed inverse bridge so coordinates and per-face UVs are transformed exactly
once.  The embedded atlas is copied byte-for-byte.
"""
from pathlib import Path
MODEL_SOURCE = Path(__file__).resolve().parents[1] / 'model-source'
import base64
import hashlib
import json
import math

from convert_vergil_bbmodel import to_bedrock
from convert_vergil_geo import convert


def main():
    root = Path(__file__).resolve().parents[1]
    assets = root / "src/main/resources/assets/wmc"
    source = MODEL_SOURCE / "geo/Dante_Smirk_v3.bbmodel"
    project = json.loads(source.read_text())

    geo = to_bedrock(project)
    mesh, report = convert(geo)

    geo_path = MODEL_SOURCE / "geo/dante.geo.json"
    mesh_path = assets / "animmodels/entity/dante_human.json"
    texture_path = assets / "textures/entities/dante_human.png"
    geo_path.write_text(json.dumps(geo, indent=2) + "\n")
    mesh_path.write_text(json.dumps(mesh, separators=(",", ":")) + "\n")

    embedded = project["textures"][0]["source"]
    assert embedded.startswith("data:image/png;base64,")
    texture_path.write_bytes(base64.b64decode(embedded.split(",", 1)[1], validate=True))

    report.update(
        source=str(source.relative_to(root)),
        mesh=str(mesh_path.relative_to(root)),
        texture=str(texture_path.relative_to(root)),
        phase_scope=[1, 3],
        texture_copied_verbatim=True,
    )
    for name, path in [
        ("bbmodel_sha256", source),
        ("geo_sha256", geo_path),
        ("texture_sha256", texture_path),
        ("mesh_sha256", mesh_path),
    ]:
        report[name] = hashlib.sha256(path.read_bytes()).hexdigest()

    positions = mesh["vertices"]["positions"]["array"]
    report["maximum_height"] = max(positions[2::3])
    report["horizontal_radius"] = max(
        math.hypot(positions[i], positions[i + 1])
        for i in range(0, len(positions), 3)
    )
    provenance = root / "legacy-reference/dante-model-pass/provenance.json"
    provenance.write_text(json.dumps(report, indent=2) + "\n")
    print({key: report[key] for key in ["cubes", "faces", "vertices", "maximum_height", "horizontal_radius"]})


if __name__ == "__main__":
    main()
