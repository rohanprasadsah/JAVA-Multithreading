public class Yield extends Thread{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("Thread : "+Thread.currentThread().getName()+", Count : "+i);
            Thread.yield();
        }
    }

    public static void main(String[] args) {
        Yield t1=new Yield();
        Yield t2=new Yield();
        t1.setName("Karan");
        t2.setName("Rohan");
        t1.start();
        t2.start();
    }
}
