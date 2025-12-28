public class ExecutorsFrameworkDemoProblem {
    public static void main(String[] args) {
        long sttime=System.currentTimeMillis();
        // Manually creating an array to manage threads
        // Problem: Manual thread management becomes complex and error-prone
        Thread[] tarr=new Thread[9];
        for(int i=1;i<10;i++){
            int finalI=i;
            // Creating a new thread for each task
            // Problem: No thread reuse; each task creates a new thread
            tarr[i-1]=new Thread(
                ()->{
                    System.out.println(finalI + " -> " + factorial(finalI));
                }
            );
            // Starting the thread manually
            // Problem: Developer must explicitly start each thread
            tarr[i-1].start();
        }

        // Manually waiting for all threads to complete using join()
        // Problem: Manual coordination and error-prone synchronization
        for(Thread t:tarr){
            try{
                t.join();
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Time taken -> "+(System.currentTimeMillis()-sttime));
    }
    private static long factorial(int x){
        //To simulate its a heavy computational task
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){Thread.currentThread().interrupt();}

        //Factorial logic
        long fact=1;
        for(int i=1;i<=x;i++){
            fact*=i;
        }
        return fact;
    }
}
