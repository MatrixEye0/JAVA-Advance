public class VirtualThreadExample {

    public static void main(String[] args)
            throws InterruptedException {

        try (var executor =
                 java.util.concurrent.Executors
                     .newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 10000; i++) {

                int taskId = i;

                executor.submit(() -> {

                    try {
                        Thread.sleep(1000);

                        System.out.println(
                            "Task " + taskId +
                            " completed"
                        );

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    return null;
                });
            }
        }

        System.out.println("All tasks completed!");
    }
}