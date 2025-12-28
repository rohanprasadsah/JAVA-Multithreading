import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairLock {
    private final Lock lock=new ReentrantLock(true);
    public void acquireLock() {
        lock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " acquired lock");
            Thread.sleep(1000);
        }catch(InterruptedException e){}
        finally{
            System.out.println(Thread.currentThread().getName() + " released lock");
            lock.unlock();
        }
    }
    public static void main(String[] args) {
        FairLock fairLock=new FairLock();
        Runnable task=new Runnable() {
            @Override
            public void run() {
                fairLock.acquireLock();
            }
        };
        Thread t1 = new Thread(task, "A");
        Thread t2 = new Thread(task, "B");
        Thread t3 = new Thread(task, "C");
        t1.start();
        t2.start();
        t3.start();
    }

    // Passing true to ReentrantLock enables fairness, ensuring lock acquisition follows the request order, not the start order.
}
