import java.util.*;

public class QueueExample {

    public static void main(String[] args) {

        // Creating Queue
        Queue<Integer> queue = new LinkedList<>();

        // Insertion
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Queue: " + queue);

        // Access front element
        System.out.println("Front: " + queue.peek());

        // Remove front element
        System.out.println("Removed: " + queue.poll());

        // Iterate Queue
        for (Integer element : queue) {
            System.out.println(element);
        }

        // Size
        System.out.println("Size: " + queue.size());

        // Check empty
        System.out.println("Empty: " + queue.isEmpty());
    }
}