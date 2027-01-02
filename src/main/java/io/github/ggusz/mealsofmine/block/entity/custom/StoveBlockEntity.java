package io.github.ggusz.mealsofmine.block.entity.custom;

import io.github.ggusz.mealsofmine.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class StoveBlockEntity extends BlockEntity implements Container {
    public NonNullList<ItemStack> inventory = NonNullList.withSize(3, ItemStack.EMPTY);

    public StoveBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.STOVE_BE, worldPosition, blockState);
    }

    @Override
    public void clearContent() {
        inventory.set(0, ItemStack.EMPTY);
        inventory.set(1, ItemStack.EMPTY);
        inventory.set(2, ItemStack.EMPTY);
    }

    public void drops(){
        Containers.dropContents(this.level, this.worldPosition, this.inventory);
    }

    public void setTheItem(ItemStack itemStack, int index) {
       inventory.set(index, itemStack);
    }

    public NonNullList<ItemStack> getAllItems() {
        return inventory;
    }


    @Override
    public int getContainerSize() {
        return 2;
    }

    @Override
    public boolean isEmpty() {
        boolean result = false;
        for(int i = 0; i < inventory.size(); ++i) {
            if(inventory.get(i).isEmpty()) {
                result = true;
            }
        }
        return result;
    }

    @Override
    public ItemStack getItem(int slot) {
        return inventory.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        return null;
    }

    public void removeStack(ItemStack stack){
        for(int i = 0; i < inventory.size(); i++){
            if(inventory.get(i).equals(stack)){
                inventory.set(i, ItemStack.EMPTY);
            }
        }
    }


    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return null;
    }

    @Override
    public void setItem(int slot, ItemStack itemStack) {

    }


    // region SAVING DATA

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.inventory);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, this.inventory);
    }
    // endregion


    //region BLOCK ENTITY SYNC METHODS

    @Override
    public void setChanged() {
        super.setChanged();
        if (!level.isClientSide()){
            level.sendBlockUpdated(worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return false;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return saveWithoutMetadata(registries);
    }
    // endregion
}
