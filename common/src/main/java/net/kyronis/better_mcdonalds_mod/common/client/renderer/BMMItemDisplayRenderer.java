package net.kyronis.better_mcdonalds_mod.common.client.renderer;

import net.blay09.mods.balm.client.renderer.block.model.DeferredBlockStateModel;
import net.kyronis.better_mcdonalds_mod.common.entity.BMMItemDisplay;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import org.joml.Matrix4f;

public class BMMItemDisplayRenderer extends ItemFrameRenderer<BMMItemDisplay> {
    private final DeferredBlockStateModel displayModel;

    public BMMItemDisplayRenderer(EntityRendererProvider.Context context, DeferredBlockStateModel displayModel) {
        super(context);
        this.displayModel = displayModel;
    }

    @Override
    public void extractRenderState(BMMItemDisplay display, ItemFrameRenderState state, float partialTicks) {
        super.extractRenderState(display, state, partialTicks);
        if (state.isInvisible) return;
        state.frameModel.clear();
        displayModel.asBlockStateModel().collectParts(state.frameModel.scratchRandomSource(42L), state.frameModel.setupModel(new Matrix4f(), false));
    }
}