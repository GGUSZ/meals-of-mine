package io.github.ggusz.mealsofmine.block.custom;


import io.github.ggusz.mealsofmine.block.entity.custom.StoveBlockEntity;
import io.github.ggusz.mealsofmine.item.ModItems;
import io.github.ggusz.mealsofmine.tags.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class StoveBlock extends BaseEntityBlock {

    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;

    public static final BooleanProperty HAS_POT = BooleanProperty.create("has_pot");
    public static final IntegerProperty ITEMS_INSIDE = IntegerProperty.create("items_inside", 0, 3);

    public static final IntegerProperty COOK_TIME = IntegerProperty.create("cook_time", 0, 200);


    public StoveBlock(Properties properties) {
        super(properties);
        registerDefaultState(this.defaultBlockState().setValue(HAS_POT, false));
    }

    // Block entity stuff
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new StoveBlockEntity(worldPosition, blockState);
    }

    // TODO figure out better clicking stuff
    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {

        if(state.getValue(HAS_POT)) {
            if(level.getBlockEntity(pos) instanceof StoveBlockEntity stoveBlockEntity) {
                boolean stoveHasSpace = state.getValue(ITEMS_INSIDE) < 3;

                // Give Stove item
                if(stoveHasSpace && isValidItem(itemStack)) {
                    stoveBlockEntity.setTheItem(itemStack.copyWithCount(1), state.getValue(ITEMS_INSIDE));
                    level.setBlockAndUpdate(pos, state.setValue(ITEMS_INSIDE, state.getValue(ITEMS_INSIDE) + 1));
                    itemStack.shrink(1);
                    level.playLocalSound(pos, SoundEvents.DECORATED_POT_SHATTER, SoundSource.BLOCKS, 0.25f, 1f, false);
                    level.playLocalSound(pos, SoundEvents.DECORATED_POT_INSERT, SoundSource.BLOCKS, 1f, 0.5f, false);
                    level.playLocalSound(pos, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.BLOCKS, 0.5f, 1f, false);
                }
                // Take item from Stove
                else if (!stoveHasSpace) {
                    List<ItemStack> stackList = stoveBlockEntity.getAllItems();

                    for(ItemStack stack : stackList) {
                        player.drop(stack, false, Prediction.PREDICTED);
                    }
                    stoveBlockEntity.clearContent();
                    level.setBlockAndUpdate(pos, state.setValue(ITEMS_INSIDE, 0));
                    level.playLocalSound(pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1f, 1f, false);
                }
            }
        }
        else{
            if(itemStack.is(ModItems.POT)) {
                level.setBlockAndUpdate(pos, state.setValue(HAS_POT, true));
                itemStack.shrink(1);
//                level.playLocalSound(pos, SoundEvents.METAL, SoundSource.BLOCKS, 0.25f, 0.25f, false);
                level.playLocalSound(pos, SoundEvents.DECORATED_POT_SHATTER, SoundSource.BLOCKS, 0.25f, 1f, false);
                level.playLocalSound(pos, SoundEvents.DECORATED_POT_INSERT, SoundSource.BLOCKS, 1f, 0.5f, false);
                level.playLocalSound(pos, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.BLOCKS, 0.5f, 1f, false);
            }
        }



        return InteractionResult.SUCCESS;
    }


    private boolean isValidItem(ItemStack itemStack) {
        return itemStack.is(ModTags.Items.SOUP_INGREDIENTS);
    }





    @Override
    public void playerDestroy(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack destroyedWith) {
        if(level.getBlockEntity(pos) instanceof StoveBlockEntity stoveBlockEntity) {
            stoveBlockEntity.drops();
            level.updateNeighbourForOutputSignal(pos, this);
        }


        super.playerDestroy(level, player, pos, state, blockEntity, destroyedWith);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return super.getShape(state, level, pos, context);
    }


    //region HorizontalDirectionalBlock Methods
    @Override
    public BlockState getStateForPlacement(final BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }
    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return (BlockState)state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
    //endregion


    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
        builder.add(HAS_POT);
        builder.add(ITEMS_INSIDE);
    }

}
