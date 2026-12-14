package cz.ctyrkaten.train.common.library;

import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cz.ctyrkaten.train.common.Ctyrk4_Addon_TCCE;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import net.minecraft.item.Item;
import train.common.Traincraft;
import train.common.api.TrainSoundRecord;
import train.common.items.ItemRollingStock;

/** Hands the contents of the enums over to Forge and Traincraft. */
public final class Ctyrk4Registry {

    private Ctyrk4Registry() {
    }

    public static void registerTrains() {
        for (Ctyrk4EnumTrains train : Ctyrk4EnumTrains.values()) {
            TrainSpec spec = train.getSpec();

            Item item = new ItemRollingStock(Ctyrk4AddonInfo.modID + ":trains/" + spec.getIconName(), Ctyrk4_Addon_TCCE.tcAddonTab);
            item.setUnlocalizedName(Ctyrk4AddonInfo.modID + ":" + spec.getItemName());
            GameRegistry.registerItem(item, spec.getItemName());
            spec.setItem(item);

            EntityRegistry.registerModEntity(spec.getEntityClass(), spec.getInternalName(), train.ordinal() + 1,
                    Ctyrk4_Addon_TCCE.instance, 512, 1, true);
            Traincraft.instance.traincraftRegistry.registerTrainRecord(new Ctyrk4TrainRecord(spec));
        }
    }

    public static void registerSounds() {
        for (TrainSoundRecord sound : Ctyrk4EnumSounds.values()) {
            Traincraft.instance.traincraftRegistry.registerTrainSoundRecord(sound);
        }
    }
}
