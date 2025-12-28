import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CompletableFutureDemo {
    public static void main(String[] args) {
        //supplyAsync(Runnable runnable) -> Returns a new CompletableFuture that is asynchronously completed by a task running in the ForkJoinPool.commonPool() with the value obtained by calling the given Supplier.
        CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(3000);
                System.out.println("Worker Thread 1");
            } catch (InterruptedException e) {}
            return "Done 1";
        });

        // getNow(T valueIfAbsent) -> Returns the result of this future if it is already complete, otherwise returns the given default value.
        String s1 = cf1.getNow("Worker Thread 1 not done yet");
        System.out.println(s1);
        
        try {
            // get() -> Waits if necessary for the computation to complete, and then retrieves its result.
            String s2=cf1.get();
            System.out.println(s2);
        } catch (InterruptedException | ExecutionException e) {}
        
        //thenApply(Function<? super T,? extends U> fn) -> Returns a new CompletableFuture that is completed by applying the given function to the result of this CompletableFuture when complete.
        CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker Thread 2");
            } catch (InterruptedException e) {
            }
            return "Done 2";
        }).thenApply((x)->x+x);

        String s3=null;
        try {
            s3 = cf2.get();
        } catch (InterruptedException | ExecutionException e) {}
        System.out.println("s3 -> "+s3);

        //allOf(CompletableFuture<?>... futures) -> Returns a new CompletableFuture that is completed when all of the given futures are completed.
        CompletableFuture<Void> cfall = CompletableFuture.allOf(cf1,cf2);
        
        System.out.println("Main Thread");

        //orTimeout(long timeout, TimeUnit unit) -> Returns a new CompletableFuture that is completed when this CompletableFuture is completed, or when the given timeout elapses, whichever occurs first. If the timeout elapses before this CompletableFuture is completed, the returned CompletableFuture is completed exceptionally with a TimeoutException.
        //exceptionally(Function<? super Throwable,? extends U> fn) -> Returns a new CompletableFuture that is completed by applying the given function to the exception of this CompletableFuture when complete.
        CompletableFuture<String> cf3 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000);
                System.out.println("Worker Thread");
            } catch (InterruptedException e) {
            }
            return "Done";
        }).orTimeout(1, TimeUnit.SECONDS).exceptionally(s->"TimeOut Occured");
        String s4=null;
        try {
            s4 = cf3.get();
        } catch (InterruptedException | ExecutionException e) {}
        System.out.println(s4);

        // A fixed-size ExecutorService is created and explicitly provided to the CompletableFuture so its task runs on threads from this pool instead of the ForkJoinPool.commonPool().
        ExecutorService executors = Executors.newFixedThreadPool(2);
        CompletableFuture<String> cf4 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000);
                System.out.println("Worker Thread 1");
            } catch (InterruptedException e) {
            }
            return "Done 1";
        },executors);
    }
}
