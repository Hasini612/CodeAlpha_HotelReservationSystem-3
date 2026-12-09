import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        System.out.println("======================================");
        System.out.println("       WELCOME TO CODEALPHA HOTEL");
        System.out.println("          RESERVATION SYSTEM");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            System.out.println("\n1. View all rooms");
            System.out.println("2. Search available rooms by category");
            System.out.println("3. Book a room");
            System.out.println("4. View reservation");
            System.out.println("5. View all reservations");
            System.out.println("6. Cancel reservation");
            System.out.println("0. Exit");
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> hotel.showAllRooms();
                case 2 -> searchRooms(hotel);
                case 3 -> bookRoom(hotel);
                case 4 -> viewReservation(hotel);
                case 5 -> hotel.showAllReservations();
                case 6 -> cancelReservation(hotel);
                case 0 -> {
                    running = false;
                    System.out.println("Thank you for using CodeAlpha Hotel!");
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void searchRooms(Hotel hotel) {
        String category = readCategory();
        hotel.showAvailableRooms(category);
    }

    private static void bookRoom(Hotel hotel) {
        System.out.println("\n--- ROOM BOOKING ---");
        String category = readCategory();
        hotel.showAvailableRooms(category);

        int roomNumber = readInt("Enter the room number you want to book: ");
        Room room = hotel.findAvailableRoom(roomNumber);
        if (room == null || !room.getCategory().equalsIgnoreCase(category)) {
            System.out.println("That room is not available in the selected category.");
            return;
        }

        System.out.print("Enter guest name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();
        int nights = readInt("Enter number of nights: ");

        if (name.isEmpty() || phone.isEmpty() || nights <= 0) {
            System.out.println("Please enter valid guest details and number of nights.");
            return;
        }

        double amount = room.getPricePerNight() * nights;
        System.out.printf("Total amount: Rs. %.2f%n", amount);
        System.out.print("Proceed with simulated payment? (yes/no): ");
        String payment = scanner.nextLine().trim();

        if (!payment.equalsIgnoreCase("yes")) {
            System.out.println("Payment not completed. Booking was not created.");
            return;
        }

        System.out.println("Processing simulated payment...");
        Reservation reservation = hotel.bookRoom(name, phone, roomNumber, nights);
        if (reservation == null) {
            System.out.println("Booking failed. Please check room availability.");
        } else {
            System.out.println("Payment successful (simulation). Booking confirmed!");
            reservation.display();
        }
    }

    private static void viewReservation(Hotel hotel) {
        System.out.print("Enter reservation ID: ");
        String id = scanner.nextLine().trim();
        Reservation reservation = hotel.findReservation(id);
        if (reservation == null) System.out.println("Reservation not found.");
        else reservation.display();
    }

    private static void cancelReservation(Hotel hotel) {
        System.out.print("Enter reservation ID to cancel: ");
        String id = scanner.nextLine().trim();
        if (hotel.cancelReservation(id)) {
            System.out.println("Reservation cancelled successfully.");
        } else {
            System.out.println("Reservation not found or already cancelled.");
        }
    }

    private static String readCategory() {
        while (true) {
            System.out.println("Room categories: Standard, Deluxe, Suite");
            System.out.print("Enter category: ");
            String category = scanner.nextLine().trim();
            if (category.equalsIgnoreCase("Standard")
                    || category.equalsIgnoreCase("Deluxe")
                    || category.equalsIgnoreCase("Suite")) {
                return category;
            }
            System.out.println("Invalid category. Please choose Standard, Deluxe, or Suite.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
