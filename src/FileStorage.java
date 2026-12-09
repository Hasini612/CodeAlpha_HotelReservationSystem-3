import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class FileStorage {
    private static final Path FILE_PATH =
            Paths.get("data", "reservations.txt");

    public static ArrayList<Reservation> loadReservations() {
        ArrayList<Reservation> reservations = new ArrayList<>();
        try {
            Files.createDirectories(FILE_PATH.getParent());
            if (!Files.exists(FILE_PATH)) {
                Files.createFile(FILE_PATH);
                return reservations;
            }

            try (BufferedReader reader = Files.newBufferedReader(FILE_PATH)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.isBlank()) {
                        Reservation reservation = Reservation.fromFileLine(line);
                        if (reservation != null) reservations.add(reservation);
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("Could not load reservation file: " + ex.getMessage());
        }
        return reservations;
    }

    public static void saveReservation(Reservation reservation) {
        try {
            Files.createDirectories(FILE_PATH.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(FILE_PATH,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write(reservation.toFileLine());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Could not save reservation: " + ex.getMessage());
        }
    }

    public static void rewriteReservations(ArrayList<Reservation> reservations) {
        try {
            Files.createDirectories(FILE_PATH.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(FILE_PATH,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                for (Reservation reservation : reservations) {
                    writer.write(reservation.toFileLine());
                    writer.newLine();
                }
            }
        } catch (IOException ex) {
            System.out.println("Could not update reservation file: " + ex.getMessage());
        }
    }
}
