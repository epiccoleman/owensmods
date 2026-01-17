package com.coleman.owenssmods;

import com.coleman.owenssmods.item.BlackStaffItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Owensmods implements ModInitializer {
	public static final String MOD_ID = "owensmods";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// Register the Black Staff item
	// Attack damage: 9 base + 1 hand = 10 total damage
	public static final Item BLACK_STAFF = registerItem("black_staff",
		new BlackStaffItem(new Item.Properties()
			.stacksTo(1)  // Weapons typically don't stack
			.durability(2031)  // Same as netherite sword
			.attributes(SwordItem.createAttributes(Tiers.NETHERITE, 5, -2.4f))
		)
	);

	@Override
	public void onInitialize() {
		LOGGER.info("OwensMods loading...");

		// Add Black Staff to the Combat creative tab so it's easy to find
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
			entries.accept(BLACK_STAFF);
		});

		LOGGER.info("OwensMods loaded! Black Staff is ready.");
	}

	// Helper method to register items
	private static Item registerItem(String name, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, name), item);
	}
}
