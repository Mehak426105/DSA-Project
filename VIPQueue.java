

import java.util.PriorityQueue;

public class VIPQueue {

    private PriorityQueue<VIPBookingRequest> priorityQueue;

    public VIPQueue() {
        priorityQueue = new PriorityQueue<>();
    }

    public void enqueue(VIPBookingRequest request) {
        priorityQueue.add(request);
        System.out.println("Added to priority queue: " + request);
    }

    public VIPBookingRequest dequeue() {
        if (priorityQueue.isEmpty()) { System.out.println("Priority queue is empty."); return null; }
        return priorityQueue.poll();
    }

    public VIPBookingRequest peek() { return priorityQueue.peek(); }
    public boolean isEmpty()        { return priorityQueue.isEmpty(); }
    public int size()               { return priorityQueue.size(); }

    public void displayQueue() {
        if (priorityQueue.isEmpty()) { System.out.println("VIP queue is empty."); return; }
        PriorityQueue<VIPBookingRequest> temp = new PriorityQueue<>(priorityQueue);
        System.out.println("\n====== PRIORITY QUEUE (VIP First) ======");
        int pos = 1;
        while (!temp.isEmpty()) {
            VIPBookingRequest req = temp.poll();
            System.out.printf("  %d. [Priority %d] %s%n", pos++, req.getPriority(), req);
        }
        System.out.println("========================================\n");
    }
}