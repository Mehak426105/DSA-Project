

public class BookingRequest {
    private String userName;
    private String eventId;

    public BookingRequest(String userName, String eventId) {
        this.userName = userName;
        this.eventId  = eventId;
    }

    public String getUserName() { return userName; }
    public String getEventId()  { return eventId; }

    @Override
    public String toString() {
        return "Request [ User: " + userName + " | Event: " + eventId + " ]";
    }
}