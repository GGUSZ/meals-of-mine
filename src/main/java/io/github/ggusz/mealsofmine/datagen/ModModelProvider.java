package io.github.ggusz.mealsofmine.datagen;

import io.github.ggusz.mealsofmine.block.ModBlocks;
import io.github.ggusz.mealsofmine.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.resources.Identifier;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.ROCKSALT_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.ROCKSALT_BRICKS);
        blockModelGenerators.createTrivialCube(ModBlocks.ROCKSALT_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.CHISELED_ROCKSALT);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.POT, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.EMPTY_SHAKER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WRAPPER, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ROCKSALT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SALT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PEPPER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHER_SPICE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.CHOCOLATE_BAR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PIGLIN_BAR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CRACKER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BAG_OF_CHIPS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.BORSCHTSCH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHOCOLATE_ICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CREAMY_PUMPKIN_SOUP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIRTY_BROTH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SPAGHETTI_AND_EYEBALLS, ModelTemplates.FLAT_ITEM);
    }
}
