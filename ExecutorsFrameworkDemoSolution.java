import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorsFrameworkDemoSolution {
    public static void main(String[] args) {
        long sttime=System.currentTimeMillis();
        ExecutorService pool = Executors.newFixedThreadPool(5);
        for(int i=1;i<10;i++){
            int finalI=i;
            pool.submit(()->{
                System.out.println(finalI + " -> " + factorial(finalI));
            });
        }
        pool.shutdown();
        try {
            pool.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {}
        System.out.println("Time taken -> "+(System.currentTimeMillis()-sttime));
    }
    
    private static long factorial(int x) {
        // To simulate its a heavy computational task
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Factorial logic
        long fact = 1;
        for (int i = 1; i <= x; i++) {
            fact *= i;
        }
        return fact;
    }
}
