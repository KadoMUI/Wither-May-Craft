package com.voidjam.wmc.port.finalboss;

import com.voidjam.wmc.port.Ballistics;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.LegacyEntities;
import com.voidjam.wmc.port.epicfight.LegacyShootingAnimations;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import reascer.wom.gameasset.animations.weapons.AnimsNapoleon;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class MundusGunGameTests {
    @GameTest(template="empty")
    public static void nativeGunContactsOpenMundusStun(GameTestHelper helper) {
        var level=helper.getLevel();
        var boss=FinalBossEntities.MUNDUS.get().create(level);
        boss.moveTo(helper.absoluteVec(new Vec3(2,2,2)));
        boss.setNoAi(true);
        level.addFreshEntity(boss);
        var player=FakePlayerFactory.getMinecraft(level);
        player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        player.setHealth(20);
        player.moveTo(boss.position().add(0,0,5));
        player.setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(WMCContentPort.BLUE_ROSE.get()));
        var damageTypes=level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE);
        var melee=player.damageSources().playerAttack(player);
        var nativeGun=new EpicFightDamageSource(damageTypes.getHolderOrThrow(DamageTypes.PLAYER_ATTACK),player,player,null)
            .setAnimation(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1);
        var nativePair=new EpicFightDamageSource(damageTypes.getHolderOrThrow(DamageTypes.PLAYER_ATTACK),player,player,null)
            .setAnimation(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO);
        var cannon=new EpicFightDamageSource(damageTypes.getHolderOrThrow(DamageTypes.PLAYER_ATTACK),player,player,null)
            .setAnimation(AnimsNapoleon.NAPOLEON_SHOOT_1);
        var bullet=new LegacyEnderBullet(LegacyEntities.LEGACY_ENDERBLAST.get(),level);
        bullet.setOwner(player);
        var projectile=new DamageSource(damageTypes.getHolderOrThrow(LegacyEnderBullet.DAMAGE_TYPE),bullet,player);
        var hitscan=new DamageSource(damageTypes.getHolderOrThrow(Ballistics.BULLET),player,player);
        helper.assertTrue(!boss.allowsDamage(melee),"Ordinary melee with a gun equipped cannot bypass immunity");
        for (var source:java.util.List.of(nativeGun,nativePair,cannon,projectile,hitscan)) {
            helper.assertTrue(boss.allowsDamage(source),"Every gun damage route is accepted");
            boss.invulnerableTime=0;
            helper.assertTrue(boss.hurt(source,7),"Gun contact damages first-phase Mundus");
        }
        var state=new CompoundTag();
        boss.saveWithoutId(state);
        helper.assertTrue(boss.getHealth()<=615,"Gunfire removed at least 35 HP");
        helper.assertTrue(state.getInt("GunStun")==60,"30 actual gun damage opens three-second window");
        helper.assertTrue(boss.allowsDamage(melee),"Melee is accepted during gun stun");
        bullet.discard();
        boss.discard();
        helper.succeed();
    }
}
