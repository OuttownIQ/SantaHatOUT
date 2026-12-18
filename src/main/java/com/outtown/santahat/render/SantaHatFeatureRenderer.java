package com.outtown.santahat.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.Blocks;

public class SantaHatFeatureRenderer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public SantaHatFeatureRenderer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> context) {
        super(context);
    }
@Override
public void render(PoseStack matrices, MultiBufferSource vertexConsumers, int light, AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
if (player != Minecraft.getInstance().player || player.isInvisible()) return;
if (Minecraft.getInstance().screen instanceof AbstractContainerScreen<?>) return;

    matrices.pushPose();
    this.getParentModel().head.translateAndRotate(matrices);
    BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();

    renderPart(matrices, vertexConsumers, dispatcher, light, Blocks.WHITE_WOOL.defaultBlockState(), -0.27f, -0.56f, -0.27f, 0.54f, 0.10f, 0.54f);
    renderPart(matrices, vertexConsumers, dispatcher, light, Blocks.RED_WOOL.defaultBlockState(), -0.23f, -0.68f, -0.22f, 0.46f, 0.12f, 0.45f);
    renderPart(matrices, vertexConsumers, dispatcher, light, Blocks.RED_WOOL.defaultBlockState(), -0.17f, -0.80f, -0.14f, 0.34f, 0.12f, 0.36f);
    renderPart(matrices, vertexConsumers, dispatcher, light, Blocks.RED_WOOL.defaultBlockState(), -0.10f, -0.88f, -0.02f, 0.20f, 0.08f, 0.27f);
    renderPart(matrices, vertexConsumers, dispatcher, light, Blocks.WHITE_WOOL.defaultBlockState(), -0.08f, -0.92f, 0.20f, 0.16f, 0.14f, 0.15f);

    matrices.popPose();
}

private void renderPart(PoseStack matrices, MultiBufferSource buffers, BlockRenderDispatcher dispatcher, int light, net.minecraft.world.level.block.state.BlockState state, float x, float y, float z, float sx, float sy, float sz) {
    matrices.pushPose();
    matrices.translate(x, y, z);
    matrices.scale(sx, sy, sz);
    dispatcher.renderSingleBlock(state, matrices, buffers, light, OverlayTexture.NO_OVERLAY);
    matrices.popPose();
}
}
