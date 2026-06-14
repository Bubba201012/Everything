/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.everything.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import net.mcreator.everything.item.*;
import net.mcreator.everything.EverythingMod;

public class EverythingModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, EverythingMod.MODID);
	public static final RegistryObject<Item> GREEN_SUNFLOWER;
	public static final RegistryObject<Item> PURPLE_SUNFLOWER;
	public static final RegistryObject<Item> RED_SUNFLOWER;
	public static final RegistryObject<Item> BLUE_SUNFLOWER;
	public static final RegistryObject<Item> WHITE_SUNFLOWER;
	public static final RegistryObject<Item> ORANGE_SUNFLOWER;
	static {
		GREEN_SUNFLOWER = REGISTRY.register("green_sunflower", GreenSunflowerItem::new);
		PURPLE_SUNFLOWER = REGISTRY.register("purple_sunflower", PurpleSunflowerItem::new);
		RED_SUNFLOWER = REGISTRY.register("red_sunflower", RedSunflowerItem::new);
		BLUE_SUNFLOWER = REGISTRY.register("blue_sunflower", BlueSunflowerItem::new);
		WHITE_SUNFLOWER = REGISTRY.register("white_sunflower", WhiteSunflowerItem::new);
		ORANGE_SUNFLOWER = REGISTRY.register("orange_sunflower", OrangeSunflowerItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}