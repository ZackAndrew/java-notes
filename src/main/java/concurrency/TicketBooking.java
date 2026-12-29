package concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class TicketBooking {

    private static int availableTickets = 100;
    private static final Object lock = new Object();
    private static final AtomicInteger atomicTickets = new AtomicInteger(100);

    // Returns true if the ticket was booked
    // Check-then-act: many threads pass the check before anyone decrements.
    // availableTickets-- is not atomic either, so some updates are lost.
    public static boolean book() {
        if (availableTickets > 0) {
            processPayment();
            availableTickets--;
            return true;
        }
        return false;
    }

    // synchronized, sold 100 tickets
    public static boolean bookSync() {
        boolean available = false;
        synchronized (lock) {
            if (availableTickets > 0) {
                available = true;
                availableTickets--;
            }
        }
        if (available) {
            processPayment();
            return true;
        }

        return false;
    }

    // synchronized and AtomicInteger work only inside one JVM: with two servers
    // each has its own memory, so both can sell the last ticket.
    // Do the check in the shared database instead:
    //   UPDATE events SET available_tickets = available_tickets - 1
    //   WHERE id = ? AND available_tickets > 0;
    // 1 updated row means the ticket is ours, 0 means sold out.
    // Alternatives: SELECT ... FOR UPDATE or optimistic locking (@Version).
    public static boolean atomicBook(){
       while(true){
           int current = atomicTickets.get();
           if (current <= 0) return false;
           if (atomicTickets.compareAndSet(current, current - 1)) break;
       }
       processPayment();
       return true;
    }

    // Simulates a slow call to a payment service. Do not change.
    private static void processPayment() {
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger soldTickets = new AtomicInteger();
        ExecutorService executor = Executors.newFixedThreadPool(50);

        for (int i = 0; i < 1_000; i++) {
            executor.submit(() -> {
                if (atomicBook()) {
                    soldTickets.incrementAndGet();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Sold: " + soldTickets.get() + " (expected 100)");
        System.out.println("Left: " + atomicTickets.get() + " (expected 0)");
    }
}
