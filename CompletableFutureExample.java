
import java.util.concurrent.*;

public class CompletableFutureExample {

    public static void main(String[] args) throws Exception {

        CompletableFuture<Integer> future =
            CompletableFuture.supplyAsync(() -> {

                System.out.println("Task running...");

                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(e);
                }

                return 81;
            }).thenApply(result-> result*79); // yaha is keyword ki help se chaining kar sakte hai, aur result ko modify kar sakte hai

        System.out.println("Main thread working...");

        System.out.println("Is Done: " + future.isDone());

        future.thenAccept(result -> {
            System.out.println("Result: " + result);
        });

        // Keep main alive for demonstration
        Thread.sleep(4000);

        System.out.println("Is Done: " + future.isDone());
    }
}
