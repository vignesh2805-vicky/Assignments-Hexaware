
import java.util.HashSet;

class Booking {
    String bookingId;
    String patientId;
    String slot;

    Booking(String bookingId, String patientId, String slot) {
        this.bookingId = bookingId;
        this.patientId = patientId;
        this.slot = slot;
    }
}

public class Main {
    public static void main(String[] args) {

        Booking[] bookings = {
            new Booking("B101", "P101", "09:00-09:30"),
            new Booking("B102", "P102", "09:00-09:30"),
            new Booking("B103", "P101", "09:00-09:30"),
            new Booking("B104", "P101", "10:00-10:30")
        };

        HashSet<String> bookingSet = new HashSet<>();

        for (Booking booking : bookings) {

            String key = booking.patientId + "|" + booking.slot;

            if (bookingSet.add(key)) {
                System.out.println(
                    booking.bookingId + " - Booking accepted"
                );
            } else {
                System.out.println(
                    booking.bookingId + " - Duplicate booking detected"
                );
            }
        }
    }
}

