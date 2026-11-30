import java.util.Arrays;
import java.util.Scanner;

public class MaxOnesPrime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть натуральне число n: ");
        
        if (!scanner.hasNextInt()) {
            System.out.println("Помилка: потрібно ввести ціле число.");
            return;
        }
        
        int n = scanner.nextInt();
        
        if (n < 2) {
            System.out.println("Простих чисел, що не перевищують " + n + ", не існує.");
            return;
        }

        int resultPrime = findPrimeWithMaxOnes(n);
        
        System.out.println("Шукане просте число: " + resultPrime);
        System.out.println("Двійковий запис: " + Integer.toBinaryString(resultPrime));
        System.out.println("Кількість одиниць: " + Integer.bitCount(resultPrime));
    }

    public static int findPrimeWithMaxOnes(int n) {
        // решето ератосфена
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // щукаю просте число з максимальною кількістю одиниць у бінарному вигляді
        int maxOnes = -1;
        int bestPrime = -1;

        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                int onesCount = Integer.bitCount(i);
                if (onesCount > maxOnes) {
                    maxOnes = onesCount;
                    bestPrime = i;
                }
            }
        }

        return bestPrime;
    }
}