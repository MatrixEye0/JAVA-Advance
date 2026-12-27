// Predicate is a functional interface in Java that represents a condition which returns either true or false.
// public interface Predicate<T> {
//     boolean test(T t);
// } - T = Input data type. - test() = Condition check karta hai. - Return type = boolean.
// Method	     Purpose
// test()     	 Condition check
// and()	     Dono conditions true honi chahiye
// or()	     Koi ek condition true honi chahiye
// negate()	 Result reverse karta hai
// isEqual()	 Object equality check


import java.util.*;
import java.util.function.*; //import java.util.function.Predicate;

public class PredicateDemo {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45, 50);

        // =================================
        // 1. test() - Check a condition
        // =================================

        Predicate<Integer> isEven = n -> n % 2 == 0;

        System.out.println("1. TEST METHOD");

        for (int n : numbers) {
            if (isEven.test(n)) {
                System.out.println(n + " is Even");
            }
        }

        // =================================
        // 2. and() - Both conditions true
        // =================================

        Predicate<Integer> greaterThan20 = n -> n > 20;
        Predicate<Integer> lessThan50 = n -> n < 50;

        Predicate<Integer> andCondition = greaterThan20.and(lessThan50);

        System.out.println("\n2. AND METHOD");

        for (int n : numbers) {
            if (andCondition.test(n)) {
                System.out.println(n);
            }
        }

        // =================================
        // 3. or() - Any one condition true
        // =================================

        Predicate<Integer> lessThan20 = n -> n < 20;
        Predicate<Integer> greaterThan40 = n -> n > 40;

        Predicate<Integer> orCondition = lessThan20.or(greaterThan40);

        System.out.println("\n3. OR METHOD");

        for (int n : numbers) {
            if (orCondition.test(n)) {
                System.out.println(n);
            }
        }

        // =================================
        // 4. negate() - Reverse condition
        // =================================

        Predicate<Integer> isOdd = isEven.negate();

        System.out.println("\n4. NEGATE METHOD");

        for (int n : numbers) {
            if (isOdd.test(n)) {
                System.out.println(n);
            }
        }

        // =================================
        // 5. isEqual() - Check equality
        // =================================

        Predicate<Integer> isEqualTo30 =
            Predicate.isEqual(30);

        System.out.println("\n5. ISEQUAL METHOD");

        for (int n : numbers) {
            if (isEqualTo30.test(n)) {
                System.out.println("Found: " + n);
            }
        }

       
    }
}
// Predicate is useful when you want to represent a condition as an object 
// and pass that condition to another method, reuse it, or combine it with other conditions. like and() or() negate() isEqual() methods.
