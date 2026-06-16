

import java.util.Stack;

public class BookingHistory {

    private Stack<Booking> bookingStack;

    public BookingHistory() {
        bookingStack = new Stack<>();
    }

    public void pushBooking(Booking booking) {
        bookingStack.push(booking);
    }

    public Booking undoLastBooking() {
        if (bookingStack.isEmpty()) { System.out.println("Nothing to undo."); return null; }
        Booking cancelled = bookingStack.pop();
        System.out.println("\n─── Undo Successful ───");
        System.out.println("Cancelled: " + cancelled.getBookingId()
                + " | " + cancelled.getUserName()
                + " | " + cancelled.getEventName());
        return cancelled;
    }

    public Booking peekLastBooking() {
        if (bookingStack.isEmpty()) { System.out.println("No bookings in history."); return null; }
        return bookingStack.peek();
    }

    public boolean isEmpty() { return bookingStack.isEmpty(); }
    public int size()        { return bookingStack.size(); }

    public void displayHistory() {
        if (bookingStack.isEmpty()) { System.out.println("No booking history."); return; }
        Stack<Booking> temp = new Stack<>();
        temp.addAll(bookingStack);
        System.out.println("\n====== BOOKING HISTORY (Most Recent First) ======");
        int num = temp.size();
        while (!temp.isEmpty()) {
            Booking b = temp.pop();
            System.out.printf("  %d. [%s] %s → %s | Seat: %s%n",
                    num--, b.getBookingId(), b.getUserName(),
                    b.getEventName(), b.getSeatNumber());
        }
        System.out.println("=================================================\n");
    }
}
