package net.us.naturaager;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import net.us.naturaager.register.NaturaAgerItems;
import net.us.naturaager.util.ModEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NaturaAger implements ModInitializer {
	public static final String MOD_ID = "naturaager";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
//		LOGGER.info("Hello Fabric world!");

		NaturaAgerItems.initialize();
		ModEvents.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
