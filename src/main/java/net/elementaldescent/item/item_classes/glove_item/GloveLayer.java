package net.elementaldescent.item.item_classes.glove_item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.elementaldescent.ElementalDescent;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public class GloveLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final GloveModel model;

    public GloveLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent, GloveModel model) {
        super(parent);
        this.model = model;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        ItemStack glove = ((GloveRenderData) state).elementaldescent$getGlove();
        if (glove.isEmpty()) return;

        Identifier texture = GloveTextures.get(glove.getItem());
        if (texture == null) texture = ElementalDescent.id("textures/entity/gloves/missing.png");

        collector.submitModel(model, state, pose, texture, light,
                OverlayTexture.NO_OVERLAY, state.outlineColor, null);
    }
}