package net.consection.unsweat;

import net.consection.unsweat.block.ModBlocks;
import net.consection.unsweat.creativeModeTabs.CreativeModeTabs;
import net.consection.unsweat.item.ModItems;
import net.consection.unsweat.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnsweatHeat implements ModInitializer {
	public static final String MOD_ID = "unsweat-heat";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		CreativeModeTabs.registerCreativeModeTabs();
		ModBlocks.registerModBlocks();
		ModSounds.registerSounds();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
