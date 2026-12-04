package com.voidjam.wmc.port;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

@Mod(WMCContentPort.MOD_ID)
public final class WMCContentPort {
    public static final String MOD_ID = "wmc";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
    public static final RegistryObject<Item> REBELLION = weapon("rebellion", 2000, 3, 6, -2.15F, false);
    public static final RegistryObject<Item> FORCE_EDGE = weapon("forceedge", 1999, 3, 6, -2.15F, false);
    public static final RegistryObject<Item> SPARDA = weapon("sparda", 1999, 3, 6, -2.15F, false);
    public static final RegistryObject<Item> RED_QUEEN = weapon("redqueen", 2000, 3, 6, -2.7F, false);
    public static final RegistryObject<Item> EBONY = firearm("ebony", GunProfile.EBONY, 2, -1.5F, false);
    public static final RegistryObject<Item> IVORY = firearm("ivory", GunProfile.EBONY_IVORY, 2, -1.5F, true);
    public static final RegistryObject<Item> BLUE_ROSE = firearm("bluerose", GunProfile.BLUE_ROSE, 5, -2F, true);
    public static final RegistryObject<Item> COYOTE = firearm("coyote", GunProfile.COYOTE, 6, -2F, true);
    public static final RegistryObject<Item> RPG = firearm("rpg", GunProfile.BAZOOKA, 7, -2.3F, true);
    // BEGIN REBORN CONTENT ITEMS
    public static final RegistryObject<Item> KALINA_ANN = ITEMS.register("kalina_ann", () -> new reascer.wom.world.item.NapoleonItem(new Item.Properties().rarity(net.minecraft.world.item.Rarity.EPIC)));
    public static final RegistryObject<Item> KALINA_ANN_II = ITEMS.register("kalina_ann_ii", () -> new reascer.wom.world.item.NapoleonItem(new Item.Properties().rarity(net.minecraft.world.item.Rarity.EPIC)));
    public static final RegistryObject<Item> DEVIL_SWORD_DANTE = weapon("devil_sword_dante", 2000, 3, 11, -2.15F, false);
    public static boolean supportsMillionStabs(Item item) {
        return item == REBELLION.get() || item == DEVIL_SWORD_DANTE.get()
            || item == FORCE_EDGE.get() || item == SPARDA.get();
    }
    // END REBORN CONTENT ITEMS
    // BEGIN BOSS SUMMONING ITEMS
    public static final RegistryObject<Item> VERGIL_SPAWN_EGG = ITEMS.register("vergil_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.vergil.VergilEntities.VERGIL, 0x163A70, 0xDCEAF7, new Item.Properties()));
    public static final RegistryObject<Item> VERGIL_CHALLENGE = ITEMS.register("vergil_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.vergil.VergilEntities.VERGIL, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    public static final RegistryObject<Item> DANTE_SPAWN_EGG = ITEMS.register("dante_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.dante.DanteEntities.DANTE, 0xA51C30, 0x202026, new Item.Properties()));
    public static final RegistryObject<Item> DANTE_CHALLENGE = ITEMS.register("dante_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.dante.DanteEntities.DANTE, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    public static final RegistryObject<Item> NERO_SPAWN_EGG = ITEMS.register("nero_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.nero.NeroEntities.NERO, 0x193449, 0x37D9F3, new Item.Properties()));
    public static final RegistryObject<Item> NERO_CHALLENGE = ITEMS.register("nero_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.nero.NeroEntities.NERO, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    public static final RegistryObject<Item> LADY_SPAWN_EGG = ITEMS.register("lady_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.lady.LadyEntities.LADY, 0xEEEEEE, 0x464650, new Item.Properties()));
    public static final RegistryObject<Item> LADY_CHALLENGE = ITEMS.register("lady_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.lady.LadyEntities.LADY, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    public static final RegistryObject<Item> TRISH_SPAWN_EGG = ITEMS.register("trish_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.trish.TrishEntities.TRISH, 0x252029, 0xE6C657, new Item.Properties()));
    public static final RegistryObject<Item> TRISH_CHALLENGE = ITEMS.register("trish_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.trish.TrishEntities.TRISH, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    public static final RegistryObject<Item> ARIUS_SPAWN_EGG = ITEMS.register("arius_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.finalboss.FinalBossEntities.ARIUS, 0xEEE4D2, 0x642432, new Item.Properties()));
    public static final RegistryObject<Item> ARIUS_CHALLENGE = ITEMS.register("arius_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.finalboss.FinalBossEntities.ARIUS, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    public static final RegistryObject<Item> ARGOSAX_SPAWN_EGG = ITEMS.register("argosax_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.finalboss.FinalBossEntities.ARGOSAX, 0xB5251B, 0xFFC238, new Item.Properties()));
    public static final RegistryObject<Item> MUNDUS_SPAWN_EGG = ITEMS.register("mundus_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.finalboss.FinalBossEntities.MUNDUS, 0xE5DDC9, 0x813FC5, new Item.Properties()));
    public static final RegistryObject<Item> EMPUSA_SPAWN_EGG = ITEMS.register("empusa_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.demon.DemonEntities.EMPUSA, 0xC8BDA4,0xB52E2B, new Item.Properties()));
    public static final RegistryObject<Item> HELL_CAINA_SPAWN_EGG = ITEMS.register("hell_caina_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.demon.DemonEntities.HELL_CAINA, 0x4C3E37,0xE4D8B9, new Item.Properties()));
    public static final RegistryObject<Item> STYGIAN_SPAWN_EGG = ITEMS.register("stygian_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.demon.DemonEntities.STYGIAN, 0xD5D2BF,0x651B24, new Item.Properties()));
    public static final RegistryObject<Item> PROTO_ANGELO_SPAWN_EGG = ITEMS.register("proto_angelo_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.demon.DemonEntities.PROTO_ANGELO, 0x252D29,0x7B42B2, new Item.Properties()));
    // The actual greatsword is bound to the mesh Tool_R joint; this item supplies its native EF weapon capability.
    public static final RegistryObject<Item> PROTO_ANGELO_BLADE = ITEMS.register("proto_angelo_blade", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MEPHISTO_SPAWN_EGG = ITEMS.register("mephisto_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.mephisto.MephistoEntities.MEPHISTO, 0x191520, 0xB52B28, new Item.Properties()));
    public static final RegistryObject<Item> MUNDUS_CHALLENGE = ITEMS.register("mundus_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.finalboss.FinalBossEntities.MUNDUS, new Item.Properties().stacksTo(16).rarity(net.minecraft.world.item.Rarity.UNCOMMON)));
    // END BOSS SUMMONING ITEMS
    public static final RegistryObject<Item> DT_HELMET = armor("dtarmor_helmet", ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> DT_CHESTPLATE = armor("dtarmor_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> DT_LEGGINGS = armor("dtarmor_leggings", ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> DT_BOOTS = armor("dtarmor_boots", ArmorItem.Type.BOOTS);

    static {
        TABS.register("wmc", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.wmc"))
            .icon(() -> REBELLION.get().getDefaultInstance())
            .displayItems((parameters, output) -> ITEMS.getEntries().stream().filter(item -> item != PROTO_ANGELO_BLADE && !(item.get() instanceof DevilTriggerArmorItem)).forEach(item -> output.accept(item.get())))
            .build());
    }

    private static RegistryObject<Item> weapon(String id, int durability, float tierDamage, int bonus, float speed, boolean fireproof) {
        return ITEMS.register(id, () -> new LegacyWeaponItem(id, durability, tierDamage, bonus, speed, fireproof));
    }

    private static RegistryObject<Item> armor(String id, ArmorItem.Type type) {
        return ITEMS.register(id, () -> new DevilTriggerArmorItem(type));
    }

    private static RegistryObject<Item> firearm(String id, GunProfile profile, int bonus, float speed, boolean fireproof) {
        return ITEMS.register(id, () -> new FirearmItem(id, profile, bonus, speed, fireproof));
    }

    public WMCContentPort() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        TABS.register(bus);
        WMCEntities.ENTITIES.register(bus);
        com.voidjam.wmc.port.orb.OrbEntities.ENTITIES.register(bus);
        com.voidjam.wmc.port.orb.OrbNetwork.register();
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.orb.client.OrbClient::renderers);
                bus.addListener(com.voidjam.wmc.port.orb.client.OrbClient::hud);
            });

        // BEGIN VERGIL REGISTRATION
        com.voidjam.wmc.port.vergil.VergilEntities.ENTITIES.register(bus);
        com.voidjam.wmc.port.vergil.VergilSounds.SOUNDS.register(bus);
        com.voidjam.wmc.port.dante.DanteSounds.SOUNDS.register(bus);
        bus.addListener(com.voidjam.wmc.port.vergil.VergilEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.vergil.VergilEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.vergil.client.VergilClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.vergil.client.VergilClient::patched);
            });
        // END VERGIL REGISTRATION
        // BEGIN DANTE REGISTRATION
        com.voidjam.wmc.port.dante.DanteEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.dante.DanteEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.dante.DanteEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.dante.client.DanteClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.dante.client.DanteClient::patched);
            });
        // END DANTE REGISTRATION
        // BEGIN NERO REGISTRATION
        com.voidjam.wmc.port.nero.NeroEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.nero.NeroEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.nero.NeroEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.nero.client.NeroClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.nero.client.NeroClient::patched);
            });
        // END NERO REGISTRATION
        // BEGIN TRISH REGISTRATION
        com.voidjam.wmc.port.trish.TrishEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.trish.TrishEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.trish.TrishEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.trish.client.TrishClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.trish.client.TrishClient::patched);
            });
        // END TRISH REGISTRATION
        // BEGIN LADY REGISTRATION
        com.voidjam.wmc.port.lady.LadyEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.lady.LadyEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.lady.LadyEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.lady.client.LadyClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.lady.client.LadyClient::patched);
            });
        // END LADY REGISTRATION
        com.voidjam.wmc.port.finalboss.FinalBossEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.finalboss.FinalBossEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.finalboss.FinalBossEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.finalboss.client.FinalBossClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.finalboss.client.FinalBossClient::patched);
            });
        com.voidjam.wmc.port.mephisto.MephistoEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.mephisto.MephistoEntities::attributes);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> bus.addListener(com.voidjam.wmc.port.mephisto.client.MephistoClient::renderers));
        com.voidjam.wmc.port.demon.DemonEntities.ENTITIES.register(bus);
        bus.addListener(com.voidjam.wmc.port.demon.DemonEntities::attributes);
        bus.addListener(com.voidjam.wmc.port.demon.DemonSpawns::placements);
        bus.addListener(com.voidjam.wmc.port.demon.DemonEntities::patches);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> {
                bus.addListener(com.voidjam.wmc.port.demon.client.DemonClient::vanilla);
                bus.addListener(com.voidjam.wmc.port.demon.client.DemonClient::patched);
            });
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, FirearmConfig.SPEC, "wmc-firearms-server.toml");
        FirearmNetwork.register();
        com.voidjam.wmc.port.deviltrigger.DevilTriggerNetwork.register();
        // BEGIN EXPLICIT INPUT REGISTRATION
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(com.voidjam.wmc.port.deviltrigger.DevilTriggerCommands.class);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(com.voidjam.wmc.port.vergil.VergilDamageDiagnostics.class);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(com.voidjam.wmc.port.deviltrigger.DevilTrigger.class);
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> com.voidjam.wmc.port.client.DevilTriggerClient.register(bus));
        net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
            () -> () -> com.voidjam.wmc.port.client.FirearmClient.register(bus));
        com.voidjam.wmc.port.vergil.DsdDemonMode.register();
        com.voidjam.wmc.port.vergil.ForceEdgeAngelMode.register();
        com.voidjam.wmc.port.vergil.DsdJudgementCutMode.register();
        // END EXPLICIT INPUT REGISTRATION
        com.voidjam.wmc.port.music.CombatMusicSounds.SOUNDS.register(bus);
        com.voidjam.wmc.port.music.CombatMusicNetwork.register();
        if (net.minecraftforge.fml.ModList.get().isLoaded("epicfight")) {
            com.voidjam.wmc.port.epicfight.heartpiercer.HeartpiercerNetwork.register();
            // BEGIN EXPLICIT REBELLION INPUT REGISTRATION
            net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
                () -> () -> com.voidjam.wmc.port.epicfight.client.HeartpiercerClient.register());
            // END EXPLICIT REBELLION INPUT REGISTRATION
            com.voidjam.wmc.port.epicfight.LegacyEntities.ENTITIES.register(bus);
            com.voidjam.wmc.port.epicfight.LegacyParticles.PARTICLES.register(bus);
            com.voidjam.wmc.port.epicfight.LegacySwordSounds.SOUNDS.register(bus);
            com.voidjam.wmc.port.epicfight.rebellion.SoulSnatchSkill.DATA_KEYS.register(bus);
            com.voidjam.wmc.port.epicfight.swords.TrueBerserkSkill.DATA_KEYS.register(bus);
            com.voidjam.wmc.port.epicfight.redqueen.DodgeMasterSkill.DATA_KEYS.register(bus);
            bus.addListener(com.voidjam.wmc.port.epicfight.redqueen.RedQueenSkills::register);
            bus.addListener(com.voidjam.wmc.port.epicfight.swords.SwordSkills::register);
            bus.addListener(com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills::register);
            bus.addListener(com.voidjam.wmc.port.epicfight.LegacyWeaponPresets::register);
            bus.addListener(com.voidjam.wmc.port.epicfight.LegacyLivingAnimations::register);
            net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,
                () -> () -> bus.addListener(com.voidjam.wmc.port.epicfight.client.DevilTriggerEpicFightClient::layers));
            bus.addListener(com.voidjam.wmc.port.epicfight.solar.RedQueenSolarSpecial::skills);
            bus.addListener(com.voidjam.wmc.port.epicfight.solar.RedQueenSolarSpecial::presets);
        }
    }
}
