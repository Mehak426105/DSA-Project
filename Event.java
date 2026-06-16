
public class Event {
    private String eventId;
    private String eventName;
    private String eventType;
    private int totalSeats;
    private int availableSeats;

    public Event(String eventId, String eventName, String eventType, int totalSeats) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventType = eventType;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    public void cancelSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
        }
    }

    public boolean hasSeatsAvailable() { return availableSeats > 0; }
    public String getEventId()         { return eventId; }
    public String getEventName()       { return eventName; }
    public String getEventType()       { return eventType; }
    public int getTotalSeats()         { return totalSeats; }
    public int getAvailableSeats()     { return availableSeats; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) | Available Seats: %d / %d",
                eventId, eventName, eventType, availableSeats, totalSeats);
    }
}