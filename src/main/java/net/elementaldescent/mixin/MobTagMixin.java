package net.elementaldescent.mixin;

import net.elementaldescent.entity.mobs.levels.MobAttachments;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class MobTagMixin {
    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void yourmod$addMobLevel(CallbackInfoReturnable<Component> cir) {
        if (!((Object) this instanceof Mob mob)) return;

        Integer level = mob.getAttached(MobAttachments.MOB_LEVEL);
        if (level == null) return;

        MutableComponent prefix = Component.literal(level + " ")
                .withStyle(Style.EMPTY.withColor(0xFFFF55).withBold(true));

        cir.setReturnValue(
                Component.empty()
                        .append(prefix)
                        .append(cir.getReturnValue())
        );
    }

    @Inject(method = "shouldShowName", at = @At("HEAD"), cancellable = true)
    private void yourmod$alwaysShowLevel(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof Mob mob && mob.hasAttached(MobAttachments.MOB_LEVEL)) {
            cir.setReturnValue(true);
        }
    }
}
