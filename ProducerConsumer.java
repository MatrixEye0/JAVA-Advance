class SharedBuffer {

    private int data;
    private boolean available = false;

    // Producer method
    synchronized void produce(int value) throws InterruptedException {
        while (available) {
            System.out.println("Producer waiting...");
            wait();
        }

        data = value;
        available = true;
        System.out.println("Produced: " + data);

        notifyAll();
    }

    // Consumer method
    synchronized void consume() throws InterruptedException {
        while (!available) {
            System.out.println("Consumer waiting...");
            wait();
        }

        System.out.println("Consumed: " + data);
        available = false;

        notifyAll();
    }
}

// Public class name matches file name: ProducerConsumer.java
public class ProducerConsumer {

    public static void main(String[] args) {

        // One shared buffer object for both threads
        SharedBuffer buffer = new SharedBuffer();

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 9; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}