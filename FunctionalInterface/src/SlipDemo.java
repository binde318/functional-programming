public class SlipDemo {
    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();

        for (int i =0;i<5; i++ ){
            System.out.println("Hello from main method " + i);
            Thread.sleep(1000);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Total time taken " + (endTime-startTime));
        //System.out.println(" The time for the start and end thread " + startTime + " " + endTime);
    }
}
