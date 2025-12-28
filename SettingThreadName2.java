public class SettingThreadName2 extends Thread{
    SettingThreadName2(String name){
        super(name);
    }
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName());
    }
    public static void main(String[] args) {
        SettingThreadName2 t=new SettingThreadName2("Rohan");
        t.start();
    }
}
