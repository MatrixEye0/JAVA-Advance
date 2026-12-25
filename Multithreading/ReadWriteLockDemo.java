
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {

    private int data = 10;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    // Read operation
    void readData() {

        lock.readLock().lock();

        try {
            System.out.println(Thread.currentThread().getName()  + " Reading: " + data );

        } finally {
            lock.readLock().unlock();
        }
    }

    // Write operation
    void writeData(int value) {

        lock.writeLock().lock();

        try {
            System.out.println(Thread.currentThread().getName()  + " Writing: " + value );

            data = value;

        } finally {
            lock.writeLock().unlock();
        }
    }
}

public class ReadWriteLockDemo {

    public static void main(String[] args) {

        SharedData obj = new SharedData();

        Thread t1 = new Thread(
            () -> obj.readData(), "Reader-1"
        );

        Thread t2 = new Thread(
            () -> obj.readData(), "Reader-2"
        );

        Thread t3 = new Thread(
            () -> obj.writeData(50), "Writer-1"
        );

        t1.start();
        t2.start();
        t3.start();
    }
}
