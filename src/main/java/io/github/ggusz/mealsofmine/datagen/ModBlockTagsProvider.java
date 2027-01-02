package io.github.ggusz.mealsofmine.datagen;

import io.github.ggusz.mealsofmine.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        // PICKAXE MINEABLE
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.CHISELED_ROCKSALT))
                .add(ModBlocks.getRK(ModBlocks.ROCKSALT_ORE))
                .add(ModBlocks.getRK(ModBlocks.ROCKSALT_BRICKS))
        ;

        // SHOVEL MINEABLE
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.getRK(ModBlocks.ROCKSALT_BLOCK))
        ;
    }
}
