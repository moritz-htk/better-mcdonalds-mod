package net.kyronis.better_mcdonalds_mod.common.client.registry;

import net.blay09.mods.balm.client.renderer.block.model.BalmBlockStateModelRegistrar;
import net.blay09.mods.balm.client.renderer.block.model.DeferredBlockStateModel;
import net.kyronis.better_mcdonalds_mod.common.BetterMcDonaldsMod;
import net.minecraft.resources.Identifier;

public class BMMBlockStateModels {
    public static DeferredBlockStateModel ITEM_DISPLAY_MODEL;

    public static void initialize(BalmBlockStateModelRegistrar models) {
        ITEM_DISPLAY_MODEL = models.register(Identifier.fromNamespaceAndPath(BetterMcDonaldsMod.MOD_ID, "block/item_display"));
    }
}