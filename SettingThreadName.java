public class SettingThreadName extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
    public static void main(String[] args) {
        SettingThreadName t=new SettingThreadName();
        t.setName("Karan");
        t.start();
    }
}
