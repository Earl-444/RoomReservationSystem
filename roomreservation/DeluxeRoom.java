package roomreservation;

public class DeluxeRoom extends Room {
    private final double nightlyExtra;

    public DeluxeRoom(int roomNumber, int capacity, double ratePerNight, double nightlyExtra) {
        super(roomNumber, "Deluxe", capacity, ratePerNight);
        this.nightlyExtra = nightlyExtra;
    }

    public double getNightlyExtra() {
        return nightlyExtra;
    }

    @Override
    public double computeCost(int nights) {
        return (getRatePerNight() + nightlyExtra) * nights;
    }
}
