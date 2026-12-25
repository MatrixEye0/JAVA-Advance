
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class ArrayLists {

    public static void main(String[] args) {

        // =========================================
        // 1. CREATING AN ARRAYLIST -> not thread safe 2 thread accessing at same time but this solve in vector ( vector only handle one lock for multiple thread we need user definr lock)
        // =========================================

        // Empty ArrayList -> default capacity 10 
        ArrayList<Integer> list = new ArrayList<>();

        // ArrayList with initial capacity 20
        ArrayList<Integer> list2 = new ArrayList<>(20);

        // ArrayList initialized with elements
        ArrayList<Integer> list3 =  new ArrayList<>(Arrays.asList(10, 20, 30, 40));

        // =========================================
        // 2. ADDING ELEMENTS
        // =========================================

        list.add(10);          // Add element at the end
        list.add(20);
        list.add(30);

        list.add(1, 15);        // Add 15 at index 1

        // Add all elements from another collection
        list.addAll(list3);

        // Add all elements starting at a particular index
        list.addAll(2, list3);

        System.out.println("After adding: " + list);

        // =========================================
        // 3. ACCESSING ELEMENTS
        // =========================================

        System.out.println(list.get(0));       // Get element at index 0

        System.out.println(list.getFirst());   // Get first element (Java 21+)

        System.out.println(list.getLast());    // Get last element (Java 21+)

        // =========================================
        // 4. UPDATING ELEMENTS
        // =========================================

        list.set(0, 100);       // Replace element at index 0 with 100

        System.out.println("Updated: " + list);

        // =========================================
        // 5. REMOVING ELEMENTS
        // =========================================

        list.remove(0);         // Remove element using index

        list.remove(Integer.valueOf(20));
        // Remove the first occurrence of value 20

        list.removeFirst();     // Remove first element (Java 21+)

        list.removeLast();      // Remove last element (Java 21+)

        // Remove all elements that exist in list3
        list.removeAll(list3);

        // Remove elements that satisfy a condition
        list.removeIf(n -> n % 2 == 0);
        // Removes all even numbers

        // Remove all elements
        // list.clear();

        // =========================================
        // 6. SEARCHING ELEMENTS
        // =========================================

        ArrayList<Integer> numbers =
                new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40));

        System.out.println(numbers.contains(20));
        // Check whether 20 exists

        System.out.println(numbers.indexOf(20));
        // First occurrence index of 20

        System.out.println(numbers.lastIndexOf(20));
        // Last occurrence index of 20

        System.out.println(numbers.containsAll(list3));
        // Check whether all elements of list3 exist

        // =========================================
        // 7. SIZE AND CAPACITY RELATED METHODS
        // =========================================

        System.out.println(numbers.size());
        // Number of elements in ArrayList

        System.out.println(numbers.isEmpty());
        // Check whether ArrayList is empty

        numbers.ensureCapacity(100);
        // Ensure internal capacity is at least 100

        numbers.trimToSize();
        // Reduce internal capacity to current size

        // =========================================
        // 8. ITERATING ARRAYLIST
        // =========================================

        // Normal for loop
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }

        // Enhanced for loop
        for (Integer value : numbers) {
            System.out.println(value);
        }

        // Iterator
        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // forEach with lambda
        numbers.forEach(n -> System.out.println(n));

        // =========================================
        // 9. CONVERTING ARRAYLIST
        // =========================================

        // Convert ArrayList into Object array
        Object[] arr = numbers.toArray();

        // Convert ArrayList into Integer array
        Integer[] intArr = numbers.toArray(new Integer[0]);

        // Convert ArrayList into immutable List
        List<Integer> immutableList = List.copyOf(numbers);

        // =========================================
        // 10. SORTING AND REVERSING
        // =========================================

        Collections.sort(numbers);
        // Sort in ascending order

        Collections.sort(numbers, Collections.reverseOrder());
        // Sort in descending order

        Collections.reverse(numbers);
        // Reverse element order

        // =========================================
        // 11. SUBLIST
        // =========================================

        List<Integer> sub = numbers.subList(1, 3);
        // Elements from index 1 to index 2
        // Ending index 3 is excluded

        System.out.println(sub);

        // =========================================
        // 12. CLONING
        // =========================================

        ArrayList<Integer> copy =
                (ArrayList<Integer>) numbers.clone();

        // Creates a shallow copy of the ArrayList

        System.out.println("Original: " + numbers);
        System.out.println("Copy: " + copy);

        // =========================================
        // 13. EQUALITY
        // =========================================

        System.out.println(numbers.equals(copy));
        // Checks whether both lists contain the same
        // elements in the same order

    }
}
