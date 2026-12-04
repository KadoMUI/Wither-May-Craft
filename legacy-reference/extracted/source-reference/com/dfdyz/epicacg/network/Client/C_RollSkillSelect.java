/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraftforge.network.NetworkEvent$Context
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 */
package com.dfdyz.epicacg.network.Client;

import com.dfdyz.epicacg.efmextra.skills.EpicACGSkillSlot;
import com.dfdyz.epicacg.efmextra.skills.MutiSpecialSkill;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

public class C_RollSkillSelect {
    private int dir;

    public C_RollSkillSelect() {
        this.dir = 0;
    }

    public C_RollSkillSelect(int dir) {
        this.dir = dir;
    }

    public static C_RollSkillSelect fromBytes(FriendlyByteBuf buf) {
        return new C_RollSkillSelect(buf.readInt());
    }

    public static void toBytes(C_RollSkillSelect msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.dir);
    }

    public static void handle(C_RollSkillSelect msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Skill _skill;
            ServerPlayer serverPlayer = ((NetworkEvent.Context)ctx.get()).getSender();
            ServerPlayerPatch playerpatch = (ServerPlayerPatch)serverPlayer.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY, null).orElse(null);
            if (playerpatch != null && (_skill = playerpatch.getSkill((SkillSlot)EpicACGSkillSlot.SKILL_SELECTOR).getSkill()) != null && _skill instanceof MutiSpecialSkill) {
                MutiSpecialSkill skill = (MutiSpecialSkill)_skill;
                skill.RollSelect(playerpatch, msg.getDir());
            }
        });
        ctx.get().setPacketHandled(true);
    }

    public int getDir() {
        return this.dir;
    }
}

