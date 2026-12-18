package net.elementaldescent.mixin;

import net.elementaldescent.item.item_classes.glove_item.GloveRenderData;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)   // the player render state, check the name
public class AvatarRenderStateMixin implements GloveRenderData {
    @Unique
    private ItemStack glove = ItemStack.EMPTY;
    @Override public ItemStack elementaldescent$getGlove() { return glove; }
    @Override public void elementaldescent$setGlove(ItemStack s) { glove = s; }
}