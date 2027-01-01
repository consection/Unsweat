package net.consection.unsweat;

import net.consection.unsweat.datagen.ModBlockLootTableProvider;
import net.consection.unsweat.datagen.ModBlockTagsProvider;
import net.consection.unsweat.datagen.ModRecipeProvider;
import net.consection.unsweat.datagen.modModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class UnsweatHeatDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

		pack.addProvider(modModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
