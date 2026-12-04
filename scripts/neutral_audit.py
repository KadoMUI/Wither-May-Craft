"""Invert only this pass's explicit damage hooks and target-goal substitutions."""
import re

def restore_previous(current,previous):
 current=re.sub(r'\n        // BEGIN NEUTRAL BOSS PROVOCATION\n        com\.voidjam\.wmc\.port\.boss\.BossProvocation\.hit\((?:this|original),source,amount\);\n        // END NEUTRAL BOSS PROVOCATION\n','',current)
 old=re.search(r'targetSelector.addGoal\(1,\s*new HurtByTargetGoal\(this\)\);\s*targetSelector.addGoal\(2,\s*new NearestAttackableTargetGoal<>\(this,\s*Player.class,\s*true\)\);',previous)
 if old:current=current.replace('targetSelector.addGoal(1,new com.voidjam.wmc.port.boss.ProvokedPlayerGoal(this));',old.group())
 for line in previous.splitlines(True):
  if re.match(r'import net.minecraft.world.entity.ai.goal.target\.(?:\*|HurtByTargetGoal|NearestAttackableTargetGoal);',line):
   # Insert exactly at its previous import position.
   preceding=previous[:previous.index(line)].splitlines(True)[-1]
   current=current.replace(preceding,preceding+line,1)
 return current
