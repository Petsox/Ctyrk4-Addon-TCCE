package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import train.common.Traincraft;
import train.common.api.Freight;
import train.common.library.GuiIDs;

public abstract class Ctyrk4FreightCar extends Freight {

    protected Ctyrk4FreightCar(World world) {
        super(world);
        cargoItems = new ItemStack[Ctyrk4EnumTrains.specOf(this).getInt(TrainParam.CARGO)];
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
            player.openGui(Traincraft.instance, GuiIDs.FREIGHT, worldObj, getEntityId(), -1, (int) posZ);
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
        cargoItems = InventoryNBT.read(tag, getSizeInventory());
    }

    /** Not read from the spec, its value can change under an existing wagon while tuning. */
    @Override
    public int getSizeInventory() {
        return cargoItems == null ? 0 : cargoItems.length;
    }

    @Override
    public String getInventoryName() {
        return Ctyrk4EnumTrains.specOf(this).getDisplayName();
    }
}
