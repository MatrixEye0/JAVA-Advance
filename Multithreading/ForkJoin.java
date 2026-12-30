
import java.util.concurrent.*;

class SumTask extends RecursiveTask<Integer> {

    int start;
    int end;

    SumTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {

        // Base condition
        if (end - start <= 2) {

            int sum = 0;

            for (int i = start; i <= end; i++) {
                sum += i;
            }

            return sum;
        }

        // Divide task
        int mid = (start + end) / 2;

        SumTask left =
            new SumTask(start, mid);

        SumTask right =
            new SumTask(mid + 1, end);

        // Fork left task
        left.fork();

        // Execute right task
        int rightResult = right.compute();

        // Join left task
        int leftResult = left.join();

        // Combine results
        return leftResult + rightResult;
    }
}

public class ForkJoin {

    public static void main(String[] args) {

        ForkJoinPool pool =
            new ForkJoinPool();

        SumTask task =
            new SumTask(2, 67);

        int result = pool.invoke(task);

        System.out.println("Sum: " + result);

        pool.shutdown();
    }
}


// - ForkJoinPool manages multiple worker threads.
// - It is designed for parallel task execution.
// - It uses work stealing to balance workload.
// - By default, parallelism is based on available processors.
