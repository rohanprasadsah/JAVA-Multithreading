public class SetPriority extends Thread{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            int x=0;
            for(int j=Integer.MIN_VALUE;j<Integer.MAX_VALUE;j++){
                x++;
            }
            System.out.println("Name : "+Thread.currentThread().getName()+", Priority : "+Thread.currentThread().getPriority()+", Count : "+i);
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){}
        }
    }
    public static void main(String[] args) {
        SetPriority l=new SetPriority();
        SetPriority m=new SetPriority();
        SetPriority h=new SetPriority();
        l.setPriority(MIN_PRIORITY);
        m.setPriority(NORM_PRIORITY);
        h.setPriority(MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
    }
}
