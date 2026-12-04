package com.voidjam.wmc.port.mephisto;

import com.voidjam.wmc.port.Ballistics;
import com.voidjam.wmc.port.epicfight.LegacyShootingAnimations;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class MephistoGameTests {
    @GameTest(template="empty")
    public static void firearmsStripTheCloak(GameTestHelper helper) {
        var level=helper.getLevel();
        var demon=MephistoEntities.MEPHISTO.get().create(level);
        demon.moveTo(helper.absoluteVec(new Vec3(2,2,2)));
        level.addFreshEntity(demon);
        var player=FakePlayerFactory.getMinecraft(level);
        player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        var types=level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE);
        var melee=player.damageSources().playerAttack(player);
        var nativeGun=new EpicFightDamageSource(types.getHolderOrThrow(DamageTypes.PLAYER_ATTACK),player,player,null)
            .setAnimation(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1);
        var hitscan=new DamageSource(types.getHolderOrThrow(Ballistics.BULLET),player,player);
        helper.assertTrue(demon.getMaxHealth()==60 && demon.cloaked(),"Spawn has 60 HP and cloak");
        helper.assertTrue(!demon.hurt(melee,5) && demon.getHealth()==60,"Cloak blocks melee");
        helper.assertTrue(demon.hurt(nativeGun,5) && demon.cloaked(),"Native gun contact counts");
        demon.invulnerableTime=0;
        helper.assertTrue(demon.hurt(hitscan,5) && !demon.cloaked(),"10 cumulative firearm damage strips cloak");
        demon.invulnerableTime=0;
        helper.assertTrue(demon.hurt(melee,5),"Melee damages exposed Mephisto");
        demon.discard();
        helper.succeed();
    }
}
