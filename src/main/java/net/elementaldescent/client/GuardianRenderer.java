package net.elementaldescent.client;

import net.elementaldescent.entity.boss.ElementalGuardian;
import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.IronGolemRenderState;
import net.minecraft.resources.Identifier;

public class GuardianRenderer extends MobRenderer<ElementalGuardian, IronGolemRenderState, IronGolemModel> {

    private static final Identifier TEXTURE =
            Identifier.withDefaultNamespace("textures/entity/iron_golem/iron_golem.png");

    public GuardianRenderer(EntityRendererProvider.Context context) {
        super(context, new IronGolemModel(context.bakeLayer(ModelLayers.IRON_GOLEM)), 0.7f);
    }

    @Override
    public IronGolemRenderState createRenderState() {
        return new IronGolemRenderState();
    }

    @Override
    public Identifier getTextureLocation(IronGolemRenderState state) {
        return TEXTURE;
    }
}