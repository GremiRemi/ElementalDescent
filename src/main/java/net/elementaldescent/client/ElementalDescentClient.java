package net.elementaldescent.client;

import net.elementaldescent.entity.ElementalDescentEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class ElementalDescentClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(ElementalDescentEntities.IGNIVAR, GuardianRenderer::new);
    }
}