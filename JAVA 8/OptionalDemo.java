// Optional Java 8 mein introduce hui thi.
// Iska use null values ko safely handle karne ke liye hota hai.
// Optional ek container object hai jo value present ya absent represent karta hai.
// Isse NullPointerException ka risk reduce hota hai.

// 1. Optional Creation Methods
//    1. Optional.of()
//    2. Optional.ofNullable()
//    3. Optional.empty()

// 2. Value Checking Methods
//    1. isPresent()
//    2. isEmpty()       // Java 11+
//    3. ifPresent()
//    4. ifPresentOrElse() // Java 9+

// 3. Value Retrieving Methods
//    1. get()
//    2. orElse()
//    3. orElseGet()
//    4. orElseThrow()

// 4. Transformation Methods
//    1. map()
//    2. flatMap()
//    3. filter()

// 5. Other Methods
//    1. equals()
//    2. hashCode()
//    3. toString()

import java.util.*;

public class OptionalDemo {

    public static void main(String[] args) {

        // Creating Optional object
        Optional<String> name =
                Optional.of("Jagjit");

        // Checking whether value is present
        if (name.isPresent()) {
            System.out.println(name.get());
        }

        // Using orElse()
        Optional<String> emptyName =
                Optional.empty();

        String result = emptyName.orElse("Guest");

        System.out.println(result);

        // Using ifPresent()
        name.ifPresent(n ->
                System.out.println("Hello " + n));

        // Using map()
        Optional<Integer> length =
                name.map(String::length);

        System.out.println(length.get());

        // Using filter()
        Optional<String> filtered =
                name.filter(n -> n.length() > 5);

        System.out.println(filtered.orElse("Not Found"));
    }
}