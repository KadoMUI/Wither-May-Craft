package com.voidjam.wmc.port.epicfight;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;

@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class LegacyAnimationGameTests {
    @GameTest(template = "empty")
    public static void originalLivingClipsLoadWithOriginalDurations(GameTestHelper helper) {
        check(helper, LegacyLivingAnimations.ENDERBLASTER_ONEHAND_RUN, 0.5333F, 0.1F, "ENDERBLASTER_ONEHAND_RUN");
        check(helper, LegacyLivingAnimations.ENDERBLASTER_ONEHAND_WALK, 1.0F, 0.1F, "ENDERBLASTER_ONEHAND_WALK");
        check(helper, LegacyLivingAnimations.ENDERBLASTER_TWOHAND_IDLE, 2.0F, 0.15F, "ENDERBLASTER_TWOHAND_IDLE");
        check(helper, LegacyLivingAnimations.HERRSCHER_IDLE, 2.5F, 0.1F, "HERRSCHER_IDLE");
        check(helper, LegacyLivingAnimations.HERRSCHER_RUN, 0.5333F, 0.1F, "HERRSCHER_RUN");
        check(helper, LegacyLivingAnimations.HERRSCHER_WALK, 0.8F, 0.1F, "HERRSCHER_WALK");
        check(helper, LegacyLivingAnimations.RUINE_BLOCK, 2.0F, 0.05F, "RUINE_BLOCK");
        check(helper, LegacyLivingAnimations.RUINE_BOOSTED_IDLE, 2.0F, 0.2F, "RUINE_BOOSTED_IDLE");
        check(helper, LegacyLivingAnimations.RUINE_BOOSTED_WALK, 1.0F, 0.1F, "RUINE_BOOSTED_WALK");
        check(helper, LegacyLivingAnimations.RUINE_RUN, 0.5333F, 0.1F, "RUINE_RUN");
        check(helper, LegacyLivingAnimations.TORMENT_BERSERK_IDLE, 2.1667F, 0.15F, "TORMENT_BERSERK_IDLE");
        check(helper, LegacyLivingAnimations.TORMENT_BERSERK_RUN, 0.5333F, 0.1F, "TORMENT_BERSERK_RUN");
        check(helper, LegacyLivingAnimations.TORMENT_BERSERK_WALK, 0.8333F, 0.1F, "TORMENT_BERSERK_WALK");
        helper.succeed();
    }

    private static void check(GameTestHelper helper, AnimationAccessor<? extends StaticAnimation> accessor,
                              float duration, float transition, String name) {
        helper.assertTrue(accessor != null, name + " must be registered");
        StaticAnimation animation = accessor.get();
        helper.assertTrue(Math.abs(animation.getTotalTime() - duration) < 0.0001F, name + " original clip duration");
        helper.assertTrue(animation.getTransitionTime() == transition, name + " original transition time");
        helper.assertTrue(animation.isRepeat(), name + " must loop");
    }
}
