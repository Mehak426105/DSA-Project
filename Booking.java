

public class Booking {
    private String bookingId;
    private String userName;
    private String eventId;
    private String eventName;
    private String seatNumber;
    private String bookingTime;

    public Booking(String bookingId, String userName, String eventId,
                   String eventName, String seatNumber, String bookingTime) {
        this.bookingId   = bookingId;
        this.userName    = userName;
        this.eventId     = eventId;
        this.eventName   = eventName;
        this.seatNumber  = seatNumber;
        this.bookingTime = bookingTime;
    }

    public String getBookingId()   { return bookingId; }
    public String getUserName()    { return userName; }
    public String getEventId()     { return eventId; }
    public String getEventName()   { return eventName; }
    public String getSeatNumber()  { return seatNumber; }
    public String getBookingTime() { return bookingTime; }

    @Override
    public String toString() {
        return String.format(
                "Booking ID : %s%nPassenger  : %s%nEvent      : %s (%s)%nSeat       : %s%nTime       : %s",
                bookingId, userName, eventName, eventId, seatNumber, bookingTime);
    }
}