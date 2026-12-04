"""Bake the authored 512px Blockbench cuboids into the native full-bright orb mesh."""
import json
import struct
from pathlib import Path

from convert_lesser_demons import quad_vertices

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / 'model-source/orbs'
ASSETS = ROOT / 'src/main/resources/assets/wmc'
MESH = ASSETS / 'orbs'
TEXTURES = ASSETS / 'textures/entities/orbs'


def convert():
    MESH.mkdir(parents=True, exist_ok=True)
    TEXTURES.mkdir(parents=True, exist_ok=True)
    for color in ('Red', 'Green', 'White', 'Blue', 'Purple', 'Gold'):
        name = color + '_Orb'
        project = json.loads((SOURCE / (name + '.bbmodel')).read_text())
        assert project['resolution'] == {'width': 512, 'height': 512}
        assert all(not any(node.get('rotation', [0, 0, 0])) for node in project['outliner'])
        vertices = [v for cube in project['elements'] for v in quad_vertices(cube)]
        assert len(vertices) % 4 == 0
        # Existing shared converter normalizes UVs against a 1024px atlas.
        # Orb atlases use 512px; geometry remains at the authored 16 units/block.
        with (MESH / (name.lower() + '.bin')).open('wb') as stream:
            stream.write(struct.pack('>i', len(vertices)))
            for x, y, z, u, v, nx, ny, nz in vertices:
                stream.write(struct.pack('>8f', x/16, y/16, z/16, u*2, v*2, nx, ny, nz))
        (TEXTURES / (name.lower() + '.png')).write_bytes((SOURCE / (name + '.png')).read_bytes())
        assert min(v[1] for v in vertices) == 0 and max(v[1] for v in vertices) == 4
        print(name, len(vertices), 'vertices, 0.25 blocks tall')


if __name__ == '__main__':
    convert()
