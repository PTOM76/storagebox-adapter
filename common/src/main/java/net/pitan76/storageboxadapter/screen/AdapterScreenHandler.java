
package net.pitan76.storageboxadapter.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.screen.slot.Slot;
import net.pitan76.mcpitanlib.api.entity.Player;
import net.pitan76.mcpitanlib.api.gui.ExtendedScreenHandler;
import net.pitan76.mcpitanlib.api.network.PacketByteUtil;
import net.pitan76.mcpitanlib.api.util.*;
import net.pitan76.mcpitanlib.api.util.inventory.CompatInventory;
import net.pitan76.mcpitanlib.api.util.inventory.CompatPlayerInventory;
import net.pitan76.mcpitanlib.midohra.util.math.BlockPos;
import net.pitan76.storageboxadapter.block.AdapterBlockEntity;
import net.pitan76.storageboxadapter.screen.slot.StorageBoxSlot;
import org.jetbrains.annotations.Nullable;

public class AdapterScreenHandler extends ExtendedScreenHandler {
    public Inventory inv;
    public CompatPlayerInventory playerInventory;
    public AdapterBlockEntity tile;

    public AdapterScreenHandler(int syncId, PlayerInventory playerInventory, PacketByteBuf buf) {
        this(syncId, playerInventory, null, new CompatInventory(1));

        try {
            int x = PacketByteUtil.readInt(buf);
            int y = PacketByteUtil.readInt(buf);
            int z = PacketByteUtil.readInt(buf);

            Player player = new Player(playerInventory.player);
            tile = player.getMidohraWorld()
                    .getBlockEntity(BlockPos.of(x, y, z))
                    .getCompatBlockEntity(AdapterBlockEntity.class);
        } catch (IndexOutOfBoundsException ignored) { }
    }

    public AdapterScreenHandler(int syncId, PlayerInventory playerInventory, @Nullable AdapterBlockEntity tile, Inventory inv) {
        super(ScreenHandlers.ADAPTER, syncId);

        this.inv = inv;
        this.playerInventory = new CompatPlayerInventory(playerInventory);
        this.tile = tile;
        addPlayerMainInventorySlots(playerInventory, 8, 84);
        addPlayerHotbarSlots(playerInventory, 8, 142);
        addStorageBoxSlot(inv, 0, 80, 35); // StorageBox Slot
    }

    public void addStorageBoxSlot(Inventory inventory, int index, int x, int y) {
        StorageBoxSlot slot = new StorageBoxSlot(this, inventory, index, x, y);
        this.callAddSlot(slot);
    }

    @Override
    public ItemStack quickMoveOverride(Player player, int index) {
        Slot slot = ScreenHandlerUtil.getSlot(this, index);
        if (SlotUtil.hasStack(slot)) {
            ItemStack originalStack = SlotUtil.getStack(slot);

            if (index == 36) { // StorageBox Slot
                if (!this.callInsertItem(originalStack, 0, 36, false)) {
                    return ItemStackUtil.empty();
                }
            } else if (!this.callInsertItem(originalStack, 36, 37, false)) {
                return ItemStackUtil.empty();
            } else if (!this.callInsertItem(originalStack, 0, 36, false)) {
                return ItemStackUtil.empty();
            }

            if (ItemStackUtil.isEmpty(originalStack)) {
                SlotUtil.setStack(slot, ItemStackUtil.empty());
            } else {
                SlotUtil.markDirty(slot);
            }
        }
        return ItemStackUtil.empty();
    }
}