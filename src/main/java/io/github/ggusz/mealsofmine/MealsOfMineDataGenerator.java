package io.github.ggusz.mealsofmine;

import io.github.ggusz.mealsofmine.datagen.ModBlockLootTableProvider;
import io.github.ggusz.mealsofmine.datagen.ModBlockTagsProvider;
import io.github.ggusz.mealsofmine.datagen.ModItemTagsProvider;
import io.github.ggusz.mealsofmine.datagen.ModModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

import java.io.IOException;

public class MealsOfMineDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModBlockTagsProvider::new);
        pack.addProvider(ModBlockLootTableProvider::new);
        pack.addProvider(ModItemTagsProvider::new);
    }
}
