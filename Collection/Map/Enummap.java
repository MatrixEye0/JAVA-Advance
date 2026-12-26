// EnumMap stores key-value pairs where every key must belong to the same enum type.
// enum Department {
//     HR, IT, FINANCE, SALES
// }
// Notice that entries are displayed in the order in which enum constants are declared, not insertion order.
// 2. Important features of EnumMap

// EnumMap does not use a hash table.
// It internally uses an array.

// Feature     	          EnumMap
// Keys	                  Only enum constants
// Values  	              Any object type, including null
// Null key	              Not allowed
// Ordering	              Enum declaration order
// Thread-safe               No
// Duplicate keys	          No
// Allows duplicate values   Yes

import java.util.*;

enum Day { // day is class also
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
}

public class Enummap {
    public static void main(String[] args) {

        EnumMap<Day, String> map = new EnumMap<>(Day.class);

        // put()
        map.put(Day.MONDAY, "Java");
        map.put(Day.TUESDAY, "Python");
        map.put(Day.WEDNESDAY, "DSA");

        // get()
        System.out.println(map.get(Day.MONDAY));

        // containsKey()
        System.out.println(map.containsKey(Day.TUESDAY));

        // containsValue()
        System.out.println(map.containsValue("DSA"));

        // remove()
        map.remove(Day.TUESDAY);

        // size()
        System.out.println(map.size());

        // keySet()
        System.out.println(map.keySet());

        // values()
        System.out.println(map.values());

        // entrySet()
        for (Map.Entry<Day, String> entry : map.entrySet()) {
            System.out.println(
                entry.getKey() + " = " + entry.getValue()
            );
        }
    }
}


// enum OrderStatus {
//     PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
// }

// public class Main {
//     public static void main(String[] args) {

//         EnumMap<OrderStatus, Integer> orders = new EnumMap<>(OrderStatus.class);

//         orders.put(OrderStatus.PENDING, 50);
//         orders.put(OrderStatus.PROCESSING, 30);
//         orders.put(OrderStatus.SHIPPED, 20);
//         orders.put(OrderStatus.DELIVERED, 100);
//         orders.put(OrderStatus.CANCELLED, 5);

//         for (Map.Entry<OrderStatus, Integer> entry :
//                 orders.entrySet()) {

//             System.out.println(
//                 entry.getKey() + " : " + entry.getValue()
//             );
//         }
//     }
// }