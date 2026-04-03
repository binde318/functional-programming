public class ProducerConsumerExample {
    public static void main(String[] args) {
        SharedResources sharedResources = new SharedResources();
        Thread producerThread = new Thread(
                ()-> {
                    for (int i =1; i<=5; i++){
                        sharedResources.produce(i);

                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }

        );
        producerThread.start();

        Thread consumerThread = new Thread(
                ()-> {
                    for (int i =1; i<=5; i++){
                        sharedResources.consume();

                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }

        );
        consumerThread.start();
    }
}
