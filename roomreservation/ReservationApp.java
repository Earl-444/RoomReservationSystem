package roomreservation;

import java.util.Scanner;

public class ReservationApp {

    private static final Scanner input = new Scanner(System.in);
    private static final Room[] rooms = loadRooms();

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    reserveRoom();
                    break;
                case 0:

                    System.out.println("Thank you  for using the app chu chu chu.");

                    input.close();
                    break;

                default:
                    System.out.println("Please choose 1, 2,or 0.");
            }

            if (choice == 0) {
                break;
            }

            System.out.println();

        }
    }

    private static Room[] loadRooms() {
        return new Room[] {
                new StandardRoom(101, 1, 899.99),
                new StandardRoom(102, 1, 899.99),
                new StandardRoom(103, 2, 1199.99),
                new StandardRoom(104, 2, 1199.99),
                new StandardRoom(105, 3, 1499.99)
        };
    }

    public static displayMenu() {

        System.out.println("ROOM RESERVATION SYSTEM");
        System.out.println("[1] View Rooms");
        System.out.println("[2] Reserve Room");
        System.out.println("[0] Exit");
    }

    private static void viewRooms() {
        System.out.println("%-10s %-12s %-9s %-15s %-10n", "Room No.", "Room Type", "Capacity", "Rate/Night", "Status");
        for (Room room : rooms) {
            room.displayInfo();

        }

    }

    private static reserveRoom() {
        int roomNumber = readInt("Enter Room number: ");
        Room room = findRoom(roomNumber);
        if (room == null) {
            System.out.println("The room does not exist.");
            return;
        }
        if (!"Vacant".equals(room.getStatus())) {
            System.out.println("That room is already reserved.");
            return;
        }

        String guestName;
        do {
            System.out.println("Guest Name: ");
            guestName = input.nextLine().trim();
            if(guestName.isEmpty())
                System.out.println("Guest name cannot be blank.");
        } while (guestName.isEmpty());

        int guests = readInt("Number of Guest: ");
        if (guests < 1 || guests > room.getCapacity()) {
            System.out.println("Guests must be 1 and %d for this room. %n", room.getCapacity());
            return;
        }   

        int nights = readInt("Number of Nights: ");
    if(nights < 1) {
        System.out.println("Number of Nights must be atleast 1.");
        return;
    }

    room.setGuestName(guestName);
    Reservable reservable = room;
    reservable.reserve();
    printSummary(room,guests,nights);
    }

    private static Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber)
                return room;
        }
        return null;
    }

    private static void printSummary(Room room, int guests, int nights) {
        System.out.println("\nRESERVATION SUMMARY");
        System.out.println("Guest Name: " + room.getGuesName());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Number of GUests: " + guests);
        System.out.println("Rate per Night: PHP %,.2f%n", room.getRatePerNight());
        System.out.println("Total Cost: PHP %,.2f%n", room.computeCost(nights));
        System.out.println("Status: " + room.getStatus());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

}