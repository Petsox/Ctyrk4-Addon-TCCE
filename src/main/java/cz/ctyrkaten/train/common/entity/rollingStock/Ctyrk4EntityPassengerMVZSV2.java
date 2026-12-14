package cz.ctyrkaten.train.common.entity.rollingStock;

import cz.ctyrkaten.train.common.entity.RiderPosition;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import train.common.Traincraft;
import train.common.api.AbstractWorkCart;
import train.common.library.GuiIDs;

/** Work wagon with a crafting table and a furnace on board. */
public class Ctyrk4EntityPassengerMVZSV2 extends AbstractWorkCart {

    private static final int KEY_INVENTORY = 7;
    private static final int KEY_FURNACE = 9;

    public Ctyrk4EntityPassengerMVZSV2(World world) {
        super(world);
        furnaceItemStacks = new ItemStack[3];
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        updateBurning();
    }

    @Override
    public void updateRiderPosition() {
        RiderPosition.update(this);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    @Override
    public void pressKey(int key) {
        if (!(riddenByEntity instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) riddenByEntity;
        if (locked && !player.getDisplayName().equalsIgnoreCase(trainOwner)) return;
        if (key == KEY_INVENTORY) {
            player.openGui(Traincraft.instance, GuiIDs.CRAFTING_CART, worldObj, (int) posX, (int) posY, (int) posZ);
        } else if (key == KEY_FURNACE) {
            player.openGui(Traincraft.instance, GuiIDs.FURNACE_CART, worldObj, (int) posX, (int) posY, (int) posZ);
        }
    }

    @Override
    public boolean interactFirst(EntityPlayer player) {
        if (super.interactFirst(player)) return false;
        if (worldObj.isRemote) return true;
        if (lockThisCart(player.inventory.getCurrentItem(), player)) return true;
        boolean takenByOther = riddenByEntity instanceof EntityPlayer && riddenByEntity != player;
        if (!takenByOther) player.mountEntity(this);
        return true;
    }

    @Override
    public void setDead() {
        super.setDead();
        isDead = true;
    }

    @Override
    public boolean canBeRidden() {
        return true;
    }

    @Override
    public boolean isStorageCart() {
        return false;
    }

    @Override
    public int getSizeInventory() {
        return 0;
    }

    @Override
    public int getInventoryStackLimit() {
        return 0;
    }

    @Override
    public String getInventoryName() {
        return Ctyrk4EnumTrains.specOf(this).getDisplayName();
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer player) {
        return !isDead && player.getDistanceSqToEntity(this) <= 64D;
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return true;
    }

    @Override
    public void markDirty() {
    }
}
