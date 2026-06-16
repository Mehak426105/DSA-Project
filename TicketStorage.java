

import java.util.HashMap;
import java.util.Map;

public class TicketStorage {

    private HashMap<String, Booking> ticketMap;
    private int bookingCounter;

    public TicketStorage() {
        ticketMap = new HashMap<>();
        bookingCounter = 1000;
    }

    public String generateBookingId() {
        bookingCounter++;
        return "BK" + bookingCounter;
    }

    public void saveBooking(Booking booking) {
        ticketMap.put(booking.getBookingId(), booking);
        System.out.println("\nTicket confirmed!");
        System.out.println("---------------------------");
        System.out.println(booking);
        System.out.println("---------------------------\n");
    }

    public Booking getBooking(String bookingId) {
        Booking b = ticketMap.get(bookingId);
        if (b == null) System.out.println("No booking found with ID: " + bookingId);
        return b;
    }

    public boolean removeBooking(String bookingId) {
        if (ticketMap.containsKey(bookingId)) { ticketMap.remove(bookingId); return true; }
        System.out.println("Booking ID not found: " + bookingId);
        return false;
    }

    public void displayAllBookings() {
        if (ticketMap.isEmpty()) { System.out.println("No confirmed bookings yet."); return; }
        System.out.println("\n========== CONFIRMED BOOKINGS ==========");
        for (Map.Entry<String, Booking> entry : ticketMap.entrySet()) {
            System.out.println(entry.getValue());
            System.out.println("----------------------------------------");
        }
    }

    public int getTotalBookings()            { return ticketMap.size(); }
    public boolean hasBooking(String id)     { return ticketMap.containsKey(id); }
}