import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class task2_2_test {

    public static void main(String[] args) {
        testGetOrderedItemNamesByCity();
        testGetTotalOrdersPrice();
        testEmptyOrders();

        System.out.println("Усі тести для task2_2 успішно пройдені без помилок!");
    }

    private static void testGetOrderedItemNamesByCity() {
        Item laptop = new Item("Laptop", 1200.0);
        Item mouse = new Item("Mouse", 25.0);
        Item keyboard = new Item("Keyboard", 75.0);

        Customer c1 = new Customer("Олена", "Київ", Arrays.asList(
                new Order(Arrays.asList(laptop, mouse)),
                new Order(Arrays.asList(mouse))
        ));
        Customer c2 = new Customer("Максим", "Львів", Arrays.asList(
                new Order(Arrays.asList(keyboard))
        ));

        task2_2_src service = new task2_2_src();
        List<String> actual = service.getOrderedItemNamesByCity(Arrays.asList(c1, c2), "Київ");
        List<String> expected = Arrays.asList("Laptop", "Mouse");

        if (!expected.equals(actual)) {
            throw new AssertionError("Помилка в testGetOrderedItemNamesByCity: очікувалось " + expected + ", отримано " + actual);
        }
        System.out.println("[PASS] testGetOrderedItemNamesByCity");
    }

    private static void testGetTotalOrdersPrice() {
        Item laptop = new Item("Laptop", 1200.0);
        Item mouse = new Item("Mouse", 25.0);
        Item keyboard = new Item("Keyboard", 75.0);

        Customer c1 = new Customer("Олена", "Київ", Arrays.asList(
                new Order(Arrays.asList(laptop, mouse))
        ));
        Customer c2 = new Customer("Максим", "Львів", Arrays.asList(
                new Order(Arrays.asList(keyboard))
        ));

        task2_2_src service = new task2_2_src();
        double actual = service.getTotalOrdersPrice(Arrays.asList(c1, c2));
        double expected = 1300.0;

        if (Math.abs(expected - actual) > 0.001) {
            throw new AssertionError("Помилка в testGetTotalOrdersPrice: очікувалось " + expected + ", отримано " + actual);
        }
        System.out.println("[PASS] testGetTotalOrdersPrice");
    }

    private static void testEmptyOrders() {
        Customer c1 = new Customer("Ігор", "Ірпінь", Collections.emptyList());
        task2_2_src service = new task2_2_src();

        List<String> items = service.getOrderedItemNamesByCity(Collections.singletonList(c1), "Ірпінь");
        double total = service.getTotalOrdersPrice(Collections.singletonList(c1));

        if (!items.isEmpty() || total != 0.0) {
            throw new AssertionError("Помилка в testEmptyOrders: для порожніх замовлень має бути 0");
        }
        System.out.println("[PASS] testEmptyOrders");
    }
}
