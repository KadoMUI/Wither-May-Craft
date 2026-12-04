package com.voidjam.wmc.port.vergil;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
/** Native Demon clips on DSD; graph's player skill/summoned-sword events are separate. */
public final class DanteDemonStyle {
 public static AnimationAccessor<? extends StaticAnimation> animation(String id){return YamatoNativeAnimations.resolve(YamatoRepertoire.get(id));}
 public static float damage(String id){return YamatoRepertoire.get(id).damage();}
 public static float convert(String id){return YamatoRepertoire.get(id).convert();}
 private DanteDemonStyle(){}
}
