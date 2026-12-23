
import java.util.concurrent.*;

public class FutureExample {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        // Submit task runnable ko return kara diya hai, jo ki Future object return karega
        Future<Integer> future = executor.submit(() -> {

            System.out.println("Task is running...");

            Thread.sleep(3000);

            return 100;
        });

        System.out.println("Main thread is working...");

        // Check task status
        System.out.println("Is Done: " + future.isDone());

        Thread.sleep(4000);

        System.out.println("Is Done: " + future.isDone());


        // Get result (waits if necessary)
        Integer result = future.get();

        System.out.println("Result: " + result);

        executor.shutdown();
    }
}
