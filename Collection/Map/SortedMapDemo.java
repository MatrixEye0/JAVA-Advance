// 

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