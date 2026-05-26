import api.HotelResource;
import model.IRoom;
import model.Reservation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {
    private static final HotelResource hotelResource = HotelResource.getInstance();
    private static final String DATE_FORMAT = "dd/MM/yyyy";

    public static void start(Scanner scanner) {
        boolean keepRunning = true;

        while (keepRunning) {
            try {
                System.out.println("\nWelcome to the Hotel Reservation Application");
                System.out.println("----------------------------------------");
                System.out.println("1. Find and reserve a room");
                System.out.println("2. See my reservations");
                System.out.println("3. Create an account");
                System.out.println("4. Admin");
                System.out.println("5. Exit");
                System.out.println("----------------------------------------");
                System.out.println("Please select a number for the menu option");

                int selection = Integer.parseInt(scanner.nextLine());

                switch (selection) {
                    case 1:
                        findAndReserveRoom(scanner);
                        break;
                    case 2:
                        seeMyReservations(scanner);
                        break;
                    case 3:
                        createAccount(scanner);
                        break;
                    case 4:
                        AdminMenu.start(scanner);
                        break;
                    case 5:
                        System.out.println("Exiting... Goodbye!");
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

    private static void findAndReserveRoom(Scanner scanner) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);
        dateFormat.setLenient(false);

        System.out.println("Enter CheckIn Date dd/MM/yyyy example 01/02/2026");
        Date checkIn;
        try {
            checkIn = dateFormat.parse(scanner.nextLine());
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy.");
            return;
        }

        System.out.println("Enter CheckOut Date dd/MM/yyyy example 21/02/2026");
        Date checkOut;
        try {
            checkOut = dateFormat.parse(scanner.nextLine());
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy.");
            return;
        }

        if (checkOut.before(checkIn) || checkOut.equals(checkIn)) {
            System.out.println("CheckOut date must be after CheckIn date.");
            return;
        }

        Collection<IRoom> availableRooms = hotelResource.findARoom(checkIn, checkOut);

        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available for the requested dates.");
            System.out.println("Searching for alternative dates (7 days later)...");
            
            Date newCheckIn = hotelResource.addDaysToDate(checkIn, 7);
            Date newCheckOut = hotelResource.addDaysToDate(checkOut, 7);
            
            availableRooms = hotelResource.findAlternativeRooms(checkIn, checkOut);
            
            if (availableRooms.isEmpty()) {
                System.out.println("No alternative rooms found either.");
                return;
            } else {
                System.out.println("Found rooms for alternative dates: " + dateFormat.format(newCheckIn) + " to " + dateFormat.format(newCheckOut));
                checkIn = newCheckIn;
                checkOut = newCheckOut;
            }
        }

        System.out.println("Available Rooms:");
        for (IRoom room : availableRooms) {
            System.out.println(room);
        }

        System.out.println("Would you like to book a room? y/n");
        String bookRoom = scanner.nextLine();
        if ("y".equalsIgnoreCase(bookRoom)) {
            System.out.println("Do you have an account with us? y/n");
            String hasAccount = scanner.nextLine();

            if ("y".equalsIgnoreCase(hasAccount)) {
                System.out.println("Enter Email format: name@domain.com");
                String email = scanner.nextLine();
                if (hotelResource.getCustomer(email) == null) {
                    System.out.println("Customer not found. You may need to create a new account.");
                    return;
                }

                System.out.println("What room number would you like to reserve?");
                String roomNumber = scanner.nextLine();

                IRoom roomToBook = hotelResource.getRoom(roomNumber);
                if (roomToBook == null || !availableRooms.contains(roomToBook)) {
                    System.out.println("Room number not available.");
                    return;
                }

                Reservation reservation = hotelResource.bookARoom(email, roomToBook, checkIn, checkOut);
                System.out.println("Reservation created successfully!");
                System.out.println(reservation);
            } else {
                System.out.println("Please create an account first.");
            }
        }
    }

    private static void seeMyReservations(Scanner scanner) {
        System.out.println("Enter Email format: name@domain.com");
        String email = scanner.nextLine();
        
        Collection<Reservation> reservations = hotelResource.getCustomersReservations(email);
        if (reservations.isEmpty()) {
            System.out.println("No reservations found for this email.");
        } else {
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }

    private static void createAccount(Scanner scanner) {
        System.out.println("Enter Email format: name@domain.com");
        String email = scanner.nextLine();

        System.out.println("First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Last Name:");
        String lastName = scanner.nextLine();

        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to create account: " + e.getMessage());
        }
    }
}
