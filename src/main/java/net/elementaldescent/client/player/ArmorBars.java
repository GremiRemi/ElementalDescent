package net.elementaldescent.client.player;

import net.elementaldescent.ElementalDescent;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class ArmorBars {
    public static void registerArmorBars() {
        HudElementRegistry.replaceElement(VanillaHudElements.ARMOR_BAR, original -> (graphics, tick) -> {
            original.extractRenderState(graphics, tick);   // check HudElement's method name in your Fabric API

            Minecraft mc = Minecraft.getInstance();
            Player p = mc.player;
            if (p == null || p.isCreative() || p.isSpectator()) return;

            int extra = p.getArmorValue() - 20;
            if (extra <= 0) return;

            int w = graphics.guiWidth();
            int h = graphics.guiHeight();

            // same Y as vanilla: above the health rows
            int healthPoints = (int) Math.ceil(Math.max(p.getMaxHealth(), p.getHealth()) + p.getAbsorptionAmount());
            int rows = (int) Math.ceil(healthPoints / 20.0);
            int rowHeight = Math.max(10 - (rows - 2), 3);
            int y = h - 39 - (rows - 1) * rowHeight - 10;
            int x0 = w / 2 - 91;

            for (int i = 0; i < 10; i++) {
                Identifier sprite = null;
                if (extra >= 2 * i + 2) sprite = DIAMOND_FULL;
                else if (extra == 2 * i + 1) sprite = DIAMOND_HALF;
                if (sprite == null) break;
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x0 + i * 8, y, 9, 9);
            }
        });
    }

    private static final Identifier DIAMOND_FULL = ElementalDescent.id("hud/armor_diamond_full");
    private static final Identifier DIAMOND_HALF = ElementalDescent.id("hud/armor_diamond_half");
}
