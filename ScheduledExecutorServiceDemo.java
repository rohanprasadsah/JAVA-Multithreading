import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceDemo {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutor = Executors.newScheduledThreadPool(2);

        //ScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit); -> Schedules the given Runnable to execute after the given delay, according to the given TimeUnit.
        scheduledExecutor.schedule(()->System.out.println("schedule() executed after 5 seconds delay!!"), 5, TimeUnit.SECONDS);

        // scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit); -> Schedules the given Runnable to run after the initial delay.
        // The task then runs repeatedly at a fixed time interval.
        // Each execution is scheduled regardless of how long the previous execution takes,
        // even if it takes longer than the specified interval.
        scheduledExecutor.scheduleAtFixedRate(()->System.out.println("scheduleAtFixedRate() executed after every 2 seconds!!"), 2, 2, TimeUnit.SECONDS);

        // scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit); -> Schedules the given Runnable to execute after the initial delay.
        // After each execution finishes, it waits for the specified delay before starting the next execution.
        // This means the next run starts only after the current task completes,
        // even if the task takes longer than the given delay.
        scheduledExecutor.scheduleWithFixedDelay(()->System.out.println("scheduleWithFixedDelay() executed after every 3 seconds!!"), 3, 3, TimeUnit.SECONDS);

        // scheduleAtFixedRate() runs tasks periodically after the initial delay. If the executor is shut down before the scheduled time, the task will never execute. Therefore, we add a delay to keep the main thread alive so the scheduled task gets enough time to run.
        
        // //creating the delay using Thread.sleep()
        // try {
        //     Thread.sleep(10000);
        // } catch (InterruptedException e) {}
        // scheduledExecutor.shutdown();

        //creating the delay using schedule()
        scheduledExecutor.schedule(()->{
            System.out.println("Initiating Shutdown...");
            scheduledExecutor.shutdown();
        }, 10, TimeUnit.SECONDS);
    }
}
