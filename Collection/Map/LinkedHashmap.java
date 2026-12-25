// It stores data in key-value pairs and maintains a predictable iteration order, usually insertion order.
// It is a child class of HashMap and combines:
// 1. Hash table – for fast searching, insertion and deletion.
// 2. Doubly Linked List – for maintaining the order of entries.
// Elements are maintained in the order they were inserted.
// When access order is enabled, the most recently accessed entry moves to the end.

// One powerful feature of LinkedHashMap is removeEldestEntry().
// It allows us to automatically remove the oldest entry when a condition is met.
// This is useful for implementing an LRU Cache.


// Q1.Why is LinkedHashMap slower than HashMap?
// Because LinkedHashMap maintains additional doubly linked list pointers for ordering, which introduces extra memory and processing overhead.

// Q2. Does LinkedHashMap use HashMap internally?
// It extends HashMap and uses its hash-table-based implementation, while maintaining additional linked-list links between entries.

// Q3. Can LinkedHashMap implement an LRU cache?
// Yes. Enable access-order mode and override removeEldestEntry().

// Q4. Which one should you use?
// - Need fast lookup without ordering requirements → HashMap.
// - Need predictable insertion order → LinkedHashMap.
// - Need sorted keys → TreeMap.

import java.util.*;

public class LinkedHashmap {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        // Insert
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // Retrieve
        System.out.println(map.get(1));

        // Check key
        System.out.println(map.containsKey(2));

        // Check value
        System.out.println(map.containsValue("Java"));

        // Update
        map.replace(2, "JavaScript");

        // Default value
        System.out.println(map.getOrDefault(5, "Not Found"));

        // Iterate
        map.forEach((key, value) ->
                System.out.println(key + " : " + value));

        // Remove
        map.remove(3);

        // Size
        System.out.println(map.size());
    }
}