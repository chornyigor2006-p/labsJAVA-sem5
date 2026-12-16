import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BankTest {
    public static void main(String[] args) throws InterruptedException {
        final int ACCOUNTS_COUNT = 200;
        final int THREADS_COUNT = 5000;
        final int MAX_INITIAL_BALANCE = 10_000;

        Bank bank = new Bank();
        List<Account> accounts = new ArrayList<>(ACCOUNTS_COUNT);
        Random random = new Random();

        for (int i = 0; i < ACCOUNTS_COUNT; i++) {
            accounts.add(new Account(i, random.nextInt(MAX_INITIAL_BALANCE + 1)));
        }

        long initialTotalBalance = calculateTotalBalance(accounts);
        System.out.println("Початкова сума в банку: " + initialTotalBalance);

        ExecutorService executor = Executors.newFixedThreadPool(100); 
        for (int i = 0; i < THREADS_COUNT; i++) {
            executor.submit(() -> {
                Account from = accounts.get(random.nextInt(ACCOUNTS_COUNT));
                Account to = accounts.get(random.nextInt(ACCOUNTS_COUNT));
                int amount = random.nextInt(500) + 1; 
                bank.transfer(from, to, amount);
            });
        }

        executor.shutdown();
        boolean finished = executor.awaitTermination(1, TimeUnit.MINUTES);

        if (!finished) {
            System.err.println("Час очікування вичерпано!");
            return;
        }

        long finalTotalBalance = calculateTotalBalance(accounts);
        boolean hasNegativeBalance = accounts.stream().anyMatch(acc -> acc.getBalance() < 0);

        System.out.println("Кінцева сума в банку:   " + finalTotalBalance);
        System.out.println("Чи є від'ємні баланси:  " + hasNegativeBalance);
        System.out.println("Баланс зійшовся:        " + (initialTotalBalance == finalTotalBalance));
    }

    private static long calculateTotalBalance(List<Account> accounts) {
        long sum = 0;
        for (Account account : accounts) {
            sum += account.getBalance();
        }
        return sum;
    }
}