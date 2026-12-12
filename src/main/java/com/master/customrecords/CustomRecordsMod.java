package com.master.customrecords;

import com.master.customrecords.item.ModItems;
import com.master.customrecords.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomRecordsMod implements ModInitializer {
	public static final String MOD_ID = "customrecords";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Custom Records for the Master");
		ModSounds.registerSounds();
		ModItems.registerModItems();
		// Creative tab is registered statically in ModItems
	}
}
