public class ThreadIDNameDemo {
    public static void main(String[] args) {
        Thread thread = new Thread();
        Thread thread2 = new Thread();
        Thread thread3 = new Thread();
        thread3.setName("My Thread");
        System.out.println("Thread ID is : " + thread.getId() + ", name " + thread.getName());
        System.out.println("Thread ID is : " + thread2.getId() + ", name" + thread2.getName());
        System.out.println("Thread ID is : " + thread3.getId() + ", name " + thread3.getName());

    }
}
