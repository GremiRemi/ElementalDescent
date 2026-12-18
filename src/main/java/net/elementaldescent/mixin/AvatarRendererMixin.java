package net.elementaldescent.mixin;

import net.elementaldescent.item.item_classes.glove_item.GloveHelper;
import net.elementaldescent.item.item_classes.glove_item.GloveRenderData;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void elementaldescent$extractGlove(Avatar entity, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        if (entity instanceof Player p) {
            ((GloveRenderData) state).elementaldescent$setGlove(GloveHelper.get(p));
        }
    }
}