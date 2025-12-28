import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
    private final Lock lock=new ReentrantLock();
    public void m1(){
        lock.lock();
        try{
            System.out.println("m1 acquired lock");
            m2();
        }finally{
            lock.unlock();
        }
    }
    
    public void m2() {
        lock.lock();
        try {
            System.out.println("m2 acquired lock");
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantExample re=new ReentrantExample();
        re.m1();
    }
}
