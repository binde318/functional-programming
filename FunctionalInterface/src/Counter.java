public class Counter {
    private int count =0;

    public void increaseUnSynchronized(){
        count++;
    }

    public synchronized void increaseSynchronized(){
        count++;
    }

    public int count(){
        return count;
    }
}
