

public class SharedResources {
    private int data;
    private boolean isEmpty = true;

    // Producer method
    public synchronized void produce(int value) {
        while (!isEmpty) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // produce item
        data = value;
        isEmpty = false;
        System.out.println("Producer: " + value);
        // notify waiting consumer
        notify();
    }

    // Consumer method
    public synchronized int consume() {
        while (isEmpty) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // consume item
        int consumeData = data;
        isEmpty = true;
        System.out.println("Consumer: " + consumeData);

        // notify waiting producer
        notify();

        return consumeData;
    }


}
