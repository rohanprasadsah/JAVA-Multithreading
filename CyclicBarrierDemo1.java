import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarrierDemo1 {
    public static void main(String[] args) {
        int noofServices=3;
        CyclicBarrier barrier=new CyclicBarrier(noofServices);
        ExecutorService executor = Executors.newFixedThreadPool(noofServices);
        executor.submit(new DependentService(barrier));
        executor.submit(new DependentService(barrier));
        executor.submit(new DependentService(barrier));
        System.out.println("Main Thread");
        executor.shutdown();
    }
}

class DependentService implements Runnable{
    private CyclicBarrier barrier;
    public DependentService(CyclicBarrier barrier) {
        this.barrier = barrier;
    }
    @Override
    public void run() {
        try {
        System.out.println(Thread.currentThread().getName()+" is running");
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName()+" is waiting at the barrier...");
        barrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {}
    }
}