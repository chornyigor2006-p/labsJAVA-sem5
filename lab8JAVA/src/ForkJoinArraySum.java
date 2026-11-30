import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinArraySum {

    private static final int ARRAY_SIZE = 1_000_000;
    private static final int THRESHOLD = 20;

    public static void main(String[] args) {
        int[] array = new int[ARRAY_SIZE];
        Random random = new Random();
        long expectedSum = 0;

        for (int i = 0; i < ARRAY_SIZE; i++) {
            array[i] = random.nextInt(101); 
            expectedSum += array[i];        
        }

        try (ForkJoinPool pool = new ForkJoinPool()) {
            ArraySumTask rootTask = new ArraySumTask(array, 0, array.length);
            long forkJoinSum = pool.invoke(rootTask);

            System.out.println("Сума (ForkJoin):    " + forkJoinSum);
            System.out.println("Сума (послідовно):  " + expectedSum);
            System.out.println("Результати збігаються: " + (forkJoinSum == expectedSum));
        }
    }

    static class ArraySumTask extends RecursiveTask<Long> {
        private final int[] array;
        private final int start;
        private final int end;

        public ArraySumTask(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            int length = end - start;

            if (length < THRESHOLD) {
                long sum = 0;
                for (int i = start; i < end; i++) {
                    sum += array[i];
                }
                return sum;
            }

            int mid = start + length / 2;
            ArraySumTask leftTask = new ArraySumTask(array, start, mid);
            ArraySumTask rightTask = new ArraySumTask(array, mid, end);

            leftTask.fork();

            long rightResult = rightTask.compute();

            long leftResult = leftTask.join();

            return leftResult + rightResult;
        }
    }
}