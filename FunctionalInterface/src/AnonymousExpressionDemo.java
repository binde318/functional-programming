

public class AnonymousExpressionDemo {
    public static void main(String[] args) {
    Hello hello = new Hello() {
        @Override
        public void sayHello() {
            System.out.println("Anonymous class");
        }
    };
    process(hello);
    }
    public static void process(Hello h){
        h.sayHello();
    }
    public static void processes(Him him){
        him.Coming();
    }

}
