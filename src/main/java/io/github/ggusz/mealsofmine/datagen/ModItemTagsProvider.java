package io.github.ggusz.mealsofmine.datagen;

import io.github.ggusz.mealsofmine.item.ModItems;
import io.github.ggusz.mealsofmine.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        tag(ModTags.Items.SOUP_INGREDIENTS)

                .add(ModItems.getRK(ModItems.SALT))
                .add(ModItems.getRK(ModItems.PEPPER))
                .add(ModItems.getRK(ModItems.NETHER_SPICE))


                .add(ItemIds.WHEAT)
                .add(ItemIds.SUGAR)
                .add(ItemIds.SNOWBALL)
                .add(ItemIds.BEETROOT)
                .add(ItemIds.COOKED_BEEF)
                .add(ItemIds.FERMENTED_SPIDER_EYE)
                .add(ItemIds.EGG)
                .add(ItemIds.MILK_BUCKET)

                .add(BlockItemIds.PUMPKIN.item())
                .add(BlockItemIds.COCOA_CROP.item())
                .add(BlockItemIds.DIRT.item())
        ;

    }
}
