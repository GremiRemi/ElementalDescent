package net.elementaldescent.client.entity;

import net.elementaldescent.item.item_classes.glove_item.GloveFirstPerson;
import net.elementaldescent.item.item_classes.glove_item.GloveLayer;
import net.elementaldescent.item.item_classes.glove_item.GloveModel;
import net.elementaldescent.item.item_classes.glove_item.GloveTextures;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;

public class Gloves {
    public static void registerGloves() {
        ModelLayerRegistry.registerModelLayer(GloveModel.LAYER, GloveModel::createLayer);
        GloveTextures.init();
        LivingEntityRenderLayerRegistrationCallback.EVENT.register((entityType, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer<?> avatar) {
                helper.register(new GloveLayer(avatar,
                        new GloveModel(context.getModelSet().bakeLayer(GloveModel.LAYER), false)));
                GloveFirstPerson.model = new GloveModel(context.getModelSet().bakeLayer(GloveModel.LAYER), false);
            }
        });
    }
}
