import java.util.*;

public class ArrayDeQueue {

    //Because Stack is a legacy class that extends Vector and has synchronized methods. 
    // ArrayDeque generally provides better performance for single-threaded stack operations.

    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();

        dq.offerFirst(10);
        dq.offerLast(20);

        dq.offerFirst(5);
        dq.offerLast(30);

        System.out.println(dq);

        dq.pollFirst();
        dq.pollLast();

        System.out.println(dq);
    }
}