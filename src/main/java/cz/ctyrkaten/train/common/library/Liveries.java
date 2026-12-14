package cz.ctyrkaten.train.common.library;

import cz.ctyrkaten.train.common.spec.TrainSpec;
import train.common.api.AbstractTrains;

import java.util.List;

/**
 * FoxTC knows skins by number. Trains of this pack use the position in {@link TrainSpec#getLiveries()} as the number,
 * this finds the way back to the names.
 */
public final class Liveries {

    private Liveries() {
    }

    /** Gives FoxTC the names, its paintbrush shows them. */
    public static void describe(AbstractTrains train) {
        for (String livery : Ctyrk4EnumTrains.specOf(train).getLiveries()) {
            train.InsertTexture(livery.replace('_', ' '));
        }
    }

    /** Empty for trains with a single texture. */
    public static String nameOf(AbstractTrains train) {
        return nameOf(Ctyrk4EnumTrains.specOf(train), train.getColor());
    }

    public static String nameOf(TrainSpec spec, int number) {
        List<String> liveries = spec.getLiveries();
        if (liveries.isEmpty()) return "";
        return liveries.get(number >= 0 && number < liveries.size() ? number : 0);
    }

    /** Number Traincraft has for the color the livery is named after, -1 when it is not a color. */
    public static int colorOf(AbstractTrains train) {
        return AbstractTrains.getColorFromString(nameOf(train));
    }
}
