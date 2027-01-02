package io.github.ggusz.mealsofmine;

import io.github.ggusz.mealsofmine.block.ModBlocks;
import io.github.ggusz.mealsofmine.block.entity.ModBlockEntities;
import io.github.ggusz.mealsofmine.creativemodetab.ModCreativeModeTabs;
import io.github.ggusz.mealsofmine.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MealsOfMine implements ModInitializer {
	public static final String ID = "meals_of_mine";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.RegisterModCreativeModeTabs();
		ModItems.RegisterModItems();
		ModBlocks.RegisterModBlocks();
		ModBlockEntities.RegisterModBlockEntities();

		LOGGER.info("GGUSZ's [meals_of_mine] is cooking up a fine stew...");
	}

	public static Identifier create_id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
