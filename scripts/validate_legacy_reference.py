#!/usr/bin/env python3
"""Check recovered definitions and resources against their immutable hashes."""
import hashlib
import json
from pathlib import Path

root = Path(__file__).resolve().parents[1]
reference = root / "legacy-reference/extracted"
manifest = json.loads((reference / "manifest.json").read_text())


def check(path, expected):
    actual = hashlib.sha256(path.read_bytes()).hexdigest()
    if actual != expected:
        raise AssertionError(f"Original bytes changed: {path}")


for asset in manifest["assets"]:
    check(reference / "resources" / asset["path"], asset["sha256"])
for namespace, definitions in manifest["animations"].items():
    for name, definition in definitions.items():
        check(reference / definition["definition"], definition["sha256"])
        for clip in definition["clips"]:
            assert any(asset["path"] == clip for asset in manifest["assets"]), (namespace, name, clip)
ported = []
for name in ("ported-living-assets.json", "ported-combat-assets.json"):
    for asset in json.loads((root / "legacy-reference" / name).read_text()):
        check(root / asset["ported"], asset["sha256"])
        check(reference / "resources" / asset["original"], asset["sha256"])
        ported.append(asset)
for asset in json.loads((root / "legacy-reference/ported-shooting-support-assets.json").read_text()):
    check(root / asset["ported"], asset["sha256"])
assert len({asset["ported"] for asset in ported}) == len(ported), "Duplicate ported asset paths"
assert not list((root / "src/main/resources/assets/wmc/animmodels/animations/legacy").rglob("*yamato*"))
comparison = json.loads((root / "legacy-reference/epicfight-reference-comparison.json").read_text())
assert comparison["all_compared_records_identical"]
print(f"Verified {sum(map(len, manifest['animations'].values()))} original definitions, "
      f"{len(manifest['assets'])} reference assets, {len(ported)} unchanged ported legacy assets; Yamato excluded.")
print("This verifies extraction and copied bytes, not full runtime moveset parity.")
