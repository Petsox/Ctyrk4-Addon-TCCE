package cz.ctyrkaten.train.common.core;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class Ctyrk4CreativeTabTraincraftTrains extends CreativeTabs {

    public Ctyrk4CreativeTabTraincraftTrains(String label) {
        super(label);
    }

    /** The label is shown as it is, without a lang key. */
    @Override
    public String getTranslatedTabLabel() {
        return getTabLabel();
    }

    @Override
    public Item getTabIconItem() {
        for (Ctyrk4EnumTrains train : Ctyrk4EnumTrains.values()) {
            if (train.name().equals("PROPAGANDA_CZECH")) return train.getSpec().getItem();
        }
        // builds with a single train do not have it
        return Ctyrk4EnumTrains.values()[0].getSpec().getItem();
    }
}
