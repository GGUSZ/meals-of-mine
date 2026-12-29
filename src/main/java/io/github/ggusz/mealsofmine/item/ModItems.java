package io.github.ggusz.mealsofmine.item;

import io.github.ggusz.mealsofmine.MealsOfMine;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

    public static final Item ROCKSALT = registerItem("rocksalt", Item::new);

    public static final Item SALT = registerItem("salt", Item::new);
    public static final Item PEPPER = registerItem("pepper", Item::new);
    public static final Item NETHER_SPICE = registerItem("nether_spice", Item::new);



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