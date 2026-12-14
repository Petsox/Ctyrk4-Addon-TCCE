package cz.ctyrkaten.train.common.spec;

import cz.ctyrkaten.train.common.library.Ctyrk4AddonInfo;
import net.minecraft.item.Item;
import net.minecraft.util.StatCollector;
import train.common.api.AbstractTrains;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cz.ctyrkaten.train.common.spec.TrainParam.*;

/** Everything there is to say about one train apart from its looks and sounds. Values left out are zero. */
public final class TrainSpec extends ParamSet<TrainParam> {

    private final String trainType;
    private final String trainId;
    private final String internalName;
    private final Class<? extends AbstractTrains> entityClass;
    private String itemName;
    private String iconName;
    private List<String> liveries = Collections.emptyList();
    private String tooltip;
    private final SeatPlan seatPlan = new SeatPlan(this);
    private Item item;

    private TrainSpec(String trainType, String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        super(TrainParam.class);
        this.trainType = trainType;
        this.trainId = trainId;
        this.internalName = internalName;
        this.entityClass = entityClass;
    }

    /*
     * internalName is what worlds store the entity under. It must be unique, and changing it deletes every
     * placed train of that type from existing saves.
     */

    public static TrainSpec diesel(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("diesel", trainId, internalName, entityClass);
    }

    public static TrainSpec electric(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("electric", trainId, internalName, entityClass);
    }

    public static TrainSpec steam(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("steam", trainId, internalName, entityClass);
    }

    public static TrainSpec tender(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("tender", trainId, internalName, entityClass);
    }

    public static TrainSpec passenger(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("passenger", trainId, internalName, entityClass).railcar();
    }

    public static TrainSpec freight(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("freight", trainId, internalName, entityClass);
    }

    public static TrainSpec tank(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("tank", trainId, internalName, entityClass);
    }

    public static TrainSpec work(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("work", trainId, internalName, entityClass);
    }

    public static TrainSpec decorative(String trainId, String internalName, Class<? extends AbstractTrains> entityClass) {
        return new TrainSpec("decorative", trainId, internalName, entityClass);
    }

    /**
     * @param itemName registry and lang key name, worlds store items under it so it must not change
     * @param iconName file in textures/items/trains
     */
    public TrainSpec item(String itemName, String iconName) {
        this.itemName = itemName;
        this.iconName = iconName;
        return this;
    }

    /** Texture variants, the first one is the default. */
    public TrainSpec liveries(String... liveries) {
        this.liveries = Collections.unmodifiableList(Arrays.asList(liveries));
        return this;
    }

    /** Replaces the pack name in the item tooltip. */
    public TrainSpec tooltip(String tooltip) {
        this.tooltip = tooltip;
        return this;
    }

    /** Horsepower, decides how much the locomotive slows down under load. */
    public TrainSpec power(int horsepower) {
        return with(POWER, horsepower);
    }

    /** In km/h. */
    public TrainSpec maxSpeed(int kmh) {
        return with(MAX_SPEED, kmh);
    }

    /** In tens of tons, 0.1 is one ton. */
    public TrainSpec mass(double tensOfTons) {
        return with(MASS, tensOfTons);
    }

    /** Usually around 0.45 to 0.9. */
    public TrainSpec accel(double rate) {
        return with(ACCEL, rate);
    }

    /** Speed multiplier while braking, usually around 0.96. Lower brakes harder. */
    public TrainSpec brake(double rate) {
        return with(BRAKE, rate);
    }

    /** One unit is burnt every this many ticks. */
    public TrainSpec fuelUse(int ticks) {
        return with(FUEL_USE, ticks);
    }

    /** One unit is boiled every this many ticks. */
    public TrainSpec waterUse(int ticks) {
        return with(WATER_USE, ticks);
    }

    public TrainSpec heating(int time) {
        return with(HEATING, time);
    }

    /** In millibuckets. */
    public TrainSpec tank(int capacity) {
        return with(TANK, capacity);
    }

    /** Inventory slots, a multiple of nine. */
    public TrainSpec cargo(int slots) {
        return with(CARGO, slots);
    }

    /** Offset of the second bogie in blocks, negative is behind. Zero means the vehicle has none. */
    public TrainSpec bogie(double offset) {
        return with(BOGIE, offset);
    }

    /** Half of the distance kept to a coupled vehicle, in blocks. */
    public TrainSpec coupling(double distance) {
        return with(COUPLING, distance);
    }

    /** Where the rider sits, in blocks from the entity's position. */
    public TrainSpec rider(double forward, double up) {
        return with(RIDER_FORWARD, forward).with(RIDER_UP, up);
    }

    /**
     * Passenger seats, each one {@link #at} a position relative to the entity. The driver sits at {@link #rider} and
     * does not count. Passenger cars have rows of seats when this is left out.
     */
    public TrainSpec seats(double[]... seats) {
        seatPlan.define(seats);
        return this;
    }

    /** For locomotives that carry passengers, gives them rows of seats like a passenger car has. */
    public TrainSpec railcar() {
        seatPlan.fillWithRows();
        return this;
    }

    /** A point in blocks: forward, up, left. */
    public static double[] at(double forward, double up, double left) {
        return new double[]{forward, up, left};
    }

    /** For a driver who does not sit in the middle of the cab. */
    public TrainSpec rider(double forward, double up, double left) {
        return rider(forward, up).with(RIDER_LEFT, left);
    }

    private TrainSpec with(TrainParam param, double value) {
        define(param, value);
        return this;
    }

    public String getTrainType() {
        return trainType;
    }

    public String getTrainId() {
        return trainId;
    }

    public String getInternalName() {
        return internalName;
    }

    public Class<? extends AbstractTrains> getEntityClass() {
        return entityClass;
    }

    public String getItemName() {
        return itemName;
    }

    public String getIconName() {
        return iconName;
    }

    public List<String> getLiveries() {
        return liveries;
    }

    /** Null for the usual pack name. */
    public String getTooltip() {
        return tooltip;
    }

    public SeatPlan getSeatPlan() {
        return seatPlan;
    }

    @Override
    public Map<String, String> changedCalls() {
        Map<String, String> calls = super.changedCalls();
        if (seatPlan.isChanged()) calls.put("seats", seatPlan.toSource());
        return calls;
    }

    @Override
    public void markSaved() {
        super.markSaved();
        seatPlan.markSaved();
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    /** Name from the lang file, the same one the item has. */
    public String getDisplayName() {
        return StatCollector.translateToLocal("item." + Ctyrk4AddonInfo.modID + ":" + itemName + ".name");
    }
}
