package cz.ctyrkaten.train.common.library;

import cpw.mods.fml.common.registry.GameRegistry;
import cz.ctyrkaten.train.common.Ctyrk4_Addon_FoxTC;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import net.minecraft.item.Item;
import train.common.Traincraft;

/** Hands the contents of the enums over to Forge and Traincraft. */
public final class Ctyrk4Registry {

    private Ctyrk4Registry() {
    }

    public static void registerTrains() {
        for (Ctyrk4EnumTrains train : Ctyrk4EnumTrains.values()) {
            TrainSpec spec = train.getSpec();

            Item item = new Ctyrk4ItemRollingStock(spec.getIconName(), Ctyrk4_Addon_FoxTC.tcAddonTab);
            item.setUnlocalizedName(Ctyrk4AddonInfo.modID + ":" + spec.getItemName());
            GameRegistry.registerItem(item, spec.getItemName());
            spec.setItem(item);

            // registers the entity as well
            Traincraft.traincraftRegistry.RegisterRollingStockEntity(item, new Ctyrk4TrainRecord(spec), Ctyrk4_Addon_FoxTC.instance);
        }
    }
}
