package net.elementaldescent.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.elementaldescent.item.item_classes.glove_item.GloveFirstPerson;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public class AvatarRendererHandMixin {
    @Inject(method = "renderRightHand", at = @At("TAIL"))
    private void elementaldescent$rightGlove(PoseStack pose, SubmitNodeCollector collector,
                                             int light, Identifier skin, boolean sleeve, CallbackInfo ci) {
        PlayerModel vanilla = ((AvatarRenderer<?>) (Object) this).getModel();
        GloveFirstPerson.render(pose, collector, light, vanilla.rightArm, true);
    }

    @Inject(method = "renderLeftHand", at = @At("TAIL"))
    private void elementaldescent$leftGlove(PoseStack pose, SubmitNodeCollector collector,
                                            int light, Identifier skin, boolean sleeve, CallbackInfo ci) {
        PlayerModel vanilla = ((AvatarRenderer<?>) (Object) this).getModel();
        GloveFirstPerson.render(pose, collector, light, vanilla.leftArm, false);
    }
}