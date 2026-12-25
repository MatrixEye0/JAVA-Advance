// CopyOnWriteArrayList is a thread-safe implementation of the List interface in Java. It belongs to the java.util.concurrent package.
// It is especially useful in multithreaded applications where multiple threads read a list frequently, but modifications happen rarely.
// CopyOnWriteArrayList solves this problem using a technique called Copy-On-Write (COW).
// Meaning: Whenever a thread modifies the list, Java creates a new copy of the underlying array, makes the modification in that copy, and then publishes the new array.

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;

public class copyonwrite {

    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> iterator = list.iterator();

        // Modify list after creating iterator
        list.add(40);

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Updated List: " + list);
    }
}

// Why didn't the iterator print 40?

// Because the iterator works on a snapshot of the array taken when the iterator was created.

// It does not see later modifications.