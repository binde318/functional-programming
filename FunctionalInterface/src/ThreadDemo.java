public class ThreadDemo {
    public static void main(String[] args) {
        Thread thread = new Thread();
        thread.start();
        Thread thread1 = new Thread(()-> System.out.println("This is the thread1 running"));
        thread1.start();
        Runnable runnable = ()-> System.out.println("This is the runnable implementation of thread");
        Thread thread2 = new Thread(runnable);
        thread2.start();
        System.out.println("This is the main thread");
        HelloThread thread3 = new HelloThread();
        thread3.start();
       Thread thread4 = new Thread(new HelloThread1());
       thread4.start();
       Thread thread5 = new Thread(Hello1::sayHello);
       thread5.start();
    }
}
