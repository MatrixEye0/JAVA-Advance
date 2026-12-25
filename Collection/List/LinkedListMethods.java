// LinkedList is a class in the Java Collection Framework that implements both the List and Deque interfaces.
// Unlike ArrayList, which uses a dynamic array, LinkedList uses a doubly linked list internally.
// It is useful when you need operations at both ends of a collection, queue/deque behaviour, or frequent insertions and deletions when you already have the relevant node or iterator position.

import java.util.LinkedList;

public class LinkedListMethods {

    public static void main(String[] args) {

        // Empty LinkedList
        LinkedList<Integer> list = new LinkedList<>();

        // LinkedList with initial elements
        LinkedList<Integer> list2 =
                new LinkedList<>(java.util.Arrays.asList(10, 20, 30));

        System.out.println(list2);
    }
}