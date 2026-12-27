import java.util.concurrent.*;

public class ConcurrentLinkedQueueExample {

    public static void main(String[] args) {

        ConcurrentLinkedQueue<Integer> q = new ConcurrentLinkedQueue<>();

        q.offer(10);
        q.offer(20);

        System.out.println(q.poll());
    }
}