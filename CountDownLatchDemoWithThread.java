import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class CountDownLatchDemoWithThread {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch=new CountDownLatch(3);
        Thread t1=new Thread(new DependentService(latch));
        Thread t2=new Thread(new DependentService(latch));
        Thread t3=new Thread(new DependentService(latch));
        t1.start();
        t2.start();
        t3.start();

        //await(long timeout, TimeUnit unit) -> Causes the current thread to wait until the latch has counted down to zero, or the specified waiting time elapses, whichever occurs first.
        latch.await(1,TimeUnit.SECONDS);

        System.out.println("all services completed...!!!");
    }
}

class DependentService implements Runnable {
    private final CountDownLatch latch;

    public DependentService(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println(Thread.currentThread().getName()+" is running");
        } catch (InterruptedException e){}
        finally{
            latch.countDown();
        }
    }
}