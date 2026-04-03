public class SumOfInDemo {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        long result =0;
        for (long i =0; i<=Integer.MAX_VALUE; i++ ){
            result = result+i;
        }
        System.out.println(result);

        long endtime = System.currentTimeMillis();

        long totalTime = endtime-startTime;

        System.out.println(" Total time of execution " + totalTime);
    }
}
