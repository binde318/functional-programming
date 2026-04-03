public class SumOfThread extends Thread{

    private int startIndex;
    private int endTime;
    private long result;

    public SumOfThread(int startIndex, int endTime){
        this.startIndex = startIndex;
        this.endTime = endTime;
    }
    @Override
    public void run(){
        for (long i =startIndex; i<=endTime; i++ ){
            result = result+i;
        }
    }

    public long getResult (){
        return  result;
    }
}
