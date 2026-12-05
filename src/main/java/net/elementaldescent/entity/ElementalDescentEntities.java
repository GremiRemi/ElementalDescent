package net.elementaldescent.entity;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.entity.boss.ElementalGuardian;
import net.elementaldescent.entity.boss.Ignivar;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ElementalDescentEntities {

    public static final EntityType<Ignivar> IGNIVAR = register("ignivar",
            EntityType.Builder.of(Ignivar::new, MobCategory.MONSTER)
                    .sized(1.4f, 2.7f)
                    .fireImmune());

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, ElementalDescent.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerElementalDescentEntities() {
        ElementalDescent.LOGGER.info("Registering Entities for " + ElementalDescent.MOD_ID);
        FabricDefaultAttributeRegistry.register(IGNIVAR, ElementalGuardian.createGuardianAttributes());
    }
}