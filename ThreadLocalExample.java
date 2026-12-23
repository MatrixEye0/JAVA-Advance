public class ThreadLocalExample {

    static ThreadLocal<String> user =
        new ThreadLocal<>();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            user.set("Jagjit");

            System.out.println(
                "Thread 1: " + user.get()
            );
        });

        Thread t2 = new Thread(() -> {

            user.set("Rahul");

            System.out.println(
                "Thread 2: " + user.get()
            );
        });

        t1.start();
        t2.start();
    }
}