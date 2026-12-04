"""Catch phase/event/property numeric changes introduced during API adaptation.
This checks the registered definition text; it does not establish engine parity.
"""
import re
from pathlib import Path
root = Path(__file__).resolve().parents[1]
source = (root / 'src/main/java/com/voidjam/wmc/port/epicfight/LegacyShootingAnimations.java').read_text()
names = re.findall(r'public static AnimationAccessor<\w+> (\w+);', source)
def numbers(text):
    text = re.sub(r'"(?:\\.|[^"\\])*"', '""', text)
    return re.findall(r'(?<![\w.])(?:\d+\.\d*|\d+)(?:[eE][+-]?\d+)?[fFdDlL]?(?![\w.])', text)
for name in names:
    original = (root / f'legacy-reference/extracted/definitions/wom/{name}.java.txt').read_text()
    start = source.index(f'        {name} = builder.nextAccessor(')
    match = re.search(r'\n        [A-Z_0-9]+ = builder.nextAccessor', source[start+9:])
    end = start + 9 + match.start() if match else -1
    if end < 0:
        end = source.index('\n }', start)
    converted = source[start:end]
    assert numbers(original) == numbers(converted), f'Original numeric definitions changed: {name}'
print(f'PASS: original numeric phase/property/event sequences preserved for {len(names)} shooting definitions.')
print('This checks adaptation literals, not complete moveset or inherited-engine behavior.')

def class_numbers(text):
    text = text[text.index('public class '):]
    text = re.sub(r'/\*.*?\*/|//[^\n]*', '', text, flags=re.S)
    return numbers(text)
for original, ported in [
    ('animation/attacks/EnderblasterShootAttackAnimation.java', 'animation/EnderblasterShootAttackAnimation.java'),
    ('world/entity/projectile/EnderBullet.java', 'projectile/LegacyEnderBullet.java'),
    ('client/particle/EnderblasterbulletParticle.java', 'client/LegacyEnderBulletParticle.java'),
    ('client/particle/EnderblasterbulletHitParticle.java', 'client/LegacyEnderBulletHitParticle.java'),
]:
    old = (root / 'legacy-reference/extracted/source-reference/reascer/wom' / original).read_text()
    new = (root / 'src/main/java/com/voidjam/wmc/port/epicfight' / ported).read_text()
    assert class_numbers(old) == class_numbers(new), f'Original numeric behavior changed: {ported}'
print('PASS: original numeric sequences preserved in attack, projectile and two impact particle implementations.')
