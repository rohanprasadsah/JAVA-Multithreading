import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockDemo {
    public static void main(String[] args) {
        BankAccount sbi = new BankAccount();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                sbi.withdraw(50);
            }
        };
        Thread t1 = new Thread(task, "A");
        Thread t2 = new Thread(task, "B");
        t1.start();
        t2.start();
    }
}

class BankAccount {
    private int balance = 100;
    Lock lock = new ReentrantLock();

    public void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " Attempting to withdraw");
        try {
            if (lock.tryLock(4000, TimeUnit.MILLISECONDS)) {
                System.out.println(Thread.currentThread().getName() + " Got the lock");
                if (balance >= amount) {
                    System.out.println(Thread.currentThread().getName() + " Withdraws : " + amount);
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt(); // we iterrupted it manually becuse it the thread was interrupted somewhere then in catch block we'll lose the state/information about the thread that it was interrupted cause here the exceotion will handled, so the good practice is that we either rethrow the InterruptedException or re-interrupt the thread. This ensures that the interrupted state is not lost and higher-level code can still detect that the thread was interrupted.
                    } finally {
                        lock.unlock();
                    }
                    balance -= amount;
                    System.out.println("Remaining Balance : " + balance);
                } else {
                    System.out.println(Thread.currentThread().getName() + " Insufficient Balance");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " Unable to get lock");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}