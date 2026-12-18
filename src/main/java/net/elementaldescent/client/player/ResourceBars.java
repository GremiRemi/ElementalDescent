package net.elementaldescent.client.player;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.entity.player.PlayerAttachments;
import net.elementaldescent.entity.player.PlayerResources;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

public class ResourceBars {
    public static void extract(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        PlayerResources r = mc.player.getAttachedOrCreate(PlayerAttachments.RESOURCES);
        int w = graphics.guiWidth();
        int h = graphics.guiHeight();
        int hotbarLeft = w / 2 - 91;
        int hotbarRight = w / 2 + 91;
        int hotbarTop = h - 22;
        int mana = 50 * r.mana() / r.maxMana();
        int stamina = 50 * r.stamina() / r.maxStamina();

        // mana bar
        graphics.fill(hotbarLeft - 61,hotbarTop + 5,hotbarLeft - 9,hotbarTop + 6, 0xFF000000);
        graphics.fill(hotbarLeft - 61,hotbarTop + 17,hotbarLeft - 9,hotbarTop + 16, 0xFF000000);
        graphics.fill(hotbarLeft - 61, hotbarTop + 6, hotbarLeft - 60, hotbarTop + 16, 0xFF000000);
        graphics.fill(hotbarLeft - 9, hotbarTop + 6, hotbarLeft - 10, hotbarTop + 16, 0xFF000000);
        graphics.fill(hotbarLeft - 60,hotbarTop + 6,hotbarLeft - 60 + mana,hotbarTop + 16, 0xFF3366FF);

        // stamina bar
        graphics.fill(hotbarRight + 62,hotbarTop + 5,hotbarRight + 10,hotbarTop + 6, 0xFF000000);
        graphics.fill(hotbarRight + 62,hotbarTop + 17,hotbarRight + 10,hotbarTop + 16, 0xFF000000);
        graphics.fill(hotbarRight + 62, hotbarTop + 6, hotbarRight + 61, hotbarTop + 16, 0xFF000000);
        graphics.fill(hotbarRight + 10, hotbarTop + 6, hotbarRight + 11, hotbarTop + 16, 0xFF000000);
        graphics.fill(hotbarRight + 11,hotbarTop + 6,hotbarRight + 11 + stamina,hotbarTop + 16, 0xFF33CC33);
    }

    public static void registerResourceBars() {
        HudElementRegistry.attachElementAfter(VanillaHudElements.CROSSHAIR, Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "player_hud"), ResourceBars::extract);
    }
}
