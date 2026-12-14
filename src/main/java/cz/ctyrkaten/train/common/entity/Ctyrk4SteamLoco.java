package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import train.common.Traincraft;
import train.common.api.LiquidManager;
import train.common.api.SteamTrain;
import train.common.library.GuiIDs;

public abstract class Ctyrk4SteamLoco extends SteamTrain {

    protected Ctyrk4SteamLoco(World world) {
        super(world, LiquidManager.WATER_FILTER);
        fuelTrain = 0;
        locoInvent = new ItemStack[inventorySize];
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!worldObj.isRemote) checkInvent(locoInvent[0], locoInvent[1], this);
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
    public boolean canBeAdjusted(EntityMinecart cart) {
        return canBeAdjusted;
    }

    @Override
    public void pressKey(int key) {
        if (key == 7 && riddenByEntity instanceof EntityPlayer) {
            ((EntityPlayer) riddenByEntity).openGui(Traincraft.instance, GuiIDs.LOCO, worldObj, (int) posX, (int) posY, (int) posZ);
        }
    }

    @Override
    public boolean interactFirst(EntityPlayer player) {
        playerEntity = player;
        if (super.interactFirst(player)) return false;
        if (worldObj.isRemote) return true;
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
    protected void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setShort("fuelTrain", (short) fuelTrain);
        InventoryNBT.write(tag, locoInvent);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        fuelTrain = tag.getShort("fuelTrain");
        locoInvent = InventoryNBT.read(tag, getSizeInventory());
    }

    @Override
    public int getSizeInventory() {
        return inventorySize;
    }

    @Override
    public String getInventoryName() {
        return Ctyrk4EnumTrains.specOf(this).getDisplayName();
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return true;
    }
}
