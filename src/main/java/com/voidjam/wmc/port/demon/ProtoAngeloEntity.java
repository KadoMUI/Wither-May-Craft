package com.voidjam.wmc.port.demon;

import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

public final class ProtoAngeloEntity extends Monster {
    public ProtoAngeloEntity(EntityType<? extends ProtoAngeloEntity> type,Level level){super(type,level);}
    @Override protected void registerGoals(){
        goalSelector.addGoal(0,new FloatGoal(this));
        targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,Player.class,true));
    }
    @Override public void tick(){
        super.tick();
        if (level().isClientSide || !isAlive() || isNoAi()) return;
        if (!getMainHandItem().is(WMCContentPort.PROTO_ANGELO_BLADE.get())) {
            setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(WMCContentPort.PROTO_ANGELO_BLADE.get()));
            setDropChance(EquipmentSlot.MAINHAND,0);
        }
        LivingEntity target=getTarget();
        if (target==null || !target.isAlive()){getNavigation().stop();return;}
        var patch=EpicFightCapabilities.getEntityPatch(this,ProtoAngeloPatch.class);
        if (patch!=null) patch.duel(target);
    }
}
