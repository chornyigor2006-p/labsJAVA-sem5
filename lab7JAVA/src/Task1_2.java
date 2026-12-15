import java.util.stream.LongStream;

public class Task1_2 {

    public static long factorialOption1(int n) {
        if (n < 0) throw new IllegalArgumentException("n має бути >= 0");
        if (n == 0) return 1L;

        return LongStream.iterate(1, i -> i + 1)
                         .limit(n)
                         .reduce(1L, (a, b) -> a * b);
    }

    public static long factorialOption2(int n) {
        if (n < 0) throw new IllegalArgumentException("n має бути >= 0");
        
        return LongStream.rangeClosed(1, n)
                         .reduce(1L, (a, b) -> a * b);
    }

    public static void main(String[] args) {
        System.out.println("Option 1 (5!): " + factorialOption1(5)); // 120
        System.out.println("Option 2 (5!): " + factorialOption2(5)); // 120
        System.out.println("Option 2 (0!): " + factorialOption2(0)); // 1
    }
}
