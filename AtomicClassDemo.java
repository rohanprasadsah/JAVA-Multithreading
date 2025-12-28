import java.util.concurrent.atomic.AtomicInteger;

public class AtomicClassDemo {
    // AtomicInteger provides thread-safe operations without using synchronized blocks or locks.
    // It uses low-level atomic CPU instructions (CAS – Compare-And-Swap) to ensure that increment operations are performed atomically, even when multiple threads update the value concurrently.
    // This avoids race conditions while offering better performance compared to synchronized methods.

    private AtomicInteger count=new AtomicInteger(0);
    public void increment() {
        count.incrementAndGet();
    }
    public int getCount() {
        return count.get();
    }
    public static void main(String[] args) throws InterruptedException {
        AtomicClassDemo ac=new AtomicClassDemo();
        Thread w=new Thread(()->{
            for(int i=0;i<1000;i++){
                ac.increment();
            }
        });
        Thread r=new Thread(()->{
            for(int i=0;i<1000;i++){
                ac.increment();
            }
        });
        w.start();
        r.start();
        w.join();
        r.join();
        System.out.println(ac.getCount());
    }
}
