import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FutureDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> future = executor.submit(()->42);
        Integer i=null;
        try {
            //get() -> Waits if necessary for the computation to complete, and then retrieves its result.
            i=future.get();
            //isDone() -> Returns true if this task completed. Completion may be due to normal termination, an exception, or cancellation -- in all of these cases, this method will return true.
            System.out.println("isDone() -> "+future.isDone());
            //isCancelled() -> Returns true if this task was cancelled before it completed normally.
            System.out.println("isCancelled() -> "+future.isCancelled());
        } catch (InterruptedException | ExecutionException e) {}
        System.out.println("i -> "+i);


        Future<Integer> future2 = executor.submit(()->{
            try {
                Thread.sleep(1100);
            } catch (InterruptedException e) {}
            return 43;
        });

        Integer i2=null;
        try {
            // get(long timeout, TimeUnit unit) -> Waits if necessary for at most the given time to complete, and then retrieves its result if successful, otherwise throws an exception.
            i2=future2.get(1, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            System.out.println(e);
        }
        System.out.println("i2 -> "+i2);

        Future<Integer> future3 = executor.submit(() -> 44);
        Integer i3=null;
        try {
            //cancel(boolean mayInterruptIfRunning) -> Attempts to cancel execution of this task. If mayInterruptIfRunning is given true, interrupts the task if it is running or yet to run but cant cancel it if it is already completed, if false then it cancels the task only when the task is yet to run not a running task but either way in both cases the task will be marked cancelled. Returns true if cancellation succeeded.
            boolean canceled=future3.cancel(true);
            System.out.println("canceled() -> "+canceled);
            i3=future3.get();
        } catch (InterruptedException | ExecutionException | CancellationException e) {}
        System.out.println("i3 -> "+i3);
        System.out.println("isDone() -> "+future3.isDone());
        //Since we used cancel() method the task will be marked cancelled, so if we use isCancelled() method it will return true.
        System.out.println("isCancelled() -> "+future3.isCancelled());

        executor.shutdown();
    }
}
