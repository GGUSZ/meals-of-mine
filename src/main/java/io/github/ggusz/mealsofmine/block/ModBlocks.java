package io.github.ggusz.mealsofmine.block;

import io.github.ggusz.mealsofmine.MealsOfMine;
import io.github.ggusz.mealsofmine.block.custom.StoveBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    public static final Block STOVE = RegisterBlock("stove",
            properties -> new StoveBlock(
                    properties.strength(0.6F)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
                            .noOcclusion()
            )
    );

    public static final Block ROCKSALT_BLOCK = RegisterBlock("rocksalt_block",
            properties -> new Block(
                    properties.strength(0.2F)
                            .sound(BlockSoundSets.SAND)
            )
    );

    public static final Block CHISELED_ROCKSALT = RegisterBlock("chiseled_rocksalt",
            properties -> new Block(
                    properties.strength(1.0F)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
            )
    );

    public static final Block ROCKSALT_ORE = RegisterBlock("rocksalt_ore",
            properties -> new Block(
                    properties.strength(1.0F)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
            )
    );

    public static final Block ROCKSALT_BRICKS = RegisterBlock("rocksalt_bricks",
            properties -> new Block(
                    properties.strength(1.0F)
                            .requiresCorrectToolForDrops()
                            .sound(BlockSoundSets.STONE)
            )
    );

    public static ResourceKey<Block> getRK(Block block){
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }


    private static Block RegisterBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK,
                Identifier.fromNamespaceAndPath(MealsOfMine.ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MealsOfMine.ID, name)))));
    }

    public static void RegisterModBlocks(){
        MealsOfMine.LOGGER.info("Registering Mod Blocks for " + MealsOfMine.ID);
    }
}
