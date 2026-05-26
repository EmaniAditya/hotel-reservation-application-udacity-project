import api.AdminResource;
import model.Customer;
import model.FreeRoom;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {
    private static final AdminResource adminResource = AdminResource.getInstance();

    public static void start(Scanner scanner) {
        boolean keepRunning = true;

        while (keepRunning) {
            try {
                System.out.println("\nAdmin Menu");
                System.out.println("----------------------------------------");
                System.out.println("1. See all Customers");
                System.out.println("2. See all Rooms");
                System.out.println("3. See all Reservations");
                System.out.println("4. Add a Room");
                System.out.println("5. Back to Main Menu");
                System.out.println("----------------------------------------");
                System.out.println("Please select a number for the menu option");

                int selection = Integer.parseInt(scanner.nextLine());

                switch (selection) {
                    case 1:
                        displayAllCustomers();
                        break;
                    case 2:
                        displayAllRooms();
                        break;
                    case 3:
                        displayAllReservations();
                        break;
                    case 4:
                        addARoom(scanner);
                        break;
                    case 5:
                        keepRunning = false;
                        break;
                    default:
                        System.out.println("Please enter a number between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private static void displayAllCustomers() {
        Collection<Customer> customers = adminResource.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            customers.forEach(System.out::println);
        }
    }

    private static void displayAllRooms() {
        Collection<IRoom> rooms = adminResource.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            rooms.forEach(System.out::println);
        }
    }

    private static void displayAllReservations() {
        adminResource.displayAllReservations();
    }

    private static void addARoom(Scanner scanner) {
        System.out.println("Enter room number:");
        String roomNumber = scanner.nextLine();

        System.out.println("Enter price per night:");
        double price = 0.0;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format. Please enter a valid number.");
            return;
        }

        System.out.println("Enter room type: 1 for Single, 2 for Double");
        RoomType roomType = null;
        try {
            int typeSelection = Integer.parseInt(scanner.nextLine());
            if (typeSelection == 1) {
                roomType = RoomType.SINGLE;
            } else if (typeSelection == 2) {
                roomType = RoomType.DOUBLE;
            } else {
                System.out.println("Invalid room type selection. Room not added.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid format for room type. Please enter 1 or 2.");
            return;
        }

        IRoom room;
        try {
            if (price == 0.0) {
                room = new FreeRoom(roomNumber, roomType);
            } else {
                room = new Room(roomNumber, price, roomType);
            }
            adminResource.addRoom(Collections.singletonList(room));
            System.out.println("Room added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding room: " + e.getMessage());
        }
    }
}
