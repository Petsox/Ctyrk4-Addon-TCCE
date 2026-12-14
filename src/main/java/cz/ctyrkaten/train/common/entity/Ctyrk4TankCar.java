package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import train.common.Traincraft;
import train.common.api.LiquidTank;
import train.common.library.GuiIDs;

public abstract class Ctyrk4TankCar extends LiquidTank {

    /** Full and empty container. */
    private static final int SLOTS = 2;

    protected Ctyrk4TankCar(World world) {
        super(world);
        cargoItems = new ItemStack[SLOTS];
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        checkInvent(cargoItems[0]);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    @Override
    public boolean interactFirst(EntityPlayer player) {
        playerEntity = player;
        if (super.interactFirst(player)) return false;
        if (!worldObj.isRemote) {
            player.openGui(Traincraft.instance, GuiIDs.LIQUID, worldObj, getEntityId(), -1, (int) posZ);
        }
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
        InventoryNBT.write(tag, cargoItems);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        cargoItems = InventoryNBT.read(tag, SLOTS);
    }

    @Override
    public int getSizeInventory() {
        return SLOTS;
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
    public boolean isStorageCart() {
        return true;
    }
}
