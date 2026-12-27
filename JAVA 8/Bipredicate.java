// BiPredicate is a functional interface in Java that accepts two input arguments and returns a boolean (true or false).
// public interface BiPredicate<T, U> {
//     boolean test(T t, U u); - T = First input type , U = Second input type.
// }

import java.util.function.BiPredicate;

public class Bipredicate {
    public static void main(String[] args) {

        BiPredicate<Integer, Integer> eligible =
            (age, experience) -> age >= 18 && experience >= 2;

        System.out.println(eligible.test(22, 3)); // true
        System.out.println(eligible.test(17, 3)); // false
        System.out.println(eligible.test(25, 1)); // false
    }
}