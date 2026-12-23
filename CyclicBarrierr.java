
import java.util.concurrent.*;

public class CyclicBarrierr {

    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(
            3,
            () -> System.out.println(
                "\nAll players completed the round!\n"
            )
        );

        for (int i = 1; i <= 3; i++) {

            final int playerId = i;

            new Thread(() -> {

                try {

                    for (int round = 1; round <= 2; round++) {

                        System.out.println(
                            "Player " + playerId +
                            " playing round " + round
                        );

                        Thread.sleep(
                            (long)(Math.random() * 2000)
                        );

                        System.out.println(
                            "Player " + playerId +
                            " reached barrier"
                        );

                        barrier.await();
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                } catch (BrokenBarrierException e) {

                    System.out.println("Barrier broken!");
                }

            }).start();
        }
    }
}
