import java.util.concurrent.*;

class Task {

    int priority;
    String name;

    Task(int priority, String name) {
        this.priority = priority;
        this.name = name;
    }
}

public class CustomPriorityLock {

    public static void main(String[] args) {

    PriorityBlockingQueue<Task> queue =new PriorityBlockingQueue<>(10,(a, b) -> Integer.compare(a.priority, b.priority));

        queue.offer(new Task(3, "Low"));
        queue.offer(new Task(1, "High"));
        queue.offer(new Task(2, "Medium"));

        while (!queue.isEmpty()) {

            Task task = queue.poll();

            System.out.println(
                task.name + " " + task.priority
            );
        }
    }
}