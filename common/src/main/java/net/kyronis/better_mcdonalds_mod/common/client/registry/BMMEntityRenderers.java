package net.kyronis.better_mcdonalds_mod.common.client.registry;

import net.blay09.mods.balm.client.renderer.entity.BalmEntityRendererRegistrar;
import net.kyronis.better_mcdonalds_mod.common.client.renderer.BMMItemDisplayRenderer;
import net.kyronis.better_mcdonalds_mod.common.registry.BMMEntityTypes;

public class BMMEntityRenderers {
    public static void initialize(BalmEntityRendererRegistrar renderers) {
        renderers.register("item_display", () -> BMMEntityTypes.ITEM_DISPLAY.value(), context -> new BMMItemDisplayRenderer(context, () -> BMMBlockStateModels.ITEM_DISPLAY_MODEL.asBlockStateModel()));
    }
}