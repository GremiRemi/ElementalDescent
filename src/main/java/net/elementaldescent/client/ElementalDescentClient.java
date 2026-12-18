package net.elementaldescent.client;

import com.geckolib.animatable.GeoAnimatable;
import net.elementaldescent.client.entity.GeoMobRenderer;
import net.elementaldescent.entity.ElementalDescentEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.elementaldescent.entity.boss.void_dragon.VoidDragonRenderer;
import net.elementaldescent.entity.boss.void_drake.VoidDrakeRenderer;
import net.elementaldescent.entity.boss.pegasus.PegasusBossRenderer;
import net.elementaldescent.entity.boss.phoenix.PhoenixBossRenderer;
import net.elementaldescent.entity.pets.pegasus.PegasusRenderer;
import net.elementaldescent.entity.pets.pheonix.PheonixRenderer;
import net.elementaldescent.entity.pets.dragon.VoidMountRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class ElementalDescentClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        net.elementaldescent.client.talent.TalentKeys.register();
        net.elementaldescent.client.movement.MovementClient.register();
        EntityRendererRegistry.register(ElementalDescentEntities.IGNIVAR, GuardianRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.VOID_DRAGON, VoidDragonRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.VOID_DRAKE, VoidDrakeRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.PEGASUS_BOSS, PegasusBossRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.PHOENIX_BOSS, PhoenixBossRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.PEGASUS, PegasusRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.PHOENIX, PheonixRenderer::new);
        EntityRendererRegistry.register(ElementalDescentEntities.VOID_MOUNT, VoidMountRenderer::new);

        // GeckoLib mobs using the shared renderer (last number = shadow size)
        geo(ElementalDescentEntities.GRIZZLY_BEAR, 1.2f);
        geo(ElementalDescentEntities.PRAIRIE_BISON, 1.4f);
        geo(ElementalDescentEntities.TIDE_CRAB, 0.8f);
        geo(ElementalDescentEntities.DUNE_SERPENT, 1.0f);
        geo(ElementalDescentEntities.SOUL_WRAITH, 0.4f);
        geo(ElementalDescentEntities.CRYSTAL_GOLEM, 1.4f);
        geo(ElementalDescentEntities.DROWNED_LEVIATHAN, 2.5f);
        geo(ElementalDescentEntities.CHASM_HYDRA, 2.2f);
        geo(ElementalDescentEntities.STORM_GRAVE_LICH, 0.6f);
        geo(ElementalDescentEntities.STORM_GRAVE_KNIGHT, 0.7f);
        geo(ElementalDescentEntities.STORM_GRAVE_REAPER, 0.6f);
        geo(ElementalDescentEntities.STORM_GRAVE_ARCHER, 0.5f);
        geo(ElementalDescentEntities.PIGLIN_KING, 1.0f);
        geo(ElementalDescentEntities.PIGLIN_KNIGHT, 0.7f);
        geo(ElementalDescentEntities.PIGLIN_ARCHER, 0.5f);
        geo(ElementalDescentEntities.PIGLIN_SCIENTIST, 0.5f);
        geo(ElementalDescentEntities.PIGLIN_GENERAL, 0.7f);
        geo(ElementalDescentEntities.PIGLIN_SLAVE, 0.5f);
        geo(ElementalDescentEntities.PIRATE_CAPTAIN, 0.6f);
        geo(ElementalDescentEntities.PIRATE_FIRST_MATE, 0.6f);
        geo(ElementalDescentEntities.PIRATE_SECOND_MATE, 0.6f);
        geo(ElementalDescentEntities.PIRATE_THIRD_MATE, 0.6f);
        geo(ElementalDescentEntities.PIRATE, 0.5f);
        geo(ElementalDescentEntities.WHALE, 2.5f);
        geo(ElementalDescentEntities.SHARK, 1.0f);
        geo(ElementalDescentEntities.PIRANHA, 0.3f);
        geo(ElementalDescentEntities.ALLIGATOR, 0.9f);
        geo(ElementalDescentEntities.ECLIPSE_BEAST, 1.6f);
        geo(ElementalDescentEntities.DRAGON_KING, 3.0f);
        geo(ElementalDescentEntities.GIANT_SAND_WORM, 2.0f);
        geo(ElementalDescentEntities.COLOSSUS, 2.5f);
        geo(ElementalDescentEntities.FALLEN_ANGEL, 1.0f);
        EntityRendererRegistry.register(ElementalDescentEntities.METEOR, ctx -> new net.elementaldescent.client.entity.MeteorRenderer(ctx, ElementalDescentEntities.METEOR));
        EntityRendererRegistry.register(ElementalDescentEntities.GATE_PORTAL, ctx -> new net.elementaldescent.client.entity.GatePortalRenderer(ctx, ElementalDescentEntities.GATE_PORTAL));
        geo(ElementalDescentEntities.TYRANNOSAURUS, 1.8f);
        geo(ElementalDescentEntities.VELOCIRAPTOR, 0.6f);
        geo(ElementalDescentEntities.TRICERATOPS, 1.6f);
        geo(ElementalDescentEntities.BRACHIOSAURUS, 2.5f);
        geo(ElementalDescentEntities.STEGOSAURUS, 1.5f);
    }

    private static <T extends LivingEntity & GeoAnimatable> void geo(EntityType<T> type, float shadow) {
        EntityRendererRegistry.register(type, ctx -> new GeoMobRenderer<>(ctx, type, shadow));
    }
}
