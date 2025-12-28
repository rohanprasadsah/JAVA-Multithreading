import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorsFrameworkDemo1 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        //When we want to return something then use Callable or else Runnable
        // <T> Future<T> submit(Callable<T> task);
        Callable<String> callable = () -> "Hello";
        Future<String> future1 = executor.submit(callable);
        // Future<String> future1 = executor.submit(()->"Hello");
        System.out.println(future1.get());

        // Future<?> submit(Runnable task);
        // Runnable does not return anything but the submit returns Future which contains the status of the task , if successfully completed then it returns null
        Future<?> future2 = executor.submit(() -> {System.out.println("hello 2");});
        System.out.println(future2.get());

        // <T> Future<T> submit(Runnable task, T result); -> Submits a Runnable task for execution and returns a Future representing that task. The Future's get method will return the given result upon successful completion.
        Future<?> future3 = executor.submit(()->System.out.println("hello 3"),"Future 3 executed succesfully");
        System.out.println(future3.get());

        // shutdown()
        executor.shutdown();

        // isShutdown() -> Returns true if this executor has been shutdown.
        System.out.println(executor.isShutdown());

        // isTerminated() -> Returns true if all tasks have completed following shut down. Note that isTerminated() is never true unless either shutdown or shutdownNow was called first.
        System.out.println(executor.isTerminated());
    }
}
