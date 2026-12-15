import java.util.List;
import java.util.stream.Collectors;

class Item {
    private final String name;
    private final double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Order {
    private final List<Item> items;

    public Order(List<Item> items) {
        this.items = items;
    }

    public List<Item> getItems() {
        return items;
    }
}

class Customer {
    private final String name;
    private final String city;
    private final List<Order> orders;

    public Customer(String name, String city, List<Order> orders) {
        this.name = name;
        this.city = city;
        this.orders = orders;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public List<Order> getOrders() {
        return orders;
    }
}

public class task2_2_src {

    public List<String> getOrderedItemNamesByCity(List<Customer> customers, String city) {
        return customers.stream()
                .filter(c -> city.equals(c.getCity()))
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getItems().stream())
                .map(Item::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    public double getTotalOrdersPrice(List<Customer> customers) {
        return customers.stream()
                .flatMap(c -> c.getOrders().stream())
                .flatMap(o -> o.getItems().stream())
                .mapToDouble(Item::getPrice)
                .sum();
    }
}
