public class SynchronizationDemo extends Thread {
    private Counter c;

    public SynchronizationDemo(Counter c) {
        this.c = c;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            c.incement();
        }
    }

    public static void main(String[] args) {
        Counter c = new Counter();
        SynchronizationDemo t1 = new SynchronizationDemo(c);
        SynchronizationDemo t2 = new SynchronizationDemo(c);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
        }
        System.out.println(c.getCount());
    }
}

class Counter {
    private int count = 0; // Shared resource

    public synchronized void incement() { // Critical section
        // synchronized (this) {
        count++;
        // }
    }

    public int getCount() {
        return count;
    }
}