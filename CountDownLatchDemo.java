import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountDownLatchDemo {
    public static void main(String[] args) throws InterruptedException {
        int noofServices = 3;
        ExecutorService executor = Executors.newFixedThreadPool(noofServices);
        CountDownLatch latch=new CountDownLatch(noofServices);
        executor.submit(new DependentService(latch));
        executor.submit(new DependentService(latch));
        executor.submit(new DependentService(latch));
        //await() -> Causes the current thread to wait until the latch has counted down to zero, unless the thread is interrupted.
        latch.await();

        System.out.println("all services completed...!!!");
        executor.shutdown();
    }
}

class DependentService implements Runnable{
    private final CountDownLatch latch;
    
    public DependentService(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" is running");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e){}
        finally{
            //countDown() -> Decrements the count of the latch, releasing all waiting threads if the count reaches zero. If the current count is greater than zero then it is decremented. If the new count is zero then all waiting threads are re-enabled for thread scheduling purposes.
            latch.countDown();
        }
    }
    
}