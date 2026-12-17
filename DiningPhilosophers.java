
class Philosopher extends Thread {

    private final int id;
    private final Object firstFork;
    private final Object secondFork;

    Philosopher(int id, Object fork1, Object fork2) {

        this.id = id;

        // Always acquire forks in the same global order
        if (System.identityHashCode(fork1) <
            System.identityHashCode(fork2)) {

            firstFork = fork1;
            secondFork = fork2;

        } else {

            firstFork = fork2;
            secondFork = fork1;
        }
    }

    public void run() {

        try {
            for (int i = 0; i < 3; i++) {

                System.out.println("P" + id + " is thinking");

                Thread.sleep(500);

                synchronized (firstFork) {

                    synchronized (secondFork) {

                        System.out.println(
                            "P" + id + " is eating"
                        );

                        Thread.sleep(500);
                    }
                }

                System.out.println("P" + id + " finished eating");
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class DiningPhilosophers {

    public static void main(String[] args) {

        int n = 5;

        Object[] forks = new Object[n];

        for (int i = 0; i < n; i++) {
            forks[i] = new Object();
        }

        for (int i = 0; i < n; i++) {

            new Philosopher(
                i + 1,
                forks[i],
                forks[(i + 1) % n]
            ).start();
        }
    }
}
