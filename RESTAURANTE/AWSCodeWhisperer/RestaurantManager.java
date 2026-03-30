import java.util.ArrayList;
import java.util.List;

public class RestaurantManager {
    private List<Food> menu = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    // --- Cardápio ---
    public Food addFood(String name, double price) {
        Food f = new Food(name, price);
        menu.add(f);
        return f;
    }

    public List<Food> getMenu() { return menu; }

    public Food findFood(int id) {
        return menu.stream().filter(f -> f.getId() == id).findFirst().orElse(null);
    }

    public boolean updateFood(int id, String name, double price) {
        Food f = findFood(id);
        if (f == null) return false;
        f.setName(name);
        f.setPrice(price);
        return true;
    }

    public boolean removeFood(int id) {
        return menu.removeIf(f -> f.getId() == id);
    }

    // --- Pedidos ---
    public Order createOrder(int tableNumber) {
        Order o = new Order(tableNumber);
        orders.add(o);
        return o;
    }

    public List<Order> getOrders() { return orders; }

    public Order findOrder(int id) {
        return orders.stream().filter(o -> o.getId() == id).findFirst().orElse(null);
    }

    public boolean updateOrderStatus(int id, OrderStatus status) {
        Order o = findOrder(id);
        if (o == null) return false;
        o.setStatus(status);
        return true;
    }
}
