package com.master.customrecords.item;

import com.master.customrecords.CustomRecordsMod;
import com.master.customrecords.datagen.ModJukeboxSongs;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public class ModItems {
	public static final Item CUSTOM_DISC = registerItem("custom_disc",
			properties -> new Item(properties.jukeboxPlayable(ModJukeboxSongs.CUSTOM_DISC_1_KEY).stacksTo(1).rarity(Rarity.UNCOMMON)));

	public static final CreativeModeTab CUSTOM_RECORDS_TAB = Registry.register(
			BuiltInRegistries.CREATIVE_MODE_TAB,
			Identifier.fromNamespaceAndPath(CustomRecordsMod.MOD_ID, "custom_records"),
			CreativeModeTab.builder()
					.title(Component.translatable("itemGroup.customrecords.custom_records"))
					.icon(() -> new ItemStack(CUSTOM_DISC))
					.displayItems((parameters, output) -> {
						output.accept(CUSTOM_DISC);
					})
					.build()
	);

	private static Item registerItem(String name, java.util.function.Function<Item.Properties, Item> factory) {
		Identifier id = Identifier.fromNamespaceAndPath(CustomRecordsMod.MOD_ID, name);
		Item item = factory.apply(new Item.Properties());
		return Registry.register(BuiltInRegistries.ITEM, id, item);
	}

	public static void registerModItems() {
		CustomRecordsMod.LOGGER.info("Registering custom music disc and creative tab");
	}
}
