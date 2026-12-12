package com.master.customrecords.datagen;

import com.master.customrecords.CustomRecordsMod;
import com.master.customrecords.sound.ModSounds;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;

public class ModJukeboxSongs {
	public static final ResourceKey<JukeboxSong> CUSTOM_DISC_1_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			Identifier.fromNamespaceAndPath(CustomRecordsMod.MOD_ID, "custom_disc_1"));
	public static final ResourceKey<JukeboxSong> CUSTOM_DISC_2_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			Identifier.fromNamespaceAndPath(CustomRecordsMod.MOD_ID, "custom_disc_2"));

	public static void bootstrap(BootstrapContext<JukeboxSong> context) {
		register(context, CUSTOM_DISC_1_KEY, ModSounds.CUSTOM_DISC_1, 65, 15);
		register(context, CUSTOM_DISC_2_KEY, ModSounds.CUSTOM_DISC_2, 240, 12);
	}

	private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key,
								 Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
		context.register(key, new JukeboxSong(soundEvent,
				Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())), lengthInSeconds, comparatorOutput));
	}
}
