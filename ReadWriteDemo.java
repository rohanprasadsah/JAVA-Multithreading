import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteDemo {
    private int count=0;
    private final ReadWriteLock lock=new ReentrantReadWriteLock();
    private final Lock readLock=lock.readLock();
    private final Lock writeLock=lock.writeLock();
    public void increment(){
        writeLock.lock();
        try{
            count++;
            // try{
            //     Thread.sleep(50);
            // }catch(InterruptedException e){}
        }
        finally{
            writeLock.unlock();
        }
    }
    public int getCount(){
        readLock.lock();
        try{
            return count;
        }
        finally{
            readLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteDemo rwlock=new ReadWriteDemo();
        Runnable readTask=new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 5; i++) {
                    System.out.println(Thread.currentThread().getName()+" -> Read : "+rwlock.getCount());
                }
            }
        };
        Runnable writeTask=new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 5; i++) {
                    rwlock.increment();
                    System.out.println(Thread.currentThread().getName()+" -> incremented");
                }
            }
        };

        Thread wt=new Thread(writeTask,"WT");
        Thread rt1=new Thread(readTask,"RT1");
        Thread rt2=new Thread(readTask,"RT2");
        wt.start();
        rt1.start();
        rt2.start();

        wt.join();
        rt1.join();
        rt2.join();

        System.out.println("Final Count : "+rwlock.getCount());
    }
}
