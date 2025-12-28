public class VolatileDemo {
    public static void main(String[] args) {
        SharedObj obj=new SharedObj();
        Thread w=new Thread(()-> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
            obj.setFlagTrue();
        });
        Thread r=new Thread(()-> obj.printIfTrue());
        w.start();
        r.start();
    }
}

class SharedObj{
    // By default, each thread may keep its own cached copy of variables for performance reasons.
    // When the reader thread first reads `flag` as false, it may keep checking the cached value inside the while loop.
    // Even after the writer thread updates `flag` to true, the reader thread might still see the old cached value and remain stuck in the loop forever.
    //
    // Declaring `flag` as volatile ensures visibility across threads.
    // It tells the JVM that every read of `flag` must come from main memory (RAM) and every write must be immediately written to main memory.
    // This guarantees that when one thread updates `flag`, other threads see the latest value.

    volatile boolean flag=false;
    public void setFlagTrue(){
        System.out.println("Flag set to true");
        flag=true;
    }
    public void printIfTrue(){
        while(!flag);
        System.out.println("flag is true");
    }
}