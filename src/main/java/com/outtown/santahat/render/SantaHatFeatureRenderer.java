package com.outtown.santahat.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.joml.Matrix4f;

public class SantaHatFeatureRenderer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public SantaHatFeatureRenderer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> context) { super(context); }
    @Override
    public void render(PoseStack matrices, MultiBufferSource vertexConsumers, int light, AbstractClientPlayer player, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        if (player != Minecraft.getInstance().player || player.isInvisible() || Minecraft.getInstance().screen != null) return;
        try {
            matrices.pushPose();
            this.getParentModel().head.translateAndRotate(matrices);
            VertexConsumer buffer = vertexConsumers.getBuffer(RenderType.entitySolid(player.getSkin().texture()));
            drawBox(matrices, buffer, light, -0.27f, -0.56f, -0.27f, 0.27f, -0.46f, 0.27f, 245, 245, 245);
            drawBox(matrices, buffer, light, -0.23f, -0.68f, -0.22f, 0.23f, -0.56f, 0.23f, 210, 25, 25);
            drawBox(matrices, buffer, light, -0.17f, -0.80f, -0.14f, 0.17f, -0.68f, 0.22f, 195, 20, 20);
            drawBox(matrices, buffer, light, -0.10f, -0.88f, -0.02f, 0.10f, -0.80f, 0.25f, 180, 15, 15);
            drawBox(matrices, buffer, light, -0.08f, -0.92f, 0.20f, 0.08f, -0.78f, 0.35f, 255, 255, 255);
            matrices.popPose();
        } catch (Exception ignored) {}
    }
    private void drawBox(PoseStack m, VertexConsumer b, int l, float x1, float y1, float z1, float x2, float y2, float z2, int r, int g, int bl) {
        Matrix4f mat = m.last().pose(); int o = OverlayTexture.NO_OVERLAY;
        q(b, mat, x1, y2, z1, x2, y2, z1, x2, y2, z2, x1, y2, z2, r, g, bl, l, o, 0, 1, 0);
        q(b, mat, x1, y1, z2, x2, y1, z2, x2, y1, z1, x1, y1, z1, r, g, bl, l, o, 0, -1, 0);
        q(b, mat, x1, y1, z1, x2, y1, z1, x2, y2, z1, x1, y2, z1, r, g, bl, l, o, 0, 0, -1);
        q(b, mat, x2, y1, z2, x1, y1, z2, x1, y2, z2, x2, y2, z2, r, g, bl, l, o, 0, 0, 1);
        q(b, mat, x1, y1, z2, x1, y1, z1, x1, y2, z1, x1, y2, z2, r, g, bl, l, o, -1, 0, 0);
        q(b, mat, x2, y1, z1, x2, y1, z2, x2, y2, z2, x2, y2, z1, r, g, bl, l, o, 1, 0, 0);
    }
    private void q(VertexConsumer b, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, int r, int g, int bl, int l, int o, float nx, float ny, float nz) {
        b.addVertex(m, x1, y1, z1).setColor(r, g, bl, 255).setUv(0, 0).setOverlay(o).setLight(l).setNormal(nx, ny, nz);
        b.addVertex(m, x2, y2, z2).setColor(r, g, bl, 255).setUv(0, 0).setOverlay(o).setLight(l).setNormal(nx, ny, nz);
        b.addVertex(m, x3, y3, z3).setColor(r, g, bl, 255).setUv(0, 0).setOverlay(o).setLight(l).setNormal(nx, ny, nz);
        b.addVertex(m, x4, y4, z4).setColor(r, g, bl, 255).setUv(0, 0).setOverlay(o).setLight(l).setNormal(nx, ny, nz);
    }
}
