package net.elementaldescent.item.item_classes.glove_item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class GloveFirstPerson {
    public static GloveModel model;   // set in the client initializer

    public static void render(PoseStack pose, SubmitNodeCollector collector, int light,
                              ModelPart vanillaArm, boolean right) {
        Player player = Minecraft.getInstance().player;
        if (player == null || model == null) return;

        ItemStack glove = GloveHelper.get(player);
        if (glove.isEmpty()) return;

        Identifier texture = GloveTextures.get(glove.getItem());
        if (texture == null) return;

        ModelPart part = right ? model.rightSleeve : model.leftSleeve;   // the region your art is in
        part.x = vanillaArm.x;       part.y = vanillaArm.y;       part.z = vanillaArm.z;
        part.xRot = vanillaArm.xRot; part.yRot = vanillaArm.yRot; part.zRot = vanillaArm.zRot;
        part.visible = true;

        collector.submitModelPart(part, pose, RenderTypes.entityCutout(texture),
                light, OverlayTexture.NO_OVERLAY, null);
    }
}