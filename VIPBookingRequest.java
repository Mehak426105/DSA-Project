
public class VIPBookingRequest extends BookingRequest{


    private int priority;
    private String userType;

    public VIPBookingRequest(String userName, String eventId, int priority, String userType) {
        super(userName, eventId);
        this.priority = priority;
        this.userType = userType;
    }

    public int getPriority()   { return priority; }
    public String getUserType(){ return userType; }


    public int compareTo(VIPBookingRequest other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return String.format("Request [ %-8s | User: %-15s | Event: %s ]",
                userType, getUserName(), getEventId());
    }
}