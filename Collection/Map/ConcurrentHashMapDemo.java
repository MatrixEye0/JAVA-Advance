// Hashtable is a legacy class in Java Collection Framework that stores data in key-value pairs using a hash table.
// It belongs to the java.util package.

// Its main features:
// - Stores data as key-value pairs.
// - Synchronized (thread-safe for individual operations).
// - Does not allow null keys.
// - Does not allow null values.
// - Does not guarantee insertion or sorted order.

// It allows multiple threads to work concurrently with much less contention than Hashtable.
// Modern Java ConcurrentHashMap uses techniques including CAS and synchronized operations on individual bins when needed. 
// It does not simply lock the entire map for every operation.

// Hashtable handles collisions using linked-list chaining.
// Unlike modern HashMap, Hashtable does not use tree bins for collision-heavy buckets.

// ConcurrentHashMap is a thread-safe implementation of the Map interface in Java. 
// It allows multiple threads to read and update a map concurrently without corrupting the data.
// It belongs to the java.util.concurrent package.

// It does not allow null keys or null values.
// Why?
// Because get(key) returning null can unambiguously mean that the key is absent. 
// If null values were allowed, it would be difficult to distinguish an absent key from a key mapped to null.

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> map =
                new ConcurrentHashMap<>();

        // Add elements
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "JavaScript");

        // Access element
        System.out.println(map.get(1));

        // Update element
        map.put(1, "Spring Boot");

        // Remove element
        map.remove(2);

        // Check key
        System.out.println(map.containsKey(3));

        // Iterate
        map.forEach((key, value) ->
                System.out.println(key + " : " + value));
    }
}