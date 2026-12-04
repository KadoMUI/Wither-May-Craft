#!/usr/bin/env python3
"""Extract original definitions verbatim; never substitute target animations.

CFR output is a reference, not compilable port code. Original JAR bytes are the
authority; every extracted resource and selected class has a recorded SHA-256.
"""
import argparse
import hashlib
import json
import re
import shutil
import zipfile
from pathlib import Path


def assignment(source, name):
    match = re.search(r"^        " + re.escape(name) + r" = ", source, re.M)
    if not match:
        raise ValueError(f"Missing definition: {name}")
    start = match.start()
    depth = 0
    quote = None
    escaped = False
    for i in range(match.end(), len(source)):
        char = source[i]
        if quote:
            if escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == quote:
                quote = None
        elif char in "\"'":
            quote = char
        elif char in "({[":
            depth += 1
        elif char in ")}]":
            depth -= 1
        elif char == ";" and depth == 0:
            return source[start:i + 1]
    raise ValueError(f"Unterminated definition: {name}")


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--workspace", type=Path, required=True)
    parser.add_argument("--epicfight-reference", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    root, output = args.workspace.resolve(), args.output.resolve()
    output.mkdir(parents=True, exist_ok=True)
    wiring = json.loads((root / "moveset-baseline/original-movesets.json").read_text())
    registry_paths = {
        "wom": "wom-legacy/reascer/wom/gameasset/WOMAnimations.java",
        "epicacg": "acg-legacy/com/dfdyz/epicacg/registry/MyAnimations.java",
        "epicfight": "ef-legacy/yesman/epicfight/gameasset/Animations.java",
    }
    registries = {key: (root / value).read_text() for key, value in registry_paths.items()}
    text = json.dumps(wiring)
    selected = {
        "wom": set(re.findall(r"WOMAnimations\.([A-Z0-9_]+)", text)),
        "epicfight": set(re.findall(r"(?<!WOM)Animations\.([A-Z0-9_]+)", text)),
        "epicacg": {"BATTLE_SCYTHE_SA1"},
    }
    # Additional animations invoked by the exact innate/passive implementations.
    skill_paths = [
        "wom-legacy/reascer/wom/skill/weaponinnate/SoulSnatchSkill.java",
        "wom-legacy/reascer/wom/skill/weaponinnate/TrueBerserkSkill.java",
        "wom-legacy/reascer/wom/skill/weaponpassive/RuinePassive.java",
        "wom-legacy/reascer/wom/skill/dodges/DodgeMasterSkill.java",
        "acg-legacy/com/dfdyz/epicacg/efmextra/skills/SimpleWeaponSASkill.java",
    ]
    for path in skill_paths:
        selected["wom"].update(re.findall(r"WOMAnimations\.([A-Z0-9_]+)", (root / path).read_text()))
    definitions = {}
    while True:
        previous = {key: set(value) for key, value in selected.items()}
        for namespace, names in selected.items():
            definitions[namespace] = {name: assignment(registries[namespace], name) for name in sorted(names)}
            for definition in definitions[namespace].values():
                for prefix, target in [("WOMAnimations", "wom"), ("MyAnimations", "epicacg"), ("Animations", "epicfight")]:
                    references = re.findall(r"(?<!\w)" + prefix + r"\.([A-Z0-9_]+)", definition)
                for reference in references:
                        if re.search(r"^        " + reference + " = ", registries[target], re.M):
                            selected[target].add(reference)
                # Registry lambdas also refer to fields without a class qualifier.
                for reference in set(re.findall(r"\b[A-Z][A-Z0-9_]+\b", definition)):
                    if re.search(r"^        " + reference + " = ", registries[namespace], re.M):
                        selected[namespace].add(reference)
        if selected == previous:
            break
    jars = {
        "wom": root / "upload/WeaponsOfMiracles-18.1.7.38.jar",
        "epicacg": root / "upload/epicacg-18.5.21.3.fix3.jar",
        "epicfight": args.epicfight_reference,
    }
    manifest = {"status": "Extracted reference; runtime port pending", "animations": {}, "assets": [], "classes": []}
    source_candidates = list((root / "wom-legacy").rglob("*.java")) + list((root / "acg-legacy").rglob("*.java"))
    chosen_sources = {root / path for path in skill_paths}
    for namespace, entries in definitions.items():
        with zipfile.ZipFile(jars[namespace]) as jar:
            records = {}
            for name, definition in entries.items():
                target = output / "definitions" / namespace / (name + ".java.txt")
                target.parent.mkdir(parents=True, exist_ok=True)
                target.write_text(definition + "\n")
                paths = sorted(set(re.findall(r'"(biped/[^"\s]+)"', definition)))
                clips = []
                for path in paths:
                    clip = f"assets/{namespace}/animmodels/animations/{path}.json"
                    if clip not in jar.namelist():
                        continue
                    clips.append(clip)
                    for asset in [clip, str(Path(clip).parent / "data" / Path(clip).name)]:
                        if asset not in jar.namelist() or any(item["path"] == asset for item in manifest["assets"]):
                            continue
                        data = jar.read(asset)
                        destination = output / "resources" / asset
                        destination.parent.mkdir(parents=True, exist_ok=True)
                        destination.write_bytes(data)
                        manifest["assets"].append({"path": asset, "sha256": hashlib.sha256(data).hexdigest(), "bytes": len(data)})
                if not clips:
                    raise ValueError(f"No embedded animation clip found for {namespace}:{name}")
                constructors = re.findall(r"new (\w+Animation)\(", definition)
                for candidate in source_candidates:
                    if candidate.stem not in {"WOMAnimations", "MyAnimations", "WOMSkills", "MySkills"} and re.search(r"\b" + re.escape(candidate.stem) + r"\b", definition):
                        chosen_sources.add(candidate)
                records[name] = {"definition": str(target.relative_to(output)), "sha256": hashlib.sha256((definition + "\n").encode()).hexdigest(), "clips": clips, "constructors": constructors}
            manifest["animations"][namespace] = records
    # Preserve the complete custom implementation and local imported helpers.
    while True:
        before = set(chosen_sources)
        for source in before:
            imported = re.findall(r"^import ((?:reascer\.wom|com\.dfdyz\.epicacg)\.[\w.]+);", source.read_text(), re.M)
            for qualified in imported:
                if qualified.rsplit(".", 1)[-1] in {"WOMAnimations", "MyAnimations", "WOMSkills", "MySkills"}:
                    continue
                for candidate in source_candidates:
                    if str(candidate).endswith(qualified.replace(".", "/") + ".java"):
                        chosen_sources.add(candidate)
        if before == chosen_sources:
            break
    for source in sorted(chosen_sources):
        package = re.search(r"^package ([\w.]+);", source.read_text(), re.M).group(1)
        destination = output / "source-reference" / package.replace(".", "/") / source.name
        destination.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(source, destination)
        namespace = "wom" if package.startswith("reascer") else "epicacg"
        class_path = package.replace(".", "/") + "/" + source.stem + ".class"
        with zipfile.ZipFile(jars[namespace]) as jar:
            data = jar.read(class_path)
        manifest["classes"].append({"path": class_path, "source": str(destination.relative_to(output)), "sha256": hashlib.sha256(data).hexdigest()})
    shutil.copyfile(root / "moveset-baseline/original-movesets.json", output / "original-movesets.json")
    (output / "manifest.json").write_text(json.dumps(manifest, indent=2) + "\n")
    print(json.dumps({"animations": {key: len(value) for key, value in definitions.items()}, "assets": len(manifest["assets"]), "classes": len(manifest["classes"])}))


if __name__ == "__main__":
    main()
