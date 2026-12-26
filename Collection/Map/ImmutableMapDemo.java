// An Immutable Map is a map whose contents cannot be modified after creation.

// Once created, you cannot:
// - Add new key-value pairs.
// - Remove existing entries.
// - Update existing values.
// - Clear the map.
// Example: Think of a country's country-code mapping. Once configured, you may want the mapping to remain unchanged throughout your application.


//create by Map.of() , Map.ofEntries()

// Feature	                            |  Map.of()	                 |  Collections.unmodifiableMap()
//----------------------------------------------------------------------------------------------------
// Modification through returned map    |  Not allowed	             |  Not allowed
// Changes through original map	        |  Not applicable	         |  Reflected if original changes
// Allows null    	                    |  No	                     |  Depends on backing map
// Duplicate keys	                    |  No	                     |  Backing map determines


import java.util.*;

public class ImmutableMapDemo {
    public static void main(String[] args) {

        Map<Integer, String> map = Map.of(
            1, "Java",
            2, "Python",
            3, "JavaScript"
        );

        System.out.println(map);

        // This will throw UnsupportedOperationException
        // map.put(4, "C++");
    }
}