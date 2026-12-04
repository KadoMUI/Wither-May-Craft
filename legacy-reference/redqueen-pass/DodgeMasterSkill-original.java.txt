/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.api.animation.types.EntityState
 *  yesman.epicfight.api.utils.AttackResult$ResultType
 *  yesman.epicfight.client.events.engine.ControllEngine
 *  yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch
 *  yesman.epicfight.gameasset.EpicFightSkills
 *  yesman.epicfight.network.client.CPExecuteSkill
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillDataManager$SkillDataKey
 *  yesman.epicfight.skill.SkillDataManager$ValueType
 *  yesman.epicfight.skill.dodge.DodgeSkill
 *  yesman.epicfight.skill.dodge.DodgeSkill$Builder
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.entity.eventlistener.DodgeSuccessEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener$EventType
 */
package reascer.wom.skill.dodges;

import io.netty.buffer.Unpooled;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.client.events.engine.ControllEngine;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.network.client.CPExecuteSkill;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataManager;
import yesman.epicfight.skill.dodge.DodgeSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.entity.eventlistener.DodgeSuccessEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class DodgeMasterSkill
extends DodgeSkill {
    private static final UUID EVENT_UUID = UUID.fromString("691d9d1e-05ce-11ed-b939-0242ac120002");
    private static final SkillDataManager.SkillDataKey<Integer> TIMER = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.INTEGER);
    private static final SkillDataManager.SkillDataKey<Boolean> DODGE = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.BOOLEAN);

    public DodgeMasterSkill(DodgeSkill.Builder builder) {
        super(builder);
    }

    public void onInitiate(SkillContainer container) {
        container.getDataManager().registerData(TIMER);
        container.getDataManager().registerData(DODGE);
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.HURT_EVENT_PRE, EVENT_UUID, event -> {
            if ((Integer)container.getDataManager().getDataValue(TIMER) > 4) {
                if (!((Boolean)container.getDataManager().getDataValue(DODGE)).booleanValue()) {
                    ((ServerPlayerPatch)event.getPlayerPatch()).getEventListener().triggerEvents(PlayerEventListener.EventType.DODGE_SUCCESS_EVENT, (PlayerEvent)new DodgeSuccessEvent((ServerPlayerPatch)event.getPlayerPatch(), (DamageSource)event.getDamageSource()));
                    container.getDataManager().setDataSync(DODGE, (Object)true, (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                }
                event.setCanceled(true);
                event.setResult(AttackResult.ResultType.MISSED);
            }
        });
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.BASIC_ATTACK_EVENT, EVENT_UUID, event -> {
            container.getDataManager().setDataSync(DODGE, (Object)false, (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
            container.getDataManager().setDataSync(TIMER, (Object)0, (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
        });
    }

    public void onRemoved(SkillContainer container) {
        super.onRemoved(container);
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.HURT_EVENT_PRE, EVENT_UUID);
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.BASIC_ATTACK_EVENT, EVENT_UUID);
    }

    @OnlyIn(value=Dist.CLIENT)
    public FriendlyByteBuf gatherArguments(LocalPlayerPatch executer, ControllEngine controllEngine) {
        int forward = controllEngine.isKeyDown(Minecraft.m_91087_().f_91066_.f_92085_) ? 1 : 0;
        int backward = controllEngine.isKeyDown(Minecraft.m_91087_().f_91066_.f_92087_) ? -1 : 0;
        int left = controllEngine.isKeyDown(Minecraft.m_91087_().f_91066_.f_92086_) ? 1 : 0;
        int right = controllEngine.isKeyDown(Minecraft.m_91087_().f_91066_.f_92088_) ? -1 : 0;
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        buf.writeInt(forward);
        buf.writeInt(backward);
        buf.writeInt(left);
        buf.writeInt(right);
        return buf;
    }

    @OnlyIn(value=Dist.CLIENT)
    public Object getExecutionPacket(LocalPlayerPatch executer, FriendlyByteBuf args) {
        int degree;
        int forward = args.readInt();
        int backward = args.readInt();
        int left = args.readInt();
        int right = args.readInt();
        int vertic = forward + backward;
        int horizon = left + right;
        int n = degree = vertic == 0 ? 0 : -(90 * horizon * (1 - Math.abs(vertic)) + 45 * vertic * horizon);
        int animation = vertic == 0 ? (horizon == 0 ? 1 : (horizon >= 0 ? 2 : 3)) : (vertic >= 0 ? 0 : 1);
        CPExecuteSkill packet = new CPExecuteSkill(executer.getSkill((Skill)this).getSlotId());
        packet.getBuffer().writeInt(animation);
        packet.getBuffer().writeFloat((float)degree);
        return packet;
    }

    public void executeOnServer(ServerPlayerPatch executer, FriendlyByteBuf args) {
        int i = args.readInt();
        float yaw = args.readFloat();
        if ((Integer)executer.getSkill((Skill)this).getDataManager().getDataValue(TIMER) > 0 && !((Boolean)executer.getSkill((Skill)this).getDataManager().getDataValue(DODGE)).booleanValue()) {
            executer.playAnimationSynchronized(this.animations[i], 0.0f);
            executer.changeModelYRot(yaw);
            if (!executer.consumeStamina(this.getConsumption() * 3.0f)) {
                executer.setStamina(0.0f);
            }
        }
        executer.getSkill((Skill)this).getDataManager().setDataSync(TIMER, (Object)14, (ServerPlayer)executer.getOriginal());
        executer.getSkill((Skill)this).getDataManager().setDataSync(DODGE, (Object)false, (ServerPlayer)executer.getOriginal());
    }

    public Skill getPriorSkill() {
        return EpicFightSkills.STEP;
    }

    public boolean isExecutableState(PlayerPatch<?> executer) {
        EntityState playerState = executer.getEntityState();
        if (!(executer.isUnstable() || !playerState.canUseSkill() || ((Player)executer.getOriginal()).m_20069_() || ((Player)executer.getOriginal()).m_6147_() || executer.getStamina() < 8.0f)) {
            ((Player)executer.getOriginal()).m_5496_(SoundEvents.f_11705_, 0.3f, 2.0f);
            return true;
        }
        ((Player)executer.getOriginal()).m_5496_(SoundEvents.f_12031_, 1.0f, 2.0f);
        return false;
    }

    public void updateContainer(SkillContainer container) {
        super.updateContainer(container);
        if ((Integer)container.getDataManager().getDataValue(TIMER) > 0 && !container.getExecuter().isLogicalClient()) {
            container.getDataManager().setDataSync(TIMER, (Object)((Integer)container.getDataManager().getDataValue(TIMER) - 1), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
            if (((ServerPlayerPatch)container.getExecuter()).getStamina() > 0.0f) {
                if ((Integer)container.getDataManager().getDataValue(TIMER) < 14 && ((Boolean)container.getDataManager().getDataValue(DODGE)).booleanValue()) {
                    container.getExecuter().playAnimationSynchronized(this.animations[Math.abs(new Random().nextInt()) % 2 + 2], 0.0f);
                    container.getDataManager().setDataSync(TIMER, (Object)14, (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                    if (!container.getExecuter().consumeStamina(this.getConsumption() + 1.0f)) {
                        container.getExecuter().setStamina(0.0f);
                    }
                }
                if ((Integer)container.getDataManager().getDataValue(TIMER) > 5 && ((Boolean)container.getDataManager().getDataValue(DODGE)).booleanValue()) {
                    container.getDataManager().setDataSync(DODGE, (Object)false, (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                }
            }
        }
    }
}

