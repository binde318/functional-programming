import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        Predicate<Integer> isEven = (num) ->(num%2==0);
        System.out.println(isEven.test(7)); //false
        System.out.println(isEven.test(12)); //true

        Predicate<Integer>isEvenAndGreaterThan = (number) ->number>50;
        System.out.println(isEven.and(isEvenAndGreaterThan).test(38));

        System.out.println(isEven.or(isEvenAndGreaterThan).test(70));
    }
}
