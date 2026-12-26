// ConcurrentSkipListMap is a thread-safe, sorted implementation of the NavigableMap interface.
// It stores key-value pairs in ascending sorted order and allows multiple threads to access and modify the map concurrently.
// It uses a data structure called Skip List.
// A Skip List is a probabilistic data structure that maintains sorted elements using multiple levels of linked lists.

// Suppose you are developing a stock-market application.
// You need:
// - Multiple threads updating stock prices.
// - Sorted stock symbols or IDs.
// - Fast searching.
// - Concurrent access without manually synchronizing the entire map.
// A normal TreeMap is not thread-safe.
// A ConcurrentHashMap is thread-safe but does not maintain sorted key order.

import java.util.concurrent.*;

public class ConcurrentSkipListMapDemo {
    public static void main(String[] args) {

        ConcurrentSkipListMap<Integer, String> map =
                new ConcurrentSkipListMap<>();

        // Insert elements
        map.put(40, "Java");
        map.put(10, "Python");
        map.put(30, "C++");
        map.put(20, "JavaScript");

        // Print map
        System.out.println(map);

        // Get value
        System.out.println(map.get(20));

        // Remove element
        map.remove(30);

        // Check key
        System.out.println(map.containsKey(40));
    }
}

// Feature	                                      TreeMap	       ConcurrentHashMap	ConcurrentSkipListMap
// Thread-safe	                                  No               Yes	                 Yes
// Sorted keys	                                  Yes	           No	                 Yes
// Internal structure                             Red-Black Tree   Hash table	         Skip List
// Null key	Generally                             no	           No	                 No
// Null value	                                  Yes	           No	                 No
// Basic operations	                              O(log n)	       O(1) average	         O(log n) expected
// Concurrent access External synchronization     needed	       Supported	         Supported
// NavigableMap	                                  Yes	           No	                 Yes

// - TreeMap: Sorted data without concurrent access.
// - ConcurrentHashMap: Fast concurrent key-value access without sorted ordering.
// - ConcurrentSkipListMap: Concurrent access with sorted ordering and navigation operations.

// Because ConcurrentSkipListMap implements NavigableMap, it supports methods similar to TreeMap.