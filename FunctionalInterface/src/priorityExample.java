public class priorityExample implements Runnable{

    private String name;

    public priorityExample(String name){
        this.name = name;
    }
    @Override
    public void run() {

        for (int i=1; i<=5; i++){
            System.out.println( name + "-count " + i+ "Priority" + Thread.currentThread().getPriority() );
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
