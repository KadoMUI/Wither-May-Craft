"""Check renderer-facing integration and execute the actual client bootstrap.

The event bus fixture validates wiring; it does not replace a Forge runtime.
"""
import json,pathlib,subprocess,tempfile
from convert_vergil_geo import convert
r=pathlib.Path(__file__).resolve().parents[1]
j=r/'src/main/java/com/voidjam/wmc/port'
fixture={'minecraft:geometry':[{'description':{'texture_width':64,'texture_height':64},
 'bones':[{'name':'0-head.base','pivot':[0,0,0],'cubes':[{'origin':[0,8,0],'size':[2,4,6],
 'uv':{face:{'uv':[0,0],'uv_size':[2,4]} for face in ['north','south','west','east','up','down']}}]}]}]}
mesh,_=convert(fixture)
# East is the imported Blockbench front. EF loads -90 degrees X, then applies
# its renderer's 180 degrees Y. Assert actual world-facing normal, not just UVs.
nx,ny,nz=mesh['vertices']['normals']['array'][36:39]
world=(-nx,nz,ny)
assert world==(0.0,0.0,1.0),world
dt=(j/'client/DevilTriggerClient.java').read_text()
heart=(j/'epicfight/client/HeartpiercerClient.java').read_text()
assert '@Mod.EventBusSubscriber' not in dt and '@Mod.EventBusSubscriber' not in heart
def method(source,signature):
 start=source.index(signature);begin=source.index('{',start);depth=1;end=begin+1
 while depth:
  depth+=(source[end]=='{')-(source[end]=='}');end+=1
 return source[start:end]
register=method(dt,'public static void register(')
heart_register=method(heart,'public static void register(')
# Compile and execute the production registration methods unchanged.
prefix='''import java.util.*;import java.util.function.*;
public class BootstrapFixture {
 static class Keys {} static class Layers {} static class Hud {}
 static class Registration {
  static void keys(Keys e) {} static void layers(Layers e) {} static void hud(Hud e) {}
 }
 static class Input {}
 static class Rebellion { static class Input {}
'''
suffix='''
 }
 public static void main(String[] args) {
  var bus=new net.minecraftforge.eventbus.api.IEventBus();
  register(bus);Rebellion.register();
  if(bus.listeners.size()!=3)throw new AssertionError("DT key/layer/HUD event listeners");
  if(!net.minecraftforge.common.MinecraftForge.EVENT_BUS.handlers.equals(List.of(Input.class,Rebellion.Input.class)))
   throw new AssertionError("DT and Rebellion tick/mouse handlers registered once");
 }
}
'''
with tempfile.TemporaryDirectory() as temp:
 p=pathlib.Path(temp)
 sources={
 'BootstrapFixture.java':prefix+heart_register+'\n}\n'+register+suffix.replace('\n }\n public static','\n public static',1),
 'net/minecraftforge/eventbus/api/IEventBus.java':'''package net.minecraftforge.eventbus.api;
import java.util.*;import java.util.function.*;
public class IEventBus {public final List<Consumer<?>> listeners=new ArrayList<>();
public final List<Class<?>> handlers=new ArrayList<>();
public <T> void addListener(Consumer<T> consumer){listeners.add(consumer);}
public void register(Class<?> clazz){handlers.add(clazz);}}
''',
 'net/minecraftforge/common/MinecraftForge.java':'''package net.minecraftforge.common;
public class MinecraftForge {public static final net.minecraftforge.eventbus.api.IEventBus EVENT_BUS=new net.minecraftforge.eventbus.api.IEventBus();}
'''}
 for name,text in sources.items():
  path=p/name;path.parent.mkdir(parents=True,exist_ok=True);path.write_text(text)
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,*[str(p/name) for name in sources]],check=True)
 subprocess.run(['java','-cp',temp,'BootstrapFixture'],check=True)
entry=(j/'WMCContentPort.java').read_text()
assert 'DevilTriggerClient.register(bus)' in entry and 'HeartpiercerClient.register()' in entry
assert 'EVENT_BUS.register(com.voidjam.wmc.port.deviltrigger.DevilTrigger.class)' in entry
mixin=(j/'mixin/RebellionAttackInputMixin.java').read_text()
assert 'canPlayAttackAnimation' in mixin and 'callback.setReturnValue(false)' in mixin and 'require=1' in mixin
assert 'receiveCanceled=true' in heart
print('PASS: imported front becomes world +Z after loader and renderer yaw; actual DT/Rebellion bootstrap methods compile and register once; common DT registration and required EF attack-input guard wired.')
print('Event bus contract fixture and renderer math; full Forge startup and physical input remain unverified.')
