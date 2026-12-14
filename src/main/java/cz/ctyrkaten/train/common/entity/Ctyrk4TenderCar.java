package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidRegistry;
import train.common.Traincraft;
import train.common.api.LiquidManager;
import train.common.api.Tender;
import train.common.library.GuiIDs;

public abstract class Ctyrk4TenderCar extends Tender {

    /** One slot for water and fifteen for coal, the tender GUI is built for exactly this many. */
    private static final int SLOTS = 16;

    protected Ctyrk4TenderCar(World world) {
        super(world, FluidRegistry.WATER, 0, LiquidManager.WATER_FILTER);
        tenderItems = new ItemStack[SLOTS];
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        checkInvent(tenderItems[0], this);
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
            player.openGui(Traincraft.instance, GuiIDs.TENDER, worldObj, getEntityId(), -1, (int) posZ);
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
        InventoryNBT.write(tag, tenderItems);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        tenderItems = InventoryNBT.read(tag, SLOTS);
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
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return true;
    }
}
