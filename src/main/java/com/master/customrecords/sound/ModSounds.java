package com.master.customrecords.sound;

import com.master.customrecords.CustomRecordsMod;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
	public static final Holder.Reference<SoundEvent> CUSTOM_DISC_1 = registerJukeboxSong("custom_disc_1");
	public static final Holder.Reference<SoundEvent> CUSTOM_DISC_2 = registerJukeboxSong("custom_disc_2");

	private static Holder.Reference<SoundEvent> registerJukeboxSong(String name) {
		Identifier id = Identifier.fromNamespaceAndPath(CustomRecordsMod.MOD_ID, name);
		return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
	}

	public static void registerSounds() {
		CustomRecordsMod.LOGGER.info("Registering custom disc sounds");
	}
}
