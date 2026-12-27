// PriorityBlockingQueue is a thread-safe blocking queue that processes elements according to their priority.
// It uses a heap internally.

import java.util.concurrent.*;

public class PriorityBlockingQueueDemo {

    public static void main(String[] args) {

        PriorityBlockingQueue<Integer> pq =
            new PriorityBlockingQueue<>();

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        while (!pq.isEmpty()) {

            System.out.println(pq.poll());
        }
    }
}