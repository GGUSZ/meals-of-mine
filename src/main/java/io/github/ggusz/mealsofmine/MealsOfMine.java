package io.github.ggusz.mealsofmine;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MealsOfMine implements ModInitializer {
	public static final String ID = "meals_of_mine";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		LOGGER.info("GGUSZ's [meals_of_mine] is cooking up a fine stew...");
	}
}
