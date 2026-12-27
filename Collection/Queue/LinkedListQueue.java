import java.util.*;

public class LinkedListQueue {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        // Insert elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println(queue);

        // Remove front element
        System.out.println(queue.poll()); // 10

        // View front element
        System.out.println(queue.peek()); // 20

        System.out.println(queue);
    }
}