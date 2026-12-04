"""Build a stationary, ten-swing animation from WMC's existing right-handed sword motion.

The supplied Argosax mesh already binds its sword arm to the BIPED right arm.
Retiming the source motion as alternating forward/reverse sweeps creates a
continuous three-second attack without changing the legacy clip.
"""
import json
from pathlib import Path

import numpy as np
from scipy.spatial.transform import Rotation, Slerp

ROOT = Path(__file__).resolve().parents[1]
ANIMATIONS = ROOT / "src/main/resources/assets/wmc/animmodels/animations"
source = json.loads((ANIMATIONS / "legacy/biped/combat/ruine_auto_2.json").read_text())
bind = {}

def collect(joint):
    bind[joint["name"]] = joint["transform"]
    for child in joint.get("children", []):
        collect(child)

for joint in source["armature"]["hierarchy"]:
    collect(joint)

# The first native sweep has its contact at .25-.30. Stretch its wind-up
# and contact into a six-tick segment, then reverse the sweep on odd strikes.
# Hold the lower body's reference pose so movement is driven by the server.
times = [round(t / 60, 6) for t in range(181)]
stroke = np.array([.05 + .28 * (t % 18) / 18 if (t // 18) % 2 == 0
                   else .33 - .28 * (t % 18) / 18
                   for t in range(181)])
moving = {"Torso", "Chest", "Head", "Shoulder_R", "Arm_R", "Hand_R", "Tool_R", "Elbow_R",
          "Shoulder_L", "Arm_L", "Hand_L", "Tool_L", "Elbow_L"}
tracks = []
for track in source["animation"]:
    name = track["name"]
    if name not in moving:
        tracks.append({"name": name, "time": [0, 3], "transform": [bind[name], bind[name]]})
        continue
    key_times = np.array(track["time"])
    matrices = np.array(track["transform"]).reshape(-1, 4, 4)
    rotations = Slerp(key_times, Rotation.from_matrix(matrices[:, :3, :3]))(stroke).as_matrix()
    output = np.repeat(np.eye(4)[None, :, :], len(times), axis=0)
    output[:, :3, :3] = rotations
    for axis in range(3):
        output[:, axis, 3] = np.interp(stroke, key_times, matrices[:, axis, 3])
    tracks.append({"name": name, "time": times, "transform": np.round(output.reshape(-1, 16), 6).tolist()})

target = ANIMATIONS / "finalboss/argosax_sword_frenzy.json"
target.parent.mkdir(parents=True, exist_ok=True)
target.write_text(json.dumps({"armature": source["armature"], "animation": tracks}, separators=(",", ":")) + "\n")
print("Wrote", len(tracks), "joint tracks, exactly three seconds")
