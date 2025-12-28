class Interrupt extends Thread{
    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Thread is running");
        } catch (InterruptedException e) {
            System.out.println("Thread is interrupted : "+e);
        }
    }
    public static void main(String[] args) {
        Interrupt t=new Interrupt();
        t.start();
        t.interrupt();
    }
}