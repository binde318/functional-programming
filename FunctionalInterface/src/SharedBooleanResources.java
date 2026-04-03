public class SharedBooleanResources {
    private volatile boolean stopFlag = false;

    public void setFlag(){
        stopFlag = true;
    }

    public void doWork(){
        while (!stopFlag){
            System.out.println(" Working .....");
        }

        System.out.println(" Working stop .....");
    }
}
