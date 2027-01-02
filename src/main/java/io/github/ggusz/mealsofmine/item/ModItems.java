package io.github.ggusz.mealsofmine.item;

import io.github.ggusz.mealsofmine.MealsOfMine;
import io.github.ggusz.mealsofmine.food.ModFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.function.Function;

public class ModItems {
    // MATERIALS
    public static final Item POT = registerItem("pot", Item::new);

    public static final Item EMPTY_SHAKER = registerItem("empty_shaker", Item::new);
    public static final Item WRAPPER = registerItem("wrapper", Item::new);
    public static final Item ROCKSALT = registerItem("rocksalt", Item::new);

    // SEASONINGS
    public static final Item SALT = registerItem("salt", Item::new);
    public static final Item PEPPER = registerItem("pepper", Item::new);
    public static final Item NETHER_SPICE = registerItem("nether_spice", Item::new);

    // SNACKS
    public static final Item CHOCOLATE_BAR = registerItem("chocolate_bar",
            properties -> new Item(properties.food(ModFoods.SNACK, ModFoods.CHOCOLATE_BAR_CONSUMABLE)));


    public static final Item PIGLIN_BAR = registerItem("piglin_bar",
            properties -> new Item(properties.food(ModFoods.SNACK, ModFoods.CHOCOLATE_BAR_CONSUMABLE)));

    public static final Item CRACKER = registerItem("cracker",
            properties -> new Item(properties.food(ModFoods.SNACK)));

    public static final Item BAG_OF_CHIPS = registerItem("bag_of_chips",
            properties -> new Item(properties.food(ModFoods.SNACK)));

    // DISHES
    public static final Item BORSCHTSCH = registerItem("borschtsch",
            properties -> new Item(properties.food(ModFoods.SOUP, ModFoods.SOUP_CONSUMABLE).usingConvertsTo(Items.BOWL)));
    public static final Item CHOCOLATE_ICE = registerItem("chocolate_ice",
            properties -> new Item(properties.food(ModFoods.SOUP, ModFoods.SOUP_CONSUMABLE).usingConvertsTo(Items.BOWL)));
    public static final Item CREAMY_PUMPKIN_SOUP = registerItem("creamy_pumpkin_soup",
            properties -> new Item(properties.food(ModFoods.SOUP, ModFoods.SOUP_CONSUMABLE).usingConvertsTo(Items.BOWL)));
    public static final Item DIRTY_BROTH = registerItem("dirty_broth",
            properties -> new Item(properties.food(ModFoods.SOUP, ModFoods.SOUP_CONSUMABLE).usingConvertsTo(Items.BOWL)));
    public static final Item SPAGHETTI_AND_EYEBALLS = registerItem("spaghetti_and_eyeballs",
            properties -> new Item(properties.food(ModFoods.SOUP, ModFoods.SOUP_CONSUMABLE).usingConvertsTo(Items.BOWL)));


    public static ResourceKey<Item> getRK(Item item){
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name)))));
    }

    private static void addItemsToIngredientTabItemGroup(Item item){
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(item);
        });
    }

    public static void RegisterModItems(){
        MealsOfMine.LOGGER.info("Registering Mod Items for " + MealsOfMine.ID);
//        addItemsToIngredientTabItemGroup(SALT);
//        addItemsToIngredientTabItemGroup(PEPPER);
//        addItemsToIngredientTabItemGroup(NETHER_SPICE);
    }
}