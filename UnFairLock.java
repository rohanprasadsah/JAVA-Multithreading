import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnFairLock {

    // By default, ReentrantLock is UNFAIR (no ordering guarantee)
    private final Lock lock = new ReentrantLock();

    public void acquireLock() {
        // Any thread can acquire the lock immediately if it is free
        // Order of thread execution is NOT maintained
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " acquired lock");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        } finally {
            // Lock is released so any waiting or newly arrived thread may acquire it
            System.out.println(Thread.currentThread().getName() + " released lock");
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        UnFairLock unFairLock = new UnFairLock();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                unFairLock.acquireLock();
            }
        };

        // Threads start in order A, B, C
        Thread t1 = new Thread(task, "A");
        Thread t2 = new Thread(task, "B");
        Thread t3 = new Thread(task, "C");

        // Even though threads are started in order,
        // the lock acquisition order may be A, C, B or any order
        t1.start();
        t2.start();
        t3.start();
    }
}
