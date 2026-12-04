"""Validate archived ACG assets and original definition literals; not a complete parity proof."""
from pathlib import Path
import hashlib,json,re
root=Path(__file__).resolve().parents[1]
def numbers(s):
 s=re.sub(r'/\*.*?\*/|//[^\n]*','',s,flags=re.S)
 s=re.sub(r'"(?:\\.|[^"\\])*"','""',s)
 return re.findall(r'(?<![\w.])(?:\d+\.\d*|\d+)(?:[eE][+-]?\d+)?[fFdDlL]?(?![\w.])',s)
old=(root/'legacy-reference/extracted/definitions/epicacg/BATTLE_SCYTHE_SA1.java.txt').read_text()
new=(root/'legacy-reference/retired-acg/src/main/java/com/voidjam/occ/port/epicfight/acg/LegacyACGAnimations.java').read_text()
old=old[:old.index('.addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS')]
new=new[new.index('LegacyACGBasicAttackAnimation animation ='):new.index('   animation.addEvents(')]
assert numbers(old)==numbers(new), 'Original constructor/phase/property constants changed'
ref=root/'legacy-reference/extracted/source-reference/com/dfdyz/epicacg'
old=(ref/'utils/MoveCoordFuncUtils.java').read_text();new=(root/'legacy-reference/retired-acg/src/main/java/com/voidjam/occ/port/epicfight/acg/LegacyACGMoveCoord.java').read_text()
assert numbers(old)==numbers(new), 'Original tracking constants changed'
old=(ref/'client/particle/MyTextureSheetParticle.java').read_text();old=old[:old.index('    @OnlyIn(value=Dist.CLIENT)\n    public static class BloodThirstyProvider')]
new=(root/'legacy-reference/retired-acg/src/main/java/com/voidjam/occ/port/epicfight/client/LegacyACGBlackKnightParticle.java').read_text()
assert numbers(old)==numbers(new), 'Original Black Knight effect constants changed'
for asset in json.loads((root/'legacy-reference/ported-acg-support-assets.json').read_text()):
 assert hashlib.sha256((root/asset['ported']).read_bytes()).hexdigest()==asset['sha256'],asset['ported']
assert json.loads((root/'legacy-reference/retired-acg/src/main/resources/data/occ/skill_parameters/legacy_battle_scythe_sa.json').read_text())=={'consumption':50.0}
print('PASS: archived original ACG seven-phase constructor/property literals, tracking constants, hit-particle constants and four unchanged support assets.')
print('Client rendering and full inherited-engine parity require further verification.')

# The tooltip API is client-only in modern EF; preserve its original source contract.
skill=(root/'legacy-reference/retired-acg/src/main/java/com/voidjam/occ/port/epicfight/acg/LegacyACGSkill.java').read_text()
tooltip=skill[skill.index(' @Override public List<Component>'):]
assert tooltip.count('lines.add(')==2
assert 'Component.translatable(key).withStyle(ChatFormatting.WHITE)' in tooltip
assert 'String.format("[%.0f]", consumption)' in tooltip and 'ChatFormatting.AQUA' in tooltip
assert 'Component.translatable(key + ".tooltip").withStyle(ChatFormatting.DARK_GRAY)' in tooltip
assert 'registerPropertiesToAnimation() { return this; }' in skill
print('PASS: original two-line tooltip contract and modern reload preservation of phase-local properties.')
