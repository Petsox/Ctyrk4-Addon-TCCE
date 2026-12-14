package cz.ctyrkaten.train.common.library;

import net.minecraft.creativetab.CreativeTabs;
import train.common.items.ItemAbstractRollingStock;

public class Ctyrk4ItemRollingStock extends ItemAbstractRollingStock {

    public Ctyrk4ItemRollingStock(String iconName, CreativeTabs tab) {
        super(iconName);
        setCreativeTab(tab);
    }

    @Override
    public String GetContentPackName() {
        return "Ctyrk4 Pack";
    }

    @Override
    public String GetTexturePath() {
        return Ctyrk4AddonInfo.modID + ":trains/" + iconName;
    }
}
