public class DeadLockDemo {
    public final static String R1 ="Hello";
    public final static String R2 = "Hi";
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(()->{
            synchronized (R1){
                System.out.println("Thread T1 resources locks R1");

                synchronized (R2){
                    System.out.println("Thread T2 resources lock R2");
                }
            }
        });

        Thread thread1 = new Thread(()->{
            synchronized (R1){
                System.out.println("Thread T2 resources locks R2");

                synchronized (R2){
                    System.out.println("Thread T2 resources lock R1");
                }
            }
        });
        thread.start();
        thread1.start();
        thread.join();
        thread1.join();
    }
}
