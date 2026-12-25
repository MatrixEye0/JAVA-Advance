import java.util.concurrent.CopyOnWriteArrayList;

public class copyonwritearraylist {

    public static void main(String[] args)
            throws InterruptedException {

        CopyOnWriteArrayList<Integer> list =
                new CopyOnWriteArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        // Reader Thread
        Thread reader = new Thread(() -> {

            for (Integer value : list) {
                System.out.println("Reading: " + value);

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        // Writer Thread
        Thread writer = new Thread(() -> {

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            list.add(40);

            System.out.println("Added: 40");
        });

        reader.start();
        writer.start();

        reader.join();
        writer.join();

        System.out.println("Final List: " + list);
    }
}