package cz.ctyrkaten.train.common.entity;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.Constants;

final class InventoryNBT {

    private InventoryNBT() {
    }

    static void write(NBTTagCompound tag, ItemStack[] inventory) {
        NBTTagList items = new NBTTagList();
        for (int slot = 0; slot < inventory.length; slot++) {
            if (inventory[slot] == null) continue;
            NBTTagCompound item = new NBTTagCompound();
            item.setByte("Slot", (byte) slot);
            inventory[slot].writeToNBT(item);
            items.appendTag(item);
        }
        tag.setTag("Items", items);
    }

    static ItemStack[] read(NBTTagCompound tag, int size) {
        ItemStack[] inventory = new ItemStack[size];
        NBTTagList items = tag.getTagList("Items", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < items.tagCount(); i++) {
            NBTTagCompound item = items.getCompoundTagAt(i);
            int slot = item.getByte("Slot") & 0xff;
            if (slot < size) {
                inventory[slot] = ItemStack.loadItemStackFromNBT(item);
            }
        }
        return inventory;
    }
}
