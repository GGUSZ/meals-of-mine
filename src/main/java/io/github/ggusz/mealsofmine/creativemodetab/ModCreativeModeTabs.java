package io.github.ggusz.mealsofmine.creativemodetab;

import io.github.ggusz.mealsofmine.MealsOfMine;
import io.github.ggusz.mealsofmine.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {


    public static final CreativeModeTab MEALS_OF_MINE_TAB =
            Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                    Identifier.fromNamespaceAndPath(MealsOfMine.ID, "meals_of_mine_items"),
                    FabricCreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.SALT))
                            .title(Component.translatable("creativemodetab.meals_of_mine.meals_of_mine_items"))
                            .displayItems(
                                    (parameters, output) -> {
                                        output.accept(ModItems.SALT);
                                        output.accept(ModItems.PEPPER);
                                        output.accept(ModItems.NETHER_SPICE);
                                    }
                            )

                            .build());

    public static void RegisterModCreativeModeTabs(){
        MealsOfMine.LOGGER.info("Registering Mod Creative Mode Tabs for " + MealsOfMine.ID);

    }


}
