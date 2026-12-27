// LinkedBlockingQueue is a thread-safe blocking queue based on linked nodes.
// Unlike ArrayBlockingQueue, its capacity can be specified or left at its default maximum. have defaiult capacity and not fixed capacity

// ArrayBlockingQueue: Single lock 

// LinkedBlockingQueue: Two locks
// It uses two separate locks:
// - putLock → Producer operations.
// - takeLock → Consumer operations.

// LinkedBlockingQueue also coordinates the locks when the queue transitions between empty and non-empty or full and non-full states.

import java.util.concurrent.*;

public class LinkedBlockingQueueDemo {

    public static void main(String[] args) throws Exception {

        LinkedBlockingQueue<Integer> queue = new LinkedBlockingQueue<>(3);

        queue.put(10);
        queue.put(20);
        queue.put(30);

        System.out.println(queue);

        System.out.println(queue.take());

        queue.put(40);

        System.out.println(queue);
    }
}