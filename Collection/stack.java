// - Stack extends Vector.
// - Stack is synchronized because Vector's methods are synchronized.
// - Allows duplicate elements.
// - Allows null values.
// - Follows LIFO.
// - Uses a dynamic array internally.


import java.util.*;

public class stack {

    public static void main(String[] args) {

        // ===================================
        // 1. CREATE STACK
        // ===================================

        Stack<Integer> stack = new Stack<>();

        // ===================================
        // 2. PUSH - INSERT ELEMENTS
        // ===================================

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack: " + stack);

        // ===================================
        // 3. PEEK - VIEW TOP ELEMENT
        // ===================================

        System.out.println("Top: " + stack.peek());

        // ===================================
        // 4. POP - REMOVE TOP ELEMENT
        // ===================================

        System.out.println("Removed: " + stack.pop());

        System.out.println("After pop: " + stack);

        // ===================================
        // 5. EMPTY - CHECK EMPTY STACK
        // ===================================

        System.out.println("Is empty: " + stack.empty());

        // ===================================
        // 6. SEARCH - SEARCH FROM TOP
        // ===================================

        System.out.println("Position: " + stack.search(20));

        // ===================================
        // 7. SIZE - NUMBER OF ELEMENTS
        // ===================================

        System.out.println("Size: " + stack.size());

        // ===================================
        // 8. CONTAINS - CHECK ELEMENT
        // ===================================

        System.out.println(stack.contains(30));

        // ===================================
        // 9. GET - ACCESS USING INDEX
        // ===================================

        System.out.println(stack.get(0));

        // ===================================
        // 10. SET - UPDATE ELEMENT
        // ===================================

        stack.set(0, 100);

        System.out.println(stack);

        // ===================================
        // 11. REMOVE - REMOVE BY INDEX
        // ===================================

        stack.remove(0);

        // ===================================
        // 12. ITERATE STACK
        // ===================================

        // Normal loop: bottom to top
        for (int i = 0; i < stack.size(); i++) {
            System.out.println(stack.get(i));
        }

        // Enhanced for loop: bottom to top
        for (Integer x : stack) {
            System.out.println(x);
        }

        // Iterator: bottom to top
        Iterator<Integer> it = stack.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // ===================================
        // 13. SORT STACK
        // ===================================

        Collections.sort(stack);

        // ===================================
        // 14. REVERSE STACK
        // ===================================

        Collections.reverse(stack);

        // ===================================
        // 15. CLEAR STACK
        // ===================================

        stack.clear();

        System.out.println("Final stack: " + stack);
    }
}
