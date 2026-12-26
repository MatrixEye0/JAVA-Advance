// SortedMap is an interface in Java Collection Framework that stores key-value pairs in sorted order of keys.
// It belongs to the java.util package.

// The default implementation is TreeMap.
// A normal HashMap does not guarantee sorted key order.
// But a TreeMap sorts the keys automatically.

// hierarchy of SortedMap interface is as follows:
//              Map (Interface)
//                   |
//               SortedMap
//                   |
//              NavigableMap
//                   |
//                TreeMap

// 4. Important methods of SortedMap
// Method	Purpose
// firstKey()	Returns smallest key
// lastKey()	Returns largest key
// headMap(key)	Returns keys smaller than given key
// tailMap(key)	Returns keys greater than or equal to given key
// subMap(k1, k2)	Returns keys from k1 inclusive to k2 exclusive
// comparator()	Returns comparator used for sorting, or null for natural ordering
// put()	Inserts key-value pair
// get()	Retrieves value
// remove()	Removes entry

import java.util.*;

public class SortedMapDemo {

    public static void main(String[] args) {

        SortedMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Aman");
        map.put(20, "Rahul");
        map.put(30, "Rohit");
        map.put(40, "Karan");
        map.put(50, "Vikas");

        // First key
        System.out.println(map.firstKey());

        // Last key
        System.out.println(map.lastKey());

        // Keys smaller than 30
        System.out.println(map.headMap(30));

        // Keys greater than or equal to 30
        System.out.println(map.tailMap(30));

        // Keys from 20 inclusive to 40 exclusive
        System.out.println(map.subMap(20, 40));
    }
}