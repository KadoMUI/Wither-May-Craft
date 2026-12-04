#!/usr/bin/env python3
"""Optionally fetch Forge's Minecraft 1.20.1 library inputs in parallel.

Normal Gradle builds fetch these themselves. This helper is useful on a fresh
machine with a slow Maven fallback path. It does not modify source or game files.
Uses the official Mojang version manifest and verifies every library's SHA-1.
"""
import concurrent.futures
import hashlib
import json
import os
from pathlib import Path
import urllib.request

VERSION = "1.20.1"
CACHE = Path(os.environ.get("GRADLE_USER_HOME", Path.home() / ".gradle")) / "caches/forge_gradle/maven_downloader"


def read(url):
    request = urllib.request.Request(url, headers={"User-Agent": "Gradle/8.1.1"})
    with urllib.request.urlopen(request, timeout=30) as response:
        return response.read()


def fetch(artifact):
    destination = CACHE / artifact["path"]
    if destination.is_file() and hashlib.sha1(destination.read_bytes()).hexdigest() == artifact["sha1"]:
        return
    data = read(artifact["url"])
    if hashlib.sha1(data).hexdigest() != artifact["sha1"]:
        raise ValueError(f"Checksum mismatch: {artifact['path']}")
    destination.parent.mkdir(parents=True, exist_ok=True)
    temporary = destination.with_suffix(destination.suffix + ".tmp")
    temporary.write_bytes(data)
    temporary.replace(destination)
    destination.with_suffix(destination.suffix + ".md5").write_text(hashlib.md5(data).hexdigest())


if __name__ == "__main__":
    manifest = json.loads(read("https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"))
    release = next(version for version in manifest["versions"] if version["id"] == VERSION)
    metadata = read(release["url"])
    if hashlib.sha1(metadata).hexdigest() != release["sha1"]:
        raise ValueError("Minecraft version metadata checksum mismatch")
    artifacts = [library["downloads"]["artifact"] for library in json.loads(metadata)["libraries"]]
    with concurrent.futures.ThreadPoolExecutor(max_workers=12) as pool:
        list(pool.map(fetch, artifacts))
    print(f"Verified {len(artifacts)} Minecraft {VERSION} library artifacts in Forge's cache.")
