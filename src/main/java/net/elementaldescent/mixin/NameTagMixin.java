package net.elementaldescent.mixin;

import net.elementaldescent.entity.player.PlayerAttachments;
import net.elementaldescent.entity.player.PlayerStats;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class NameTagMixin {
    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void yourmod$addStats(CallbackInfoReturnable<Component> cir) {
        Player self = (Player) (Object) this;
        PlayerStats s = self.getAttachedOrElse(PlayerAttachments.STATS, PlayerStats.DEFAULT);

        MutableComponent rank = Component.literal(s.rank() + " ")
                .withStyle(Style.EMPTY
                        .withColor(RankColors.get(s.rank()))
                        .withBold(true));

        MutableComponent level = Component.literal(" " + s.level())
                        .withStyle(Style.EMPTY
                                .withColor(0xAAAAAA)
                                .withBold(true));

        cir.setReturnValue(
                Component.empty()
                        .append(rank)
                        .append(cir.getReturnValue())
                        .append(level)
        );
    }

    public static class RankColors {
        public static int get(String rank) {
            return switch (rank) {
                case "Z" -> 0xFFFFFF; // white
                case "S" -> 0xFF00FF; // magenta
                case "A" -> 0xFF0000; // red
                case "B" -> 0xFFFF00; // yellow
                case "C" -> 0x00FF00; // green
                case "D" -> 0x00FFFF; // aqua
                case "E" -> 0x0000FF; // blue
                default  -> 0x888888; // gray
            };
        }
    }
}
