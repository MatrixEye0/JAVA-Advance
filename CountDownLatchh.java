
import java.util.concurrent.*;

public class CountDownLatchh {

    public static void main(String[] args)
            throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(3);

        for (int i = 1; i <= 3; i++) {

            final int workerId = i;

            new Thread(() -> {

                System.out.println("Worker " + workerId + " started");

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Worker " + workerId + " completed");

                latch.countDown();

            }).start();
        }

        System.out.println("Main thread waiting...");

        latch.await();

        System.out.println(
            "All workers completed. Main continues!"
        );
    }
}
