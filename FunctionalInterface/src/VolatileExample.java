public class VolatileExample {
    public static void main(String[] args) throws InterruptedException {
        SharedBooleanResources resources = new SharedBooleanResources();

        Thread workThread = new Thread(()-> resources.doWork());

        Thread stopperThread = new Thread(()->
        {
            try {
                Thread.sleep(3000);
                resources.setFlag();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        stopperThread.start();
        workThread.start();
        stopperThread.join();
        workThread.join();
       // workThread.start();
    }
}
