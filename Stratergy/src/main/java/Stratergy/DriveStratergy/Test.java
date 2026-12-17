package Stratergy.DriveStratergy;

public class Test {

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            System.out.println("Hello");
            System.out.println(Thread.currentThread().getName());
            try{
                for(int i=0;i<5;i++) {
                    Thread.sleep(1000);
                    System.out.println(i);
                }
            } catch(Exception e) {
                System.out.println("Stopped");
            }
        });
        System.out.println(Thread.currentThread().getName());
        t1.setDaemon(true);
        t1.start();
        t1.join();
    }
}
