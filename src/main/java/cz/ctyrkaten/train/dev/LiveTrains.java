package cz.ctyrkaten.train.dev;

import cpw.mods.fml.relauncher.ReflectionHelper;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import train.common.api.EntityRollingStock;
import train.common.api.Locomotive;

import java.util.ArrayList;

/** Traincraft copies some constants into a train when it spawns. This repeats it for trains already placed. */
public final class LiveTrains {

    private LiveTrains() {
    }

    public static void refresh(World world, TrainSpec spec) {
        if (world == null) return;
        // a copy, because replacing a bogie changes the list
        for (Object entity : new ArrayList<Object>(world.loadedEntityList)) {
            if (entity instanceof EntityRollingStock
                    && Ctyrk4EnumTrains.specOf((EntityRollingStock) entity) == spec) {
                refresh((EntityRollingStock) entity, spec);
            }
        }
    }

    private static void refresh(EntityRollingStock train, TrainSpec spec) {
        train.defaultMass = spec.get(TrainParam.MASS);
        train.mass = train.defaultMass;

        if (train instanceof Locomotive) {
            // zero stands for the value from the train record
            Locomotive loco = (Locomotive) train;
            loco.setFuelConsumption(0);
            loco.setAccel(0);
            loco.setBrake(0);
            loco.setCustomSpeed(0);
        }

        if (train.bogieLoco != null && train.bogieLoco.bogieShift != spec.get(TrainParam.BOGIE)) {
            // the train makes itself a new one on its next tick
            Entity bogie = train.bogieLoco;
            train.bogieLoco = null;
            bogie.setDead();
            ReflectionHelper.setPrivateValue(EntityRollingStock.class, train, false, "hasSpawnedBogie");
        }

        // seats are laid out again when the color is not the one they were made for, riders keep theirs by name
        ReflectionHelper.setPrivateValue(EntityRollingStock.class, train, Integer.MIN_VALUE, "seatLayoutColor");
        train.getSeatLayoutForRuntime();
    }
}
