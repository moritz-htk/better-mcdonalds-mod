package net.kyronis.better_mcdonalds_mod.common.client;

import net.blay09.mods.balm.client.BalmClientRegistrars;
import net.kyronis.better_mcdonalds_mod.common.client.registry.BMMBlockStateModels;
import net.kyronis.better_mcdonalds_mod.common.client.registry.BMMEntityRenderers;

public class BMMClient {
    public static void initialize(BalmClientRegistrars registrars) {
        registrars.blockStateModels(BMMBlockStateModels::initialize);
        registrars.entityRenderers(BMMEntityRenderers::initialize);
    }
}