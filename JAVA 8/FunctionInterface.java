// Function is a Functional Interface in Java that accepts one input and produces one output.
// Suppose you have a student's marks and want to calculate their grade. - Input: 85 - Processing: Convert marks into grade. - Output: A
// Method	    Purpose
// apply()	    Executes the function
// andThen()	Executes current function, then next
// compose()	Executes given function first, then current
// identity()	Returns the same input

// BiFunction is a functional interface that accepts two input arguments and returns one output.

// Real-world requirement	               Interface
// Print employee details	               Consumer
// Generate OTP or ID	                   Supplier
// Print employee name + salary	           BiConsumer
// Add two numbers and return result	   BiFunction
// Filter products by price	               Predicate
// Convert product name to uppercase	   Function

import java.util.*;
import java.util.function.*;

public class FunctionInterface {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);

        // 1. apply() - Square each number

        Function<Integer, Integer> square = n -> n * n;

        System.out.println("1. APPLY METHOD");

        for (int n : numbers) {
            System.out.println(square.apply(n));
        }

        // 2. andThen() - Multiply by 2, then add 10

        Function<Integer, Integer> multiply = n -> n * 2;

        Function<Integer, Integer> add =  n -> n + 10;

        Function<Integer, Integer> andThenResult =  multiply.andThen(add);

        System.out.println("\n2. ANDTHEN METHOD");

        for (int n : numbers) {
            System.out.println(andThenResult.apply(n));
        }

        // 3. compose() - Add 10, then multiply by 2

        Function<Integer, Integer> composeResult = multiply.compose(add);

        System.out.println("\n3. COMPOSE METHOD");

        for (int n : numbers) {
            System.out.println(composeResult.apply(n));
        }

        // 4. identity() - Return same value

        Function<Integer, Integer> identity =  Function.identity();

        System.out.println("\n4. IDENTITY METHOD");

        for (int n : numbers) {
            System.out.println(identity.apply(n));
        }

        // 5. String transformation

        Function<String, String> uppercase = str -> str.toUpperCase();

        System.out.println("\n5. STRING FUNCTION");

        List<String> names = Arrays.asList("java", "python", "react");

        for (String name : names) {
            System.out.println(uppercase.apply(name));
        }
    }
}
