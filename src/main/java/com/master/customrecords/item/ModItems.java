package com.master.customrecords.item;

import com.master.customrecords.CustomRecordsMod;
import com.master.customrecords.datagen.ModJukeboxSongs;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ModItems {
	public static final Item CUSTOM_DISC_1 = registerItem("custom_disc_1",
			properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.CUSTOM_DISC_1_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));

	public static final Item CUSTOM_DISC_2 = registerItem("custom_disc_2",
			properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.CUSTOM_DISC_2_KEY).stacksTo(1).rarity(Rarity.RARE)));

	private static Item registerItem(String name, java.util.function.Function<Item.Properties, Item> factory) {
		Identifier id = Identifier.fromNamespaceAndPath(CustomRecordsMod.MOD_ID, name);
		Item item = factory.apply(new Item.Properties());
		return Registry.register(BuiltInRegistries.ITEM, id, item);
	}

	public static void registerModItems() {
		CustomRecordsMod.LOGGER.info("Registering custom music disc items");
	}
}
