

public class LambdaExpressionDemo {
    public static void main(String[] args) {
 Hello hello = ()-> System.out.println("Hello");
 process(hello);
 Hello hello1 = () -> System.out.println("Am coming home");//Approach 1
 process(hello1);
 process(() -> System.out.println("coming home"));//Approach 2
        Him hi = () -> System.out.println("Himing him");//Approach 1
        processes(hi);
        processes(() -> System.out.println("Hanging him"));//Approach 2

        ArithmeticsOperation operation = (a,b) ->a+b;

        int finalResult =operation.operation(7,9);
        System.out.println(finalResult);
    }
    public static void process(Hello h){
        h.sayHello();
    }
    public static void processes(Him him){
        him.Coming();
    }

}
