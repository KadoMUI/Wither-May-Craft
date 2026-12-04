package com.voidjam.wmc.port.epicfight;

import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationRegistryEvent;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Armatures;

/** Original locomotion clips. Weapon binding is a separate port step. */
public final class LegacyLivingAnimations {
    private LegacyLivingAnimations() {}
    public static AnimationAccessor<LegacyMovementAnimation> ENDERBLASTER_ONEHAND_RUN;
    public static AnimationAccessor<LegacyMovementAnimation> ENDERBLASTER_ONEHAND_WALK;
    public static AnimationAccessor<StaticAnimation> ENDERBLASTER_TWOHAND_IDLE;
    public static AnimationAccessor<StaticAnimation> HERRSCHER_IDLE;
    public static AnimationAccessor<LegacyMovementAnimation> HERRSCHER_RUN;
    public static AnimationAccessor<LegacyMovementAnimation> HERRSCHER_WALK;
    public static AnimationAccessor<StaticAnimation> RUINE_BLOCK;
    public static AnimationAccessor<StaticAnimation> RUINE_BOOSTED_IDLE;
    public static AnimationAccessor<LegacyMovementAnimation> RUINE_BOOSTED_WALK;
    public static AnimationAccessor<LegacyMovementAnimation> RUINE_RUN;
    public static AnimationAccessor<StaticAnimation> TORMENT_BERSERK_IDLE;
    public static AnimationAccessor<LegacyMovementAnimation> TORMENT_BERSERK_RUN;
    public static AnimationAccessor<LegacyMovementAnimation> TORMENT_BERSERK_WALK;

    public static AnimationAccessor<LegacyAimAnimation> ENDERBLASTER_ONEHAND_AIMING;
    public static AnimationAccessor<LegacyAimAnimation> ENDERBLASTER_TWOHAND_AIMING;

    public static void register(AnimationRegistryEvent event) {
        event.newBuilder("wmc", builder -> {
            LegacyCombatAnimations.register(builder);
            com.voidjam.wmc.port.finalboss.ArgosaxAnimations.register(builder);
            RebellionAnimations.register(builder);
            com.voidjam.wmc.port.epicfight.heartpiercer.HeartpiercerAnimations.register(builder);
            SwordAnimations.register(builder);
            RedQueenAnimations.register(builder);
            com.voidjam.wmc.port.epicfight.redqueen.RedQueenSkills.animations(builder);
            com.voidjam.wmc.port.epicfight.solar.RedQueenSolarSpecial.animations(builder);
            LegacyShootingAnimations.register(builder);
            ENDERBLASTER_ONEHAND_AIMING = builder.nextAccessor("legacy/biped/skill/enderblaster_onehand_aiming", accessor -> new LegacyAimAnimation(accessor, "legacy/biped/skill/enderblaster_onehand_aiming_up", "legacy/biped/skill/enderblaster_onehand_aiming_down", "legacy/biped/skill/enderblaster_onehand_aiming_layed", Armatures.BIPED));
            ENDERBLASTER_TWOHAND_AIMING = builder.nextAccessor("legacy/biped/skill/enderblaster_twohand_aiming", accessor -> new LegacyAimAnimation(accessor, "legacy/biped/skill/enderblaster_twohand_aiming_up", "legacy/biped/skill/enderblaster_twohand_aiming_down", "legacy/biped/skill/enderblaster_twohand_aiming_layed", Armatures.BIPED));
            ENDERBLASTER_ONEHAND_RUN = builder.nextAccessor("legacy/biped/living/enderblaster_onehand_run", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            ENDERBLASTER_ONEHAND_WALK = builder.nextAccessor("legacy/biped/living/enderblaster_onehand_walk", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            ENDERBLASTER_TWOHAND_IDLE = builder.nextAccessor("legacy/biped/living/enderblaster_twohand_idle", accessor -> new StaticAnimation(0.15f, true, accessor, Armatures.BIPED));
            HERRSCHER_IDLE = builder.nextAccessor("legacy/biped/living/herrscher_idle", accessor -> new StaticAnimation(0.1f, true, accessor, Armatures.BIPED));
            HERRSCHER_RUN = builder.nextAccessor("legacy/biped/living/herrscher_run", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            HERRSCHER_WALK = builder.nextAccessor("legacy/biped/living/herrscher_walk", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            RUINE_BLOCK = builder.nextAccessor("legacy/biped/skill/ruine_block", accessor -> new StaticAnimation(0.05f, true, accessor, Armatures.BIPED));
            RUINE_BOOSTED_IDLE = builder.nextAccessor("legacy/biped/living/ruine_boosted_idle", accessor -> new StaticAnimation(0.2f, true, accessor, Armatures.BIPED));
            RUINE_BOOSTED_WALK = builder.nextAccessor("legacy/biped/living/ruine_boosted_walk", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            RUINE_RUN = builder.nextAccessor("legacy/biped/living/ruine_run", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            TORMENT_BERSERK_IDLE = builder.nextAccessor("legacy/biped/living/torment_berserk_idle", accessor -> new StaticAnimation(0.15f, true, accessor, Armatures.BIPED));
            TORMENT_BERSERK_RUN = builder.nextAccessor("legacy/biped/living/torment_berserk_run", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
            TORMENT_BERSERK_WALK = builder.nextAccessor("legacy/biped/living/torment_berserk_walk", accessor -> new LegacyMovementAnimation(0.1f, true, accessor, Armatures.BIPED));
        });
    }
}
