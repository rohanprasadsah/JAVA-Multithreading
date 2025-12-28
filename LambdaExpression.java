public class LambdaExpression {
    public static void main(String[] args) {
        Runnable r1=new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello r1");
            }
        };
        Thread t1=new Thread(r1);
        t1.start();

        //Creating Threads using Lambda Expression by using Runnable interface because Runnable interface is a functional interface and it has only one abstract method so we can assign lambda expression to Runnable interface object
        Runnable r2=()->System.out.println("Hello r2");
        Thread t2=new Thread(r2);
        t2.start();
    }
}
