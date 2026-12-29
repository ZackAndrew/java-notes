package basics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Threads {
    // volatile guarantees visibility, but not atomicity:
    // count++ is read, increment and write, so two threads can read 5
    // and both write 6 instead of 7.
    private static volatile int count = 0;
    private static int syncCount = 0;

    private static final Object lock = new Object();
    private static final AtomicInteger atomicInteger = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        int n = 100_000;

        runInTwoThreads(() -> counting(n));
        System.out.println(count);

        runInTwoThreads(() -> countingSync(n));
        System.out.println(syncCount);

        runInTwoThreads(() -> countingAtomic(n));
        System.out.println(atomicInteger.get());

    }

    public static void counting(int n) {
        for (int i = 0; i < n; i++) {
            count++;
        }
    }

    public static void countingSync(int n) {
        for (int i = 0; i < n; i++) {
            synchronized (lock) {
                syncCount++;
            }
        }
    }

    public static void countingAtomic(int n) {
        for (int i = 0; i < n; i++) {
            atomicInteger.incrementAndGet();
        }
    }

    public static void runInTwoThreads(Runnable task) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        Future future = executor.submit(task);
        executor.submit(task);
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }

}
