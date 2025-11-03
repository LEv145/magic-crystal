package magic_crystal.magic_crystal;

import magic_crystal.magic_crystal.item.ModItems;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Magiccrystal implements ModInitializer {
	public static final String MOD_ID = "magic-crystal";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");
        ModItems.initialize();
	}
}