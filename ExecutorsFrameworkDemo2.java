import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecutorsFrameworkDemo2 {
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

        //invokeAll(Collection<? extends Callable<?>> tasks) -> Invokes the given tasks, returning a list of Futures holding their statuses.
        System.out.println("invokeAll1");
        List<Future<Integer>> invokeAll1=null;
        try {
            invokeAll1 = executor.invokeAll(Arrays.asList(call1,call2,call3));
        } catch (InterruptedException e) {}
        for (Future<Integer> f : invokeAll1) {
            try {
                System.out.println(f.get());
            } catch (InterruptedException | ExecutionException | CancellationException e) {}
        }

        //<T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException; -> // Invokes all given tasks and returns a list of Futures representing their execution. The method waits up to the given timeout for tasks to complete. Tasks that finish within the timeout complete normally, while tasks that do not finish within the timeout are cancelled.
        System.out.println("invokeAll2");
        List<Future<Integer>> invokeAll2=null;
        try {
            invokeAll2 = executor.invokeAll(Arrays.asList(call1, call2, call3), 1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {}
        for (Future<Integer> f : invokeAll2) {
            try {
                System.out.println(f.get());
            } catch (InterruptedException | ExecutionException | CancellationException e) {}
        }
        
        executor.shutdown();
    }
}
