import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {
        Function<String,String> convertStr = (input) ->input.toUpperCase();
        System.out.println(convertStr.apply("Eazy Bytes"));
        Function<String,Integer> tr = (input) ->input.length();
        System.out.println(tr.apply("Eazy Bytes"));
    }
}
