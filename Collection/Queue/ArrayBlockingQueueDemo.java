// ArrayBlockingQueue is a thread-safe, bounded blocking queue implemented using an array.
// It follows FIFO order.
// Bounded means: You must specify the maximum capacity when creating it.
// If the queue is full, put() waits until another thread removes an element.
// If the queue is empty, take() waits until another thread inserts an element.

import java.util.concurrent.*;

public class ArrayBlockingQueueDemo {

    public static void main(String[] args) throws Exception {

        // Maximum capacity = 3
        ArrayBlockingQueue<Integer> queue =
            new ArrayBlockingQueue<>(3);

        queue.put(10);
        queue.put(20);
        queue.put(30);

        System.out.println(queue);

        // Queue is full.
        // put(40) would block until space is available.

        System.out.println(queue.take()); // 10

        queue.put(40);

        System.out.println(queue);
    }
}