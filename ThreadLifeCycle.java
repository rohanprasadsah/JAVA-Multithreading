public class ThreadLifeCycle extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadLifeCycle t=new ThreadLifeCycle();
        System.out.println(t.getState());
        t.start();
        System.out.println(t.getState());
        Thread.sleep(1000);
        System.out.println(t.getState());
        t.join();
        System.out.println(t.getState());
    }
}