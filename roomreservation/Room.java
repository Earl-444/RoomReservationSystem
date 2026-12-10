package roomreservation;

public abstract class Room implements Reservable {
    private final int roomNumber;
    private final String roomType;
    private final int capacity;
    private final double ratePerNight;
    private String status;
    private String guestName;

    protected Room(int roomNumber, String roomType, int capacity, double ratePerNight) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = "Vacant";
        this.guestName = "";

    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRatePerNight() {
        return ratePerNight;
    }

    public String getStatus() {
        return status;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName == null ? "" : guestName.trim();
    }

    public static boolean isValidName(String name) {
        if (name == null || name.length() <= 4) {
            return false;
        }

        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    public abstract double computeCost(int nights);

    @Override
    public void reserve() {
        if ("Vacant".equals(status)) {
            status = "Reserved";
        }
    }

    @Override
    public void checkOut() {
        status = "Vacant";
        guestName = "";
    }

    public void displayInfo() {
        System.out.printf("%-10d %-12s %-9d PHP %-10.2f %-10s%n", roomNumber, roomType, capacity, ratePerNight, status);
    }

}