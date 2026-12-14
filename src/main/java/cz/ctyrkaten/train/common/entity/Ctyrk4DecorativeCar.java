package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import train.common.adminbook.ServerLogger;
import train.common.api.EntityRollingStock;

/** Wagon that neither carries anything nor can be ridden. */
public abstract class Ctyrk4DecorativeCar extends EntityRollingStock {

    protected Ctyrk4DecorativeCar(World world) {
        super(world);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    @Override
    public boolean interactFirst(EntityPlayer player) {
        playerEntity = player;
        return !super.interactFirst(player);
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (worldObj.isRemote || canBeDestroyedByPlayer(source)) return true;
        super.attackEntityFrom(source, amount);
        setRollingDirection(-getRollingDirection());
        setRollingAmplitude(10);
        setBeenAttacked();
        setDamage(getDamage() + amount * 10);
        if (getDamage() > 40) {
            setDead();
            ServerLogger.deleteWagon(this);
            if (source.getEntity() instanceof EntityPlayer) {
                dropCartAsItem(((EntityPlayer) source.getEntity()).capabilities.isCreativeMode);
            }
        }
        return true;
    }

    @Override
    public void setDead() {
        super.setDead();
        isDead = true;
    }

    @Override
    public boolean isStorageCart() {
        return false;
    }

    @Override
    public boolean isPoweredCart() {
        return false;
    }
}
