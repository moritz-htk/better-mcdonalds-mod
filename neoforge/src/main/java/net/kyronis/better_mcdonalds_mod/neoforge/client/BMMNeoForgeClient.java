package net.kyronis.better_mcdonalds_mod.neoforge.client;

import net.blay09.mods.balm.client.BalmClient;
import net.blay09.mods.balm.neoforge.platform.runtime.NeoForgeLoadContext;
import net.kyronis.better_mcdonalds_mod.common.BetterMcDonaldsMod;
import net.kyronis.better_mcdonalds_mod.common.client.BMMClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = BetterMcDonaldsMod.MOD_ID, dist = Dist.CLIENT)
public class BMMNeoForgeClient {
    public BMMNeoForgeClient(ModContainer modContainer, IEventBus modEventBus) {
        BalmClient.initializeMod(BetterMcDonaldsMod.MOD_ID, new NeoForgeLoadContext(modContainer, modEventBus), BMMClient::initialize);
    }
}