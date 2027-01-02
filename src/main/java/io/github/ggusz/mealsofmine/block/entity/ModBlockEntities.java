package io.github.ggusz.mealsofmine.block.entity;

import io.github.ggusz.mealsofmine.MealsOfMine;
import io.github.ggusz.mealsofmine.block.ModBlocks;
import io.github.ggusz.mealsofmine.block.entity.custom.StoveBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {


    public static final BlockEntityType<StoveBlockEntity> STOVE_BE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(MealsOfMine.ID, "stove_be"),
                    FabricBlockEntityTypeBuilder.create(StoveBlockEntity::new, ModBlocks.STOVE).build());



    public static void RegisterModBlockEntities(){
        MealsOfMine.LOGGER.info("Registering Mod BlockEntities for " + MealsOfMine.ID);
    }
}
