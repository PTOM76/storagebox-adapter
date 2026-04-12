package net.pitan76.storageboxadapter.util;

import net.minecraft.item.ItemStack;
import net.pitan76.mcpitanlib.api.registry.CompatRegistryLookup;
import net.pitan76.mcpitanlib.api.util.ItemStackUtil;
import net.pitan76.mcpitanlib.api.util.item.ItemUtil;
import org.jetbrains.annotations.Nullable;

public class StorageBoxUtil {
    public static boolean isStorageBox(ItemStack stack) {
        return ItemUtil.toId(ItemStackUtil.getItem(stack)).toString().equalsIgnoreCase("storagebox:storagebox");
    }

    public static boolean isStorageBox(net.pitan76.mcpitanlib.midohra.item.ItemStack stack) {
        return isStorageBox(stack.toMinecraft());
    }

    public static ItemStack getStack(ItemStack storageBoxStack, @Nullable CompatRegistryLookup registryLookup) {
        return StorageBoxAPIHook.getStack(storageBoxStack, registryLookup);
    }

    public static net.pitan76.mcpitanlib.midohra.item.ItemStack getStack(net.pitan76.mcpitanlib.midohra.item.ItemStack storageBoxStack, @Nullable CompatRegistryLookup registryLookup) {
        return net.pitan76.mcpitanlib.midohra.item.ItemStack.of(getStack(storageBoxStack.toMinecraft(), registryLookup));
    }

    public static int getCount(ItemStack storageBoxStack, @Nullable CompatRegistryLookup registryLookup) {
        return StorageBoxAPIHook.getCount(storageBoxStack, registryLookup);
    }

    public static int getCount(net.pitan76.mcpitanlib.midohra.item.ItemStack storageBoxStack, @Nullable CompatRegistryLookup registryLookup) {
        return getCount(storageBoxStack.toMinecraft(), registryLookup);
    }

    public static void setCount(ItemStack storageBoxStack, int count) {
        StorageBoxAPIHook.setCount(storageBoxStack, count);
    }

    public static void setCount(net.pitan76.mcpitanlib.midohra.item.ItemStack storageBoxStack, int count) {
        setCount(storageBoxStack.toMinecraft(), count);
    }

    public static void setStack(ItemStack storageBoxStack, ItemStack newStack, CompatRegistryLookup registryLookup) {
        StorageBoxAPIHook.setStack(storageBoxStack, newStack, registryLookup);
    }

    public static void setStack(net.pitan76.mcpitanlib.midohra.item.ItemStack storageBoxStack, net.pitan76.mcpitanlib.midohra.item.ItemStack newStack, CompatRegistryLookup registryLookup) {
        setStack(storageBoxStack.toMinecraft(), newStack.toMinecraft(), registryLookup);
    }

    public static boolean canInsert(ItemStack insertStack) {
        return StorageBoxAPIHook.canInsert(insertStack);
    }

    public static boolean canInsert(net.pitan76.mcpitanlib.midohra.item.ItemStack insertStack) {
        return canInsert(insertStack.toMinecraft());
    }
}
