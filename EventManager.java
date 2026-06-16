

import java.util.ArrayList;

public class EventManager {

    private ArrayList<Event> events;

    public EventManager() {
        events = new ArrayList<>();
        loadSampleEvents();
    }

    private void loadSampleEvents() {
        events.add(new Event("E001", "Avengers: Endgame",  "Movie",   50));
        events.add(new Event("E002", "Coke Studio Live",   "Concert", 30));
        events.add(new Event("E003", "Lahore to Karachi",  "Bus",     40));
        events.add(new Event("E004", "Spider-Man: No Way", "Movie",   50));
        events.add(new Event("E005", "Nescafe Basement",   "Concert", 20));
    }

    public void addEvent(Event event) {
        events.add(event);
        System.out.println("Event added: " + event.getEventName());
    }

    public Event findEventById(String eventId) {
        for (Event e : events) {
            if (e.getEventId().equalsIgnoreCase(eventId)) return e;
        }
        return null;
    }

    public void displayAllEvents() {
        System.out.println("\n========== AVAILABLE EVENTS ==========");
        System.out.printf("%-6s %-25s %-10s %-10s%n", "ID", "Event Name", "Type", "Seats Left");
        System.out.println("--------------------------------------");
        for (Event e : events) {
            System.out.printf("%-6s %-25s %-10s %-10d%n",
                    e.getEventId(), e.getEventName(), e.getEventType(), e.getAvailableSeats());
        }
        System.out.println("======================================\n");
    }

    public void displayAvailableEvents() {
        System.out.println("\n====== EVENTS WITH SEATS AVAILABLE ======");
        boolean found = false;
        for (Event e : events) {
            if (e.hasSeatsAvailable()) { System.out.println("  " + e); found = true; }
        }
        if (!found) System.out.println("  No events with available seats.");
        System.out.println("==========================================\n");
    }

    public int getTotalEvents() { return events.size(); }
}