package roomreservation;

public class StandardRoom extends Room {
    public StandardRoom(int roomNumber, int capacity, double ratePerNight) {
        super(roomNumber, "Standard", capacity, ratePerNight);
    }

    @Override
    public double computeCost(int nights) {
        return getRatePerNight() * nights;
    }

}