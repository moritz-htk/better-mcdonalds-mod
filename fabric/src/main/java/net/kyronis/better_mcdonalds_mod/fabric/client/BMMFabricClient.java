package net.kyronis.better_mcdonalds_mod.fabric.client;

import net.blay09.mods.balm.client.BalmClient;
import net.blay09.mods.balm.fabric.platform.runtime.FabricLoadContext;
import net.fabricmc.api.ClientModInitializer;
import net.kyronis.better_mcdonalds_mod.common.BetterMcDonaldsMod;
import net.kyronis.better_mcdonalds_mod.common.client.BMMClient;

public class BMMFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BalmClient.initializeMod(BetterMcDonaldsMod.MOD_ID, FabricLoadContext.INSTANCE, BMMClient::initialize);
    }
}