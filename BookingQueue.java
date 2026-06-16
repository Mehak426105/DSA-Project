

import java.util.LinkedList;
import java.util.Queue;

public class BookingQueue {

    private Queue<BookingRequest> requestQueue;

    public BookingQueue() {
        requestQueue = new LinkedList<>();
    }

    public void enqueue(BookingRequest request) {
        requestQueue.add(request);
        System.out.println("Request added to queue: " + request.getUserName()
                + " for Event " + request.getEventId());
    }

    public BookingRequest dequeue() {
        if (requestQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return requestQueue.poll();
    }

    public BookingRequest peek()  { return requestQueue.peek(); }
    public boolean isEmpty()      { return requestQueue.isEmpty(); }
    public int size()             { return requestQueue.size(); }

    public void displayQueue() {
        if (requestQueue.isEmpty()) { System.out.println("Booking queue is empty."); return; }
        System.out.println("\n====== BOOKING QUEUE (FCFS) ======");
        int pos = 1;
        for (BookingRequest req : requestQueue) {
            System.out.println("  " + pos++ + ". " + req);
        }
        System.out.println("==================================\n");
    }
}