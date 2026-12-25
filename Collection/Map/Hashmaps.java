

import java.util.*;

public class Hashmaps {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // 1. put() - Insert key-value pair
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // 2. get() - Get value using key
        System.out.println(map.get(1));

        // 3. remove() - Remove key
        map.remove(2);

        // 4. containsKey() - Check key
        System.out.println(map.containsKey(1));

        // 5. containsValue() - Check value
        System.out.println(map.containsValue("Java"));

        // 6. size() - Number of entries
        System.out.println(map.size());

        // 7. isEmpty() - Check empty
        System.out.println(map.isEmpty());

        // 8. putIfAbsent() - Insert only if key absent
        map.putIfAbsent(4, "JavaScript");

        // 9. replace() - Replace existing value
        map.replace(1, "Advanced Java");

        // 10. getOrDefault() - Default if key absent
        System.out.println(map.getOrDefault(5, "Not Found"));

        // 11. keySet() - Get all keys
        System.out.println(map.keySet());

        // 12. values() - Get all values
        System.out.println(map.values());

        // 13. entrySet() - Get key-value entries
        System.out.println(map.entrySet());

        // 14. putAll() - Copy another map
        HashMap<Integer, String> second = new HashMap<>();
        second.put(5, "Spring Boot");
        map.putAll(second);

        // 15. forEach() - Iterate
        map.forEach((key, value) ->
            System.out.println(key + " : " + value)
        );

        // 16. computeIfAbsent() - Calculate value if absent
        map.computeIfAbsent(6, key -> "Go");

        // 17. computeIfPresent() - Update if present
        map.computeIfPresent(1,
            (key, value) -> value + " Updated");

        // 18. merge() - Merge values
        map.merge(1, " Developer",
            (oldValue, newValue) -> oldValue + newValue);

        // 19. clear() - Remove all entries
        // map.clear();

        System.out.println(map);
    }
}