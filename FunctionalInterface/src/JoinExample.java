public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(
                () -> {
                    for (int i=1; i<=5; i++){
                        System.out.println("Thread start counting " + i );

                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
        );
        thread.start();
        thread.join();
        System.out.println("Main thread running");
    }
}
