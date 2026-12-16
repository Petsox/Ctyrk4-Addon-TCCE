package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.Ctyrk4_Addon_FoxTC;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import train.common.api.EntityRollingStock;
import train.common.core.handlers.BoardingRestriction;
import train.common.core.handlers.ItemHandler;
import train.common.entity.EntityPassengerSeat;

import java.util.function.BooleanSupplier;

/**
 * Writes to the server log why a player did or did not get a seat in one of this addon's trains.
 *
 * <p>FoxTC seats the first passenger on the car itself and every further one on a seat entity it spawns for them.
 * When the server refuses either step, FoxTC gives up without a message, which on a server with plugins (Bukkit,
 * WorldGuard) looks as if the seats were missing. Every right click on a seated train is logged; when it does not
 * end in a seat, the known reasons are checked and, with an empty hand, both steps are tried once more to see which
 * one the server refuses.</p>
 *
 * <p>No log line at all for a click means the click never reached the mod: a plugin cancelled it first.</p>
 */
public final class BoardingDiagnostics {

    /** Set from the config file. */
    public static boolean enabled = false;

    private BoardingDiagnostics() {
    }

    /**
     * Runs a train's right-click handling and logs the outcome.
     *
     * @param train the clicked train
     * @param player the clicking player
     * @param interaction the train's own right-click handling
     * @return the result of the interaction
     */
    static boolean interact(EntityRollingStock train, EntityPlayer player, BooleanSupplier interaction) {
        if (!enabled || player == null || train.worldObj == null || train.worldObj.isRemote) {
            return interaction.getAsBoolean();
        }
        Entity ridingBefore = player.ridingEntity;
        boolean sneaking = player.isSneaking();
        boolean emptyHand = player.getCurrentEquippedItem() == null;
        log(player, train, String.format("right-clicked, %d of %d seats free%s%s%s", countFreeSeats(train),
                train.getSeatCount(), sneaking ? ", sneaking" : "",
                emptyHand ? "" : ", holding " + player.getCurrentEquippedItem().getDisplayName(),
                ridingBefore != null ? ", already riding " + describe(ridingBefore) : ""));

        boolean result = interaction.getAsBoolean();

        Entity ridingAfter = player.ridingEntity;
        if (ridingAfter != null && ridingAfter != ridingBefore && isOnTrain(train, ridingAfter)) {
            log(player, train, "boarded seat " + train.getSeatIndexForPassenger(player)
                    + (ridingAfter == train ? " directly on the car" : " through a passenger seat entity"));
            return result;
        }
        if (ridingBefore != null) {
            log(player, train, "was already riding, so this click did not board (result " + result + ")");
            return result;
        }
        if (sneaking) {
            log(player, train, "sneaking opens the seat picker instead of boarding (result " + result + ")");
            return result;
        }
        log(player, train, "did NOT board (result " + result + "): " + findReason(train, player, emptyHand));
        return result;
    }

    private static String findReason(EntityRollingStock train, EntityPlayer player, boolean emptyHand) {
        if (train.getSeatCount() == 0) {
            return "the train has no seats";
        }
        int freeSeat = firstFreeSeat(train);
        if (freeSeat < 0) {
            return "all " + train.getSeatCount() + " seats are taken";
        }
        String name = player.getCommandSenderName();
        if (train.getTrainLockedFromPacket() && !train.canSeatPassengerBoardWhileLocked()
                && !name.equalsIgnoreCase(train.getTransportOwner()) && !train.isPlayerTrusted(name)) {
            return "the train is locked by " + train.getTransportOwner() + " and " + name + " is not trusted";
        }
        BoardingRestriction restriction = ItemHandler.findBoardingRestriction(player.inventory);
        if (restriction != null) {
            return "carrying a container FoxTC does not allow on board: " + restriction.stack.getDisplayName();
        }
        if (!emptyHand) {
            return "the held item may have been used on the train instead; click with an empty hand to test boarding";
        }
        return probe(train, player, freeSeat);
    }

    /**
     * Repeats the two steps FoxTC takes to seat someone, then undoes them: mounting the car itself (only possible
     * while nobody rides it) and spawning and mounting a seat entity.
     */
    private static String probe(EntityRollingStock train, EntityPlayer player, int seatIndex) {
        double x = player.posX;
        double y = player.posY;
        double z = player.posZ;
        StringBuilder report = new StringBuilder("checked the seating steps:");
        try {
            if (train.riddenByEntity == null) {
                player.mountEntity(train);
                boolean mounted = player.ridingEntity == train;
                report.append(" riding the car directly ").append(mounted ? "works" : "is REFUSED by the server");
                if (mounted) {
                    player.mountEntity(null);
                }
                report.append(";");
            } else {
                report.append(" the car is already ridden by ").append(describe(train.riddenByEntity)).append(";");
            }

            EntityPassengerSeat seat = new EntityPassengerSeat(train, seatIndex);
            train.updatePassengerSeatPosition(seat);
            if (!train.worldObj.spawnEntityInWorld(seat)) {
                seat.setDead();
                report.append(" spawning a passenger seat entity is REFUSED by the server");
            } else {
                player.mountEntity(seat);
                boolean mounted = player.ridingEntity == seat;
                if (mounted) {
                    player.mountEntity(null);
                }
                seat.setDead();
                report.append(" spawning a passenger seat entity works, riding it ")
                        .append(mounted ? "works" : "is REFUSED by the server");
            }
        } catch (RuntimeException failure) {
            report.append(" the check failed with ").append(failure);
            Ctyrk4_Addon_FoxTC.log.warn("[Seats] Boarding check failed", failure);
        } finally {
            if (player.ridingEntity == null && player instanceof EntityPlayerMP) {
                ((EntityPlayerMP) player).setPositionAndUpdate(x, y, z);
            }
        }
        return report.toString();
    }

    private static int countFreeSeats(EntityRollingStock train) {
        int free = 0;
        for (int seat = 0; seat < train.getSeatCount(); seat++) {
            if (train.isSeatAvailable(seat)) {
                free++;
            }
        }
        return free;
    }

    private static int firstFreeSeat(EntityRollingStock train) {
        for (int seat = 0; seat < train.getSeatCount(); seat++) {
            if (train.isSeatAvailable(seat)) {
                return seat;
            }
        }
        return -1;
    }

    private static boolean isOnTrain(EntityRollingStock train, Entity vehicle) {
        return vehicle == train
                || vehicle instanceof EntityPassengerSeat && ((EntityPassengerSeat) vehicle).getParentRollingStock() == train;
    }

    private static String describe(Entity entity) {
        return entity.getClass().getSimpleName() + " #" + entity.getEntityId();
    }

    private static void log(EntityPlayer player, EntityRollingStock train, String message) {
        Ctyrk4_Addon_FoxTC.log.info(String.format("[Seats] %s at %s #%d (%d, %d, %d): %s", player.getCommandSenderName(),
                train.getClass().getSimpleName(), train.getEntityId(), (int) Math.floor(train.posX),
                (int) Math.floor(train.posY), (int) Math.floor(train.posZ), message));
    }
}
