

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    static EventManager eventManager = new EventManager();
    static BookingQueue bookingQueue = new BookingQueue();
    static TicketStorage ticketStorage = new TicketStorage();
    static VIPQueue vipQueue = new VIPQueue();
    static BookingHistory bookingHistory = new BookingHistory();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("  Smart Online Ticket Booking System         ");
        System.out.println("   Student: Mehak Ijaz | L1F24BSSE0414        ");


        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> viewAllEvents();
                case 2 -> viewAvailableEvents();
                case 3 -> addNormalRequest();
                case 4 -> processNextNormal();
                case 5 -> processAllNormal();
                case 6 -> viewNormalQueue();
                case 7 -> addVIPRequest();
                case 8 -> processNextVIP();
                case 9 -> processAllVIP();
                case 10 -> viewVIPQueue();
                case 11 -> searchBooking();
                case 12 -> viewAllBookings();
                case 13 -> undoLastBooking();
                case 14 -> viewBookingHistory();
                case 15 -> showSummary();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }

    static void displayMenu() {
        System.out.println("\nMAIN MENU ");
        System.out.println(" 1.  View All Events          ");
        System.out.println("  2.  Events with Seats        ");
        System.out.println("  3.  Add Normal Request       ");
        System.out.println("  4.  Process Next (Normal)    ");
        System.out.println("  5.  Process All (Normal)     ");
        System.out.println("  6.  View Normal Queue        ");
        System.out.println("  7.  Add VIP Request          ");
        System.out.println("  8.  Process Next (VIP)       ");
        System.out.println("  9.  Process All (VIP)        ");
        System.out.println("  10. View VIP Queue          ");
        System.out.println("  11. Search Booking by ID     ");
        System.out.println("  12. View All Bookings        ");
        System.out.println("  13. Undo Last Booking        ");
        System.out.println("  14. View Booking History     ");
        System.out.println("  15. System Summary           ");
        System.out.println("  0.  Exit                     ");
    }

    static void viewAllEvents() {
        eventManager.displayAllEvents();
    }

    static void viewAvailableEvents() {
        eventManager.displayAvailableEvents();
    }

    static void viewNormalQueue() {
        bookingQueue.displayQueue();
    }

    static void viewVIPQueue() {
        vipQueue.displayQueue();
    }

    static void viewBookingHistory() {
        bookingHistory.displayHistory();
    }

    static void addNormalRequest() {
        System.out.println("\n─── Add Normal Booking Request ───");
        eventManager.displayAllEvents();
        String userName = readString("Enter your name   : ");
        if (userName.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        String eventId = readString("Enter Event ID    : ").toUpperCase();
        Event event = eventManager.findEventById(eventId);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }
        if (!event.hasSeatsAvailable()) {
            System.out.println("No seats available.");
            return;
        }
        bookingQueue.enqueue(new BookingRequest(userName, eventId));
        System.out.println("Queue position: " + bookingQueue.size());
    }

    static void processNextNormal() {
        if (bookingQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        confirmBooking(bookingQueue.dequeue());
    }

    static void processAllNormal() {
        if (bookingQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        int count = 0;
        while (!bookingQueue.isEmpty()) {
            confirmBooking(bookingQueue.dequeue());
            count++;
        }
        System.out.println("Processed: " + count + " requests.");
    }

    static void addVIPRequest() {
        System.out.println("\n─── Add VIP Request ───");
        eventManager.displayAllEvents();
        String userName = readString("Enter your name   : ");
        if (userName.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        String eventId = readString("Enter Event ID    : ").toUpperCase();
        Event event = eventManager.findEventById(eventId);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }
        if (!event.hasSeatsAvailable()) {
            System.out.println("No seats available.");
            return;
        }
        System.out.println("1=VIP/Emergency  2=Senior  3=Normal");
        int t = readInt("Select type: ");
        int priority;
        String userType;
        switch (t) {
            case 1 -> {
                priority = 1;
                userType = "VIP";
            }
            case 2 -> {
                priority = 2;
                userType = "Senior";
            }
            default -> {
                priority = 3;
                userType = "Normal";
            }
        }
        vipQueue.enqueue(new VIPBookingRequest(userName, eventId, priority, userType));
    }

    static void processNextVIP() {
        if (vipQueue.isEmpty()) {
            System.out.println("VIP queue is empty.");
            return;
        }
        confirmBooking(vipQueue.dequeue());
    }

    static void processAllVIP() {
        if (vipQueue.isEmpty()) {
            System.out.println("VIP queue is empty.");
            return;
        }
        int count = 0;
        while (!vipQueue.isEmpty()) {
            confirmBooking(vipQueue.dequeue());
            count++;
        }
        System.out.println("Processed: " + count + " VIP requests.");
    }

    static void searchBooking() {
        String id = readString("Enter Booking ID: ").toUpperCase();
        Booking b = ticketStorage.getBooking(id);
        if (b != null) {
            System.out.println(b);
        }
    }

    static void viewAllBookings() {
        System.out.println("Total bookings: " + ticketStorage.getTotalBookings());
        ticketStorage.displayAllBookings();
    }

    static void undoLastBooking() {
        if (bookingHistory.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        Booking last = bookingHistory.peekLastBooking();
        System.out.println("Last booking: [" + last.getBookingId() + "] "
                + last.getUserName() + " → " + last.getEventName());
        String confirm = readString("Cancel this? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            Booking cancelled = bookingHistory.undoLastBooking();
            if (cancelled != null) {
                ticketStorage.removeBooking(cancelled.getBookingId());
                Event event = eventManager.findEventById(cancelled.getEventId());
                if (event != null) {
                    event.cancelSeat();
                    System.out.println("Seat released. Available: " + event.getAvailableSeats());
                }
            }
        } else {
            System.out.println("Undo cancelled.");
        }
    }

    static void showSummary() {
        System.out.println("\n╔══════════ SYSTEM SUMMARY ══════════╗");
        System.out.printf("║  Total Events       : %-12d ║%n", eventManager.getTotalEvents());
        System.out.printf("║  Confirmed Bookings : %-12d ║%n", ticketStorage.getTotalBookings());
        System.out.printf("║  Normal Queue       : %-12d ║%n", bookingQueue.size());
        System.out.printf("║  VIP Queue          : %-12d ║%n", vipQueue.size());
        System.out.printf("║  Booking History    : %-12d ║%n", bookingHistory.size());
        System.out.println("╚════════════════════════════════════╝");
    }

    static void confirmBooking(BookingRequest request) {
        Event event = eventManager.findEventById(request.getEventId());
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }
        if (!event.hasSeatsAvailable()) {
            System.out.println("No seats left for: " + event.getEventName());
            return;
        }
        event.bookSeat();
        int seatNum = event.getTotalSeats() - event.getAvailableSeats();
        String seatNumber = "S" + String.format("%03d", seatNum);
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String bookingId = ticketStorage.generateBookingId();
        Booking booking = new Booking(bookingId, request.getUserName(),
                event.getEventId(), event.getEventName(),
                seatNumber, time);
        ticketStorage.saveBooking(booking);
        bookingHistory.pushBooking(booking);
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}