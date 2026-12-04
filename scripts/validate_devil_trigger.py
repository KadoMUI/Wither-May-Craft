"""Validate original DT assets and run the actual transformation meter on Java 17."""
from pathlib import Path
import hashlib,json,subprocess,tempfile
root=Path(__file__).resolve().parents[1]
ref=root/'legacy-reference/devil-trigger-pass'
for entry in json.loads((ref/'asset-provenance.json').read_text()):
 assert hashlib.sha256((root/entry['target']).read_bytes()).hexdigest()==entry['sha256'],entry
old=(ref/'original-bytecode.txt').read_text()
assert 'particle dust_color_transition 0.502 0.000 1.000 1 1.000 0.000 0.000 ~ ~.5 ~ 0.2 1 0.2 0 4 normal' in old
armor=(root/'src/main/java/com/voidjam/wmc/port/DevilTriggerArmorItem.java').read_text()
assert 'server.sendParticles(AURA' in armor and 'equipped == stack' not in armor
base=root/'src/main/java/com/voidjam/wmc/port'
server=(base/'deviltrigger/DevilTrigger.java').read_text()
assert server.count('addTransientModifier')==2
assert 'damage.removeModifier(DAMAGE_ID)' in server and 'speed.removeModifier(SPEED_ID)' in server
assert 'TickEvent.Phase.END' in server and 'instanceof ServerPlayer' in server
assert 'Math.min(event.getAmount(), event.getEntity().getHealth())' in server
assert all(x in server for x in ['PlayerLoggedInEvent','PlayerLoggedOutEvent','LivingDeathEvent','PlayerRespawnEvent','PlayerChangedDimensionEvent','StartTracking','PlayerEvent.Clone'])
equipment=(base/'deviltrigger/DevilTriggerEquipment.java').read_text()
assert 'original.save(new CompoundTag())' in equipment and 'ItemStack.of(saved.getCompound(slot.getName()))' in equipment
assert equipment.index('data.put(BACKUP, saved)') < equipment.index('player.setItemSlot(slot, createArmor(slot))')
assert 'Enchantments.BINDING_CURSE' in equipment and 'putBoolean("Unbreakable", true)' in equipment
assert 'data.remove(BACKUP)' in equipment and 'preventDroppedArmor' in equipment and 'purgeLooseArmor' in equipment
assert 'DevilTriggerEquipment.update(player, state.active())' in server and 'DevilTriggerEquipment.update(player, false)' in server
assert 'DevilTriggerEquipment.recoverClone(original, player)' in server
assert '!(item.get() instanceof DevilTriggerArmorItem)' in (base/'WMCContentPort.java').read_text()
data=root/'src/main/resources/data/wmc'
assert not list((data/'recipes').glob('dtarmor_*.json'))
assert not list((data/'advancements/recipes').rglob('dtarmor_*.json'))
network=(base/'deviltrigger/DevilTriggerNetwork.java').read_text()
assert 'NetworkDirection.PLAY_TO_SERVER' in network and 'NetworkDirection.PLAY_TO_CLIENT' in network
assert 'TRACKING_ENTITY_AND_SELF' in network
for p in [base/'client/DevilTriggerArmorLayer.java',base/'epicfight/client/DevilTriggerEpicFightClient.java']:
 assert 'setItemSlot(' not in p.read_text() and '.set(' not in p.read_text(),p
assert 'getHumanoidArmorModel' in (base/'epicfight/client/DevilTriggerEpicFightClient.java').read_text()
assert 'getFirstPersonRenderer' in (base/'epicfight/client/DevilTriggerEpicFightClient.java').read_text()
client=(base/'client/DevilTriggerClient.java').read_text()
assert 'registerAboveAll' in client and 'RegisterKeyMappingsEvent' in client and 'RenderArmEvent' in client and 'STATES.clear()' in client
settings=(base/'deviltrigger/DevilTriggerSettings.java').read_text()
commands=(base/'deviltrigger/DevilTriggerCommands.java').read_text()
assert 'extends SavedData' in settings and 'setDirty()' in settings and 'getDataStorage().computeIfAbsent' in settings
assert 'IntegerArgumentType.integer(1, 999)' in commands and 'hasPermission(2)' in commands
assert 'DevilTrigger.refreshCapacity(player)' in commands
assert 'DevilTriggerCommands.class' in (base/'WMCContentPort.java').read_text()
assert 'writeVarInt(packet.capacity)' in network and 'buffer.readVarInt()' in network
assert 'charge / capacity' in client and 'Math.min(DevilTriggerMeter.MINIMUM_ACTIVATION, capacity)' in client
assert server.count('DevilTriggerSettings.get(player.getServer()).capacity()') >= 1
with tempfile.TemporaryDirectory() as directory:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',directory,
  str(base/'deviltrigger/DevilTriggerMeter.java'),str(root/'src/coretest/java/com/voidjam/wmc/port/deviltrigger/DevilTriggerMeterTests.java')],check=True)
 subprocess.run(['java','-cp',directory,'com.voidjam.wmc.port.deviltrigger.DevilTriggerMeterTests'],check=True)
print('PASS: original two armor textures, per-piece aura contract, server/client wiring, lifecycle cleanup, transformation-only armor and client overlay source checks.')
print('Forge/Epic Fight compile, server tests, native rendering and multiplayer remain unverified.')
