package roomreservation;

import java.util.Scanner;

public class ReservationApp {

    static Scanner input = new Scanner(System.in);
    static Room[] rooms = new Room[] {
            new StandardRoom(101, 1, 899.99),
            new StandardRoom(102, 1, 899.99),
            new StandardRoom(103, 2, 1199.99),
            new StandardRoom(104, 2, 1199.99),
            new StandardRoom(105, 3, 1499.99),
            new DeluxeRoom(201, 1, 1199.99, 300.00),
            new DeluxeRoom(202, 2, 1499.99, 300.00),
            new DeluxeRoom(203, 2, 1499.99, 300.00),
            new DeluxeRoom(204, 2, 1499.99, 300.00)
    };

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            System.out.println("ROOM RESERVATION SYSTEM");
            System.out.println("[1] View Rooms");
            System.out.println("[2] Reserve Room");
            System.out.println("[0] Exit");
            choice = readInt("Choose an option: ");

            if (choice == 1) {
                viewRooms();
            } else if (choice == 2) {
                reserveRoom();
            } else if (choice == 0) {
                System.out.println("Thank you for using the app chu chu chu!");
            } else {
                System.out.println("Please choose 1, 2, or 0.");
            }

            System.out.println();
        }

        input.close();
    }

    static void viewRooms() {
        System.out.printf("%-10s %-12s %-9s %-15s %-10s%n",
                "Room No.", "Room Type", "Capacity", "Rate/Night", "Status");

        for (Room room : rooms) {
            room.displayInfo();
        }
    }

    static void reserveRoom() {
        Room room = null;

        while (room == null) {
            int roomNumber = readInt("Enter room number: ");
            room = findRoom(roomNumber);

            if (room == null) {
                System.out.println("The room does not exist. Please try again.");
            } else if (!room.getStatus().equals("Vacant")) {
                System.out.println("That room is already reserved. Please choose another room.");
                room = null;
            }
        }

        String guestName = "";
        while (!Room.isValidName(guestName)) {
            System.out.print("Guest name: ");
            guestName = input.nextLine().trim();

            if (!Room.isValidName(guestName)) {
                System.out.println("Name must be letters only and more than 4 characters.");
            }
        }

        int guests = readInt("Number of guests: ");
        while (guests < 1 || guests > room.getCapacity()) {
            System.out.println("Guests must be between 1 and " + room.getCapacity() + " for this room.");
            guests = readInt("Number of guests: ");
        }

        int nights = readInt("Number of nights: ");
        while (nights < 1) {
            System.out.println("Number of nights must be at least 1.");
            nights = readInt("Number of nights: ");
        }

        room.setGuestName(guestName);
        room.reserve();

        printSummary(room, guests, nights);
    }

    static Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    static void printSummary(Room room, int guests, int nights) {
        System.out.println("\nRESERVATION SUMMARY");
        System.out.println("Guest Name: " + room.getGuestName());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Number of Guests: " + guests);
        System.out.println("Number of Nights: " + nights);
        System.out.printf("Rate per Night: PHP %,.2f%n", room.getRatePerNight());
        System.out.printf("Total Cost: PHP %,.2f%n", room.computeCost(nights));
        System.out.println("Status: " + room.getStatus());
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!input.hasNextInt()) {
            System.out.println("Please enter a whole number.");
            input.next();
            System.out.print(prompt);
        }
        int number = input.nextInt();
        input.nextLine();
        return number;
    }
}