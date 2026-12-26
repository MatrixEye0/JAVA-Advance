// NavigableMap is an interface in Java Collection Framework that extends SortedMap and provides navigation methods to find keys based on their nearest values.

// In simple words:

// NavigableMap helps you find:
// - Just smaller key.
// - Just greater key.
// - Smaller or equal key.
// - Greater or equal key.
// - First and last entries.
// - Reverse-order view of the map.

import java.util.*;

public class NavigableMapDemo {

    public static void main(String[] args) {

        NavigableMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Aman");
        map.put(20, "Rahul");
        map.put(30, "Rohit");
        map.put(40, "Karan");
        map.put(50, "Vikas");

        // Navigation methods
        System.out.println("Lower: " + map.lowerKey(30));
        System.out.println("Higher: " + map.higherKey(30));

        System.out.println("Floor: " + map.floorKey(30));
        System.out.println("Ceiling: " + map.ceilingKey(35));

        // Entry methods
        System.out.println("First: " + map.firstEntry());
        System.out.println("Last: " + map.lastEntry());

        // Descending order
        System.out.println("Reverse: " + map.descendingMap());

        // Remove first entry
        System.out.println("Removed: " + map.pollFirstEntry());

        System.out.println("Final Map: " + map);
    }
}