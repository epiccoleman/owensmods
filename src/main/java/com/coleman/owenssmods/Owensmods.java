package com.coleman.owenssmods;

import com.coleman.owenssmods.item.BlackStaffItem;
import com.coleman.owenssmods.item.CardItem;
import com.coleman.owenssmods.item.StaffItem;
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

	// ============== BLACK STAFF (original item) ==============
	public static final Item BLACK_STAFF = registerItem("black_staff",
		new BlackStaffItem(new Item.Properties()
			.stacksTo(1)
			.durability(2031)
			.attributes(SwordItem.createAttributes(Tiers.NETHERITE, 5, -2.4f))
		)
	);

	// ============== CARDS ==============
	public static final Item CLUBS_CARD = registerItem("clubs_card",
		new CardItem(new Item.Properties().stacksTo(16), CardItem.CardType.CLUBS)
	);

	public static final Item DIAMONDS_CARD = registerItem("diamonds_card",
		new CardItem(new Item.Properties().stacksTo(16), CardItem.CardType.DIAMONDS)
	);

	public static final Item SPADES_CARD = registerItem("spades_card",
		new CardItem(new Item.Properties().stacksTo(16), CardItem.CardType.SPADES)
	);

	public static final Item HEARTS_CARD = registerItem("hearts_card",
		new CardItem(new Item.Properties().stacksTo(16), CardItem.CardType.HEARTS)
	);

	// ============== STAFFS ==============
	// Staff of Clubs: 11 damage
	public static final Item STAFF_OF_CLUBS = registerItem("staff_of_clubs",
		new StaffItem(Tiers.NETHERITE, new Item.Properties()
			.stacksTo(1)
			.durability(1500)
			.attributes(SwordItem.createAttributes(Tiers.NETHERITE,
				StaffItem.getAttackDamageForType(StaffItem.StaffType.CLUBS), -2.4f)),
			StaffItem.StaffType.CLUBS)
	);

	// Staff of Diamonds: 8 damage
	public static final Item STAFF_OF_DIAMONDS = registerItem("staff_of_diamonds",
		new StaffItem(Tiers.DIAMOND, new Item.Properties()
			.stacksTo(1)
			.durability(1200)
			.attributes(SwordItem.createAttributes(Tiers.DIAMOND,
				StaffItem.getAttackDamageForType(StaffItem.StaffType.DIAMONDS), -2.4f)),
			StaffItem.StaffType.DIAMONDS)
	);

	// Staff of Spades: 7 damage
	public static final Item STAFF_OF_SPADES = registerItem("staff_of_spades",
		new StaffItem(Tiers.IRON, new Item.Properties()
			.stacksTo(1)
			.durability(1000)
			.attributes(SwordItem.createAttributes(Tiers.IRON,
				StaffItem.getAttackDamageForType(StaffItem.StaffType.SPADES), -2.4f)),
			StaffItem.StaffType.SPADES)
	);

	// Staff of Hearts: 6 damage
	public static final Item STAFF_OF_HEARTS = registerItem("staff_of_hearts",
		new StaffItem(Tiers.IRON, new Item.Properties()
			.stacksTo(1)
			.durability(800)
			.attributes(SwordItem.createAttributes(Tiers.IRON,
				StaffItem.getAttackDamageForType(StaffItem.StaffType.HEARTS), -2.4f)),
			StaffItem.StaffType.HEARTS)
	);

	@Override
	public void onInitialize() {
		LOGGER.info("OwensMods loading...");

		// Add items to creative tabs
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
			entries.accept(BLACK_STAFF);
			entries.accept(STAFF_OF_CLUBS);
			entries.accept(STAFF_OF_DIAMONDS);
			entries.accept(STAFF_OF_SPADES);
			entries.accept(STAFF_OF_HEARTS);
		});

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
			entries.accept(CLUBS_CARD);
			entries.accept(DIAMONDS_CARD);
			entries.accept(SPADES_CARD);
			entries.accept(HEARTS_CARD);
		});

		LOGGER.info("OwensMods loaded!");
	}

	private static Item registerItem(String name, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, name), item);
	}
}
