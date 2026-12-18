package net.elementaldescent.entity.boss.void_dragon;

import com.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class VoidDragonRenderer extends GeoEntityRenderer<VoidDragon, LivingEntityRenderState> {
    public VoidDragonRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new VoidDragonModel());
        this.shadowRadius = 3.0f;
    }
}