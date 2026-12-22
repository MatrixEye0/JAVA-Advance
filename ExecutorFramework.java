import java.util.concurrent.*;

class ExecutorFramework {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 1; i <= 20; i++) {

            int task = i;

            executor.execute(() -> {
                System.out.println("Task " + task + " : " + Thread.currentThread().getName() );
            });
        }

        executor.shutdown();
    }
}