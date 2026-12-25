
class DeadlockSolution {

    public static void main(String[] args) {

        final Object resource1 = new Object();
        final Object resource2 = new Object();

        // Thread 1
        Thread t1 = new Thread(() -> {

            synchronized (resource1) {

                System.out.println("Thread 1 locked Resource 1");

                synchronized (resource2) {

                    System.out.println("Thread 1 locked Resource 2");

                    System.out.println("Thread 1 is working...");
                }
            }
        });

        // Thread 2
        Thread t2 = new Thread(() -> {

            synchronized (resource1) {

                System.out.println("Thread 2 locked Resource 1");

                synchronized (resource2) {

                    System.out.println("Thread 2 locked Resource 2");

                    System.out.println("Thread 2 is working...");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
