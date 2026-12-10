package net.kyronis.better_mcdonalds_mod.common.mixin.client;

import net.kyronis.better_mcdonalds_mod.common.client.renderer.BMMItemDisplayRenderer;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ItemFrameRenderer.class)
public abstract class ItemFrameRendererMixin {
    @ModifyArgs(
            method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;"
                    + "Lcom/mojang/blaze3d/vertex/PoseStack;"
                    + "Lnet/minecraft/client/renderer/SubmitNodeCollector;"
                    + "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;isEmpty()Z")),
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V")
    )
    private void bmm$scaleDisplayItem(Args args) {
        if ((Object) this instanceof BMMItemDisplayRenderer) {
            args.set(0, 0.75f);
            args.set(1, 0.75f);
        }
    }
}