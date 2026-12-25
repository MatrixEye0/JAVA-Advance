// Vector is a legacy class in the Java Collection Framework that implements the List interface. internal use arraylist
// Like ArrayList, Vector uses a dynamic array internally, but Vector is synchronized(method is synchronized inbuilt), meaning its individual methods are thread-safe.a

// - Maintains insertion order.
// - Allows duplicate elements.
// - Allows null values.
// - Supports index-based access.
// - Automatically increases capacity.
// - Synchronized methods.
// - Implements the List interface

// No. Vector is not completely thread-safe for compound operations(multiple method do operation on same object).
// Its individual methods are synchronized, but multiple method calls together are not automatically atomic.


import java.util.*;

public class vector {

    public static void main(String[] args) {

        // ==================================
        // 1. CREATING VECTOR
        // ==================================

        Vector<Integer> v = new Vector<>();

        // Vector with initial capacity 20
        Vector<Integer> v2 = new Vector<>(20);

        // Vector with initial capacity 5
        // Capacity increases by 3 when full
        Vector<Integer> v3 = new Vector<>(5, 3);

        // Vector initialized with elements
        Vector<Integer> v4 =
                new Vector<>(Arrays.asList(10, 20, 30));

        // ==================================
        // 2. ADDING ELEMENTS
        // ==================================

        v.add(10);              // Add element at end
        v.add(20);
        v.add(30);

        v.add(1, 15);           // Add at index 1

        v.addElement(40);       // Legacy Vector method

        v.insertElementAt(25, 2);
        // Insert 25 at index 2

        v.addAll(v4);           // Add entire collection

        v.addAll(1, v4);        // Add collection at index 1

        System.out.println("After adding: " + v);

        // ==================================
        // 3. ACCESSING ELEMENTS
        // ==================================

        System.out.println(v.get(0));
        // Get element using index

        System.out.println(v.firstElement());
        // Get first element

        System.out.println(v.lastElement());
        // Get last element

        System.out.println(v.elementAt(1));
        // Get element at index 1

        // ==================================
        // 4. UPDATING ELEMENTS
        // ==================================

        v.set(0, 100);
        // Replace element at index 0

        v.setElementAt(200, 1);
        // Replace element at index 1

        // ==================================
        // 5. REMOVING ELEMENTS
        // ==================================

        v.remove(0);
        // Remove element by index

        v.remove(Integer.valueOf(20));
        // Remove first occurrence of value 20

        v.removeElement(30);
        // Remove first occurrence of 30

        v.removeElementAt(0);
        // Remove element at index 0

        v.removeAllElements();
        // Remove all elements

        // ==================================
        // 6. SEARCHING ELEMENTS
        // ==================================

        Vector<Integer> numbers =
                new Vector<>(Arrays.asList(10, 20, 30, 20, 40));

        System.out.println(numbers.contains(20));
        // Check whether element exists

        System.out.println(numbers.indexOf(20));
        // First occurrence index

        System.out.println(numbers.lastIndexOf(20));
        // Last occurrence index

        System.out.println(numbers.containsAll(v4));
        // Check whether all elements exist

        System.out.println(numbers.indexOf(20, 2));
        // Search 20 starting from index 2

        // ==================================
        // 7. SIZE AND CAPACITY
        // ==================================

        System.out.println(numbers.size());
        // Number of elements

        System.out.println(numbers.capacity());
        // Total internal array capacity

        System.out.println(numbers.isEmpty());
        // Check whether Vector is empty

        numbers.ensureCapacity(100);
        // Ensure capacity is at least 100

        numbers.trimToSize();
        // Reduce capacity to current size

        // ==================================
        // 8. ITERATION
        // ==================================

        // Normal for loop
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }

        // Enhanced for loop
        for (Integer x : numbers) {
            System.out.println(x);
        }

        // Iterator
        Iterator<Integer> it = numbers.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // Enumeration (Legacy)
        Enumeration<Integer> e = numbers.elements();

        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }

        // ListIterator
        ListIterator<Integer> li = numbers.listIterator();

        while (li.hasNext()) {
            System.out.println(li.next());
        }

        // ==================================
        // 9. COLLECTION OPERATIONS
        // ==================================

        numbers.removeIf(n -> n % 2 == 0);
        // Remove even elements

        numbers.replaceAll(n -> n * 2);
        // Multiply every element by 2

        Collections.sort(numbers);
        // Sort ascending

        Collections.reverse(numbers);
        // Reverse order

        // ==================================
        // 10. CONVERSION
        // ==================================

        Object[] arr = numbers.toArray();
        // Convert into Object array

        Integer[] arr2 = numbers.toArray(new Integer[0]);
        // Convert into Integer array

        // ==================================
        // 11. CLONING
        // ==================================

        Vector<Integer> copy =
                (Vector<Integer>) numbers.clone();

        // Creates shallow copy

        // ==================================
        // 12. CLEARING
        // ==================================

        numbers.clear();
        // Remove all elements

        System.out.println(numbers);
    }
}
