import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExecutorsFrameworkDemo3 {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Integer> call1=()-> {
            Thread.sleep(1000);
            System.out.println("Task 1");
            return 1;
        };
        Callable<Integer> call2=()-> {
            Thread.sleep(1000);
            System.out.println("Task 2");
            return 2;
        };
        Callable<Integer> call3=()-> {
            Thread.sleep(1000);
            System.out.println("Task 3");
            return 3;
        };
        
        //<T> T invokeAny(Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException; -> Invokes the given tasks, returning the result of the first to complete.
        Integer invokeAny = null;
        try {
            invokeAny = executor.invokeAny(Arrays.asList(call1,call2,call3));
        } catch (InterruptedException | ExecutionException e) {}
        System.out.println(invokeAny);

        //invokeAny(Collection<? extends Callable<?>> tasks, long timeout, TimeUnit unit) -> Invokes the given tasks, returning the result of the first to complete, or null if no task completed in the given time.
        Integer invokeAny2 = null;
        try {
            invokeAny2 = executor.invokeAny(Arrays.asList(call1,call2,call3), 1100, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {}
        System.out.println(invokeAny2);

        executor.shutdown();
    }
}
