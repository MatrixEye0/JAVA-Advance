// Stream API Java 8 mein introduce hui thi. Iska use collections ke data ko functional style mein process karne ke liye hota hai.
// Collection ke elements ko filter, sort, transform aur calculate karna without writing lengthy loops.

// Streme pipepline 3 stage 1 source 

// 2. Intermediate Operations
// Intermediate operations return another Stream. They are lazy, meaning they don't execute until a terminal operation is called.
//    1 filter(), 2 map(), 3 sorted(), 4 distinct(), 5 limit(), 6 skip()
// 3. Terminal Operations
// Terminal operations produce a non-stream result, such as a primitive value, a collection, or no result at all. They are eager, meaning they trigger the processing of the stream and produce a result.
//    1 forEach(), 2 collect(), 3 reduce(), 4 count(), 5 anyMatch(), 6 allMatch(), 7 noneMatch()

import java.util.*;

public class StremeApi {
    public static void main(String[] args) {

        List<Integer> numbers =
            Arrays.asList(10, 20, 30, 40, 50);

        numbers.stream()
               .filter(n -> n > 20)
               .forEach(System.out::println);
    }
}