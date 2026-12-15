import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Task3_1 {

    private static String fetchPrice(String shopName) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return shopName + " price is " + (shopName.length() * 100);
    }

    public static void main(String[] args) {
        List<String> shops = Arrays.asList(
                "Rozetka", "Comfy", "Foxtrot", "Allo",
                "Citrus", "Moyo", "Eldorado", "Brain"
        );

        long startSeq = System.nanoTime();
        List<String> seqResults = shops.stream()
                .map(Task3_1::fetchPrice)
                .collect(Collectors.toList());
        long timeSeq = (System.nanoTime() - startSeq) / 1_000_000;
        System.out.println("1. Sequential stream час: " + timeSeq + " мс");

        long startPar = System.nanoTime();
        List<String> parResults = shops.parallelStream()
                .map(Task3_1::fetchPrice)
                .collect(Collectors.toList());
        long timePar = (System.nanoTime() - startPar) / 1_000_000;
        System.out.println("2. Parallel stream час:   " + timePar + " мс");

        ExecutorService executor = Executors.newFixedThreadPool(Math.min(shops.size(), 100));
        long startCF = System.nanoTime();

        List<CompletableFuture<String>> futures = shops.stream()
                .map(shop -> CompletableFuture.supplyAsync(() -> fetchPrice(shop), executor))
                .collect(Collectors.toList());

        List<String> cfResults = futures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());

        long timeCF = (System.nanoTime() - startCF) / 1_000_000;
        System.out.println("3. CompletableFuture час: " + timeCF + " мс");

        executor.shutdown();
    }
}
