public class DaemonThread extends Thread{
    @Override
    public void run() {
        while(true){
            System.out.println(Thread.currentThread().getName());
        }
    }
    public static void main(String[] args) {
        DaemonThread t=new DaemonThread();
        t.setDaemon(true);
        t.start();
        System.out.println(Thread.currentThread().getName());
    }
}
