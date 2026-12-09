import java.util.ArrayList;

public class Hotel {
    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<Reservation> reservations;

    public Hotel() {
        // Sample room inventory and prices (in Indian rupees).
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(103, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
        reservations = FileStorage.loadReservations();
    }

    public void showAllRooms() {
        System.out.println("\nROOM LIST");
        for (Room room : rooms) room.display();
    }

    public void showAvailableRooms(String category) {
        boolean found = false;
        System.out.println("\nAVAILABLE " + category.toUpperCase() + " ROOMS");
        for (Room room : rooms) {
            if (room.getCategory().equalsIgnoreCase(category)
                    && isRoomAvailable(room.getRoomNumber())) {
                room.display();
                found = true;
            }
        }
        if (!found) System.out.println("No available rooms in this category.");
    }

    public Room findAvailableRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && isRoomAvailable(roomNumber)) {
                return room;
            }
        }
        return null;
    }

    private boolean isRoomAvailable(int roomNumber) {
        for (Reservation reservation : reservations) {
            if (reservation.getRoomNumber() == roomNumber
                    && reservation.getStatus().equalsIgnoreCase("CONFIRMED")) {
                return false;
            }
        }
        return true;
    }

    public Reservation bookRoom(String name, String phone, int roomNumber, int nights) {
        Room room = findAvailableRoom(roomNumber);
        if (room == null || nights <= 0) return null;

        double total = room.getPricePerNight() * nights;
        String id = "CA" + (System.currentTimeMillis() % 1_000_000);
        Reservation reservation = new Reservation(id, name, phone, roomNumber,
                room.getCategory(), nights, total, "CONFIRMED");
        reservations.add(reservation);
        FileStorage.saveReservation(reservation);
        return reservation;
    }

    public Reservation findReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equalsIgnoreCase(reservationId)) {
                return reservation;
            }
        }
        return null;
    }

    public boolean cancelReservation(String reservationId) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null || !reservation.getStatus().equals("CONFIRMED")) {
            return false;
        }
        reservation.setStatus("CANCELLED");
        FileStorage.rewriteReservations(reservations);
        return true;
    }

    public void showAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations have been made yet.");
            return;
        }
        for (Reservation reservation : reservations) reservation.display();
    }
}
