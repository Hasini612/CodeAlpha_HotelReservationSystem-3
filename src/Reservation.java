public class Reservation {
    private final String reservationId;
    private final String guestName;
    private final String phone;
    private final int roomNumber;
    private final String category;
    private final int nights;
    private final double totalAmount;
    private String status;

    public Reservation(String reservationId, String guestName, String phone,
                       int roomNumber, String category, int nights,
                       double totalAmount, String status) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.phone = phone;
        this.roomNumber = roomNumber;
        this.category = category;
        this.nights = nights;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public String getPhone() { return phone; }
    public int getRoomNumber() { return roomNumber; }
    public String getCategory() { return category; }
    public int getNights() { return nights; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void display() {
        System.out.println("----------------------------------------");
        System.out.println("Reservation ID : " + reservationId);
        System.out.println("Guest name     : " + guestName);
        System.out.println("Phone          : " + phone);
        System.out.println("Room           : " + roomNumber + " (" + category + ")");
        System.out.println("Nights         : " + nights);
        System.out.printf("Total amount   : Rs. %.2f%n", totalAmount);
        System.out.println("Status         : " + status);
        System.out.println("----------------------------------------");
    }

    public String toFileLine() {
        return String.join("|", reservationId, clean(guestName), clean(phone),
                String.valueOf(roomNumber), clean(category), String.valueOf(nights),
                String.valueOf(totalAmount), status);
    }

    private String clean(String value) {
        return value.replace("|", " ").replace("\n", " ").replace("\r", " ");
    }

    public static Reservation fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length != 8) return null;
        try {
            return new Reservation(p[0], p[1], p[2], Integer.parseInt(p[3]),
                    p[4], Integer.parseInt(p[5]), Double.parseDouble(p[6]), p[7]);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
