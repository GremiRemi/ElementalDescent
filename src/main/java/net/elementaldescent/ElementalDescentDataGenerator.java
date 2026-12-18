package net.elementaldescent;

import net.elementaldescent.datagen.ElementalDescentEquipmentAssetProvider;
import net.elementaldescent.datagen.ElementalDescentModels;
import net.elementaldescent.world.biome.ElementalDescentBiomes;
import net.elementaldescent.world.dimension.ElementalDescentDimensions;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class ElementalDescentDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(ElementalDescentModels::new);
		pack.addProvider(ElementalDescentEquipmentAssetProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder builder) {
		builder.add(Registries.DIMENSION_TYPE, ElementalDescentDimensions::bootstrap);
	}
}
