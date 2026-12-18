package net.elementaldescent.item.item_classes.glove_item;

import net.elementaldescent.ElementalDescent;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;

import java.util.function.Function;

public class GloveModel extends PlayerModel {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ElementalDescent.id("gloves"), "main");


    public GloveModel(ModelPart root, boolean slim) {
        super(root, slim);
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        super.setupAnim(state);

        this.head.visible = false;
        this.hat.visible = false;
        this.body.visible = false;
        this.jacket.visible = false;
        this.rightLeg.visible = false;
        this.leftLeg.visible = false;
        this.rightPants.visible = false;
        this.leftPants.visible = false;
        this.rightSleeve.visible = true;
        this.leftSleeve.visible = true;
        this.rightArm.visible = true;
        this.leftArm.visible = true;
    }

    public static LayerDefinition createLayer() {
        return LayerDefinition.create(
                PlayerModel.createMesh(new CubeDeformation(0.2f), false), 64, 64);
    }
}