public class SumOfIntsThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        long result =0;

        SumOfThread thread1 = new SumOfThread(0, Integer.MAX_VALUE/2);
        SumOfThread thread2 = new SumOfThread((Integer.MAX_VALUE/2)+1, Integer.MAX_VALUE);

        thread1.join();
        thread2.join();

        result = thread1.getResult() + thread2.getResult();
        System.out.println(result);

        long endtime = System.currentTimeMillis();

        long totalTime = endtime-startTime;

        System.out.println(" Total time taken by thread java time " + totalTime);
    }
}
