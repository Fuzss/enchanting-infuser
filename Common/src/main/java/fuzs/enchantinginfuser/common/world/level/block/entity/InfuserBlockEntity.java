package fuzs.enchantinginfuser.common.world.level.block.entity;

import fuzs.enchantinginfuser.common.init.ModRegistry;
import fuzs.enchantinginfuser.common.world.inventory.InfuserMenu;
import fuzs.enchantinginfuser.common.world.level.block.InfuserBlock;
import fuzs.enchantinginfuser.common.world.level.block.InfuserType;
import fuzs.puzzleslib.common.api.block.v1.entity.BlockEntityHelper;
import fuzs.puzzleslib.common.api.block.v1.entity.TickingBlockEntity;
import fuzs.puzzleslib.common.api.container.v1.ContainerTemplate;
import fuzs.puzzleslib.common.api.container.v1.MenuProviderWithData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.LockCode;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class InfuserBlockEntity extends EnchantingTableBlockEntity implements WorldlyContainer, TickingBlockEntity, ContainerTemplate, MenuProviderWithData<InfuserType> {
    private final NonNullList<ItemStack> items = NonNullList.withSize(1, ItemStack.EMPTY);
    private LockCode lockKey = LockCode.NO_LOCK;

    public InfuserBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(blockPos, Blocks.ENCHANTING_TABLE.defaultBlockState());
        BlockEntityHelper.init(this, ModRegistry.INFUSER_BLOCK_ENTITY_TYPE.value(), blockState);
    }

    @Override
    public void loadAdditional(ValueInput valueInput) {
        super.loadAdditional(valueInput);
        this.lockKey = LockCode.fromTag(valueInput);
        this.items.clear();
        ContainerHelper.loadAllItems(valueInput, this.items);
    }

    @Override
    protected void saveAdditional(ValueOutput valueOutput) {
        super.saveAdditional(valueOutput);
        this.lockKey.addToTag(valueOutput);
        ContainerHelper.saveAllItems(valueOutput, this.items, true);
    }

    @Override
    @Nullable
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    public NonNullList<ItemStack> getContainerItems() {
        return this.items;
    }

    @Override
    public int getContainerSize() {
        return this.items.size();
    }

    @Override
    public ItemStack getContainerItem(int slot) {
        return this.items.get(slot);
    }

    @Override
    public ItemStack removeContainerItem(int slot, int amount) {
        return ContainerHelper.removeItem(this.items, slot, amount);
    }

    @Override
    public ItemStack removeContainerItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(this.items, slot);
    }

    @Override
    public void setContainerItem(int slot, ItemStack itemStack) {
        this.items.set(slot, itemStack);
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public boolean canPlaceItem(int index, ItemStack itemStack) {
        if (index == 0) {
            return this.getItem(0).isEmpty();
        } else {
            return false;
        }
    }

    @Override
    public int[] getSlotsForFace(Direction direction) {
        return new int[]{0};
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack itemStack, @Nullable Direction direction) {
        return this.canPlaceItem(index, itemStack);
    }

    @Override
    public boolean canTakeItemThroughFace(int index, ItemStack itemStack, Direction direction) {
        // only allow extracting of enchantable item
        return index == 0 && (itemStack.isEnchanted() || itemStack.is(Items.ENCHANTED_BOOK));
    }

    public boolean canOpen(Player player) {
        return this.lockKey.canUnlock(player);
    }

    @Override
    public void clientTick(Level level, BlockPos blockPos, BlockState blockState) {
        bookAnimationTick(level, blockPos, blockState, this);
    }

    @Override
    public InfuserType getMenuData(ServerPlayer serverPlayer) {
        return ((InfuserBlock) this.getBlockState().getBlock()).getType();
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        if (this.canOpen(player) && this.getBlockState().getBlock() instanceof InfuserBlock block) {
            InfuserMenu infuserMenu = new InfuserMenu(block.getType(),
                    containerId,
                    inventory,
                    this,
                    ContainerLevelAccess.create(this.getLevel(), this.getBlockPos()));
            infuserMenu.addSlotListener(infuserMenu);
            return infuserMenu;
        } else {
            BaseContainerBlockEntity.sendChestLockedNotifications(Vec3.atCenterOf(this.getBlockPos()),
                    player,
                    this.getDisplayName());
            return null;
        }
    }

    @Override
    public Component getDisplayName() {
        return super.getDisplayName();
    }
}
