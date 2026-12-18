package net.elementaldescent;

import net.elementaldescent.client.entity.Gloves;
import net.elementaldescent.client.player.ArmorBars;
import net.elementaldescent.client.player.ResourceBars;
import net.elementaldescent.item.item_classes.glove_item.GloveFirstPerson;
import net.elementaldescent.item.item_classes.glove_item.GloveLayer;
import net.elementaldescent.item.item_classes.glove_item.GloveModel;
import net.elementaldescent.item.item_classes.glove_item.GloveTextures;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class ElementalDescentClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("ElementalDescent client init!");
        Gloves.registerGloves();
        ArmorBars.registerArmorBars();
        ResourceBars.registerResourceBars();
    }
}
