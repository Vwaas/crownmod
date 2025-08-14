package net.rat66.crownmod;

import net.fabricmc.api.ModInitializer;

import net.rat66.crownmod.item.ModItemGroups;
import net.rat66.crownmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Crownmod implements ModInitializer {
	public static final String MOD_ID = "crownmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");
        ModItemGroups.registerItemGroups();
        ModItems.registerModItems();
	}
}