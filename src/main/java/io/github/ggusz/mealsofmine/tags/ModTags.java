package io.github.ggusz.mealsofmine.tags;

import io.github.ggusz.mealsofmine.MealsOfMine;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks{
        private static TagKey<Block> createTag(String name){
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name));
        }
    }

    public static class Items{
        public static final TagKey<Item> SOUP_INGREDIENTS = createTag("cookable_items");





        private static TagKey<Item> createTag(String name){
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name));
        }
    }
}
