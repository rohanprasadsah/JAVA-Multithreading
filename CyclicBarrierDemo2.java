import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarrierDemo2 {
    public static void main(String[] args) {
        int noofServices = 4;
        CyclicBarrier barrier=new CyclicBarrier(noofServices, 
            ()->System.out.println("All subsystems are up and running. System startup complete.")
        );
        ExecutorService executors = Executors.newFixedThreadPool(noofServices);
        executors.submit(new SubSystem("Web Server", 2000, barrier));
        executors.submit(new SubSystem("Database", 4000, barrier));
        executors.submit(new SubSystem("Cache", 500, barrier));
        executors.submit(new SubSystem("Messaging Service", 3500, barrier));
        
        System.out.println("all services completed...!!!");
        executors.shutdown();
    }
}

class SubSystem implements Runnable{
    private String name;
    private int initializationTime;
    private CyclicBarrier barrier;

    public SubSystem(String name, int initializationTime, CyclicBarrier barrier) {
        this.name = name;
        this.initializationTime = initializationTime;
        this.barrier = barrier;
    }

    @Override
    public void run() {
        System.out.println(name+"initialization started...");
        try {
            Thread.sleep(initializationTime);
            System.out.println(name+"initialization completed...");
            barrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {}
    }
}