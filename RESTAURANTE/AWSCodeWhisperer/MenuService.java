import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MenuService {
    private List<FoodItem> menu = new ArrayList<>();

    public FoodItem addItem(String name, double price) {
        FoodItem item = new FoodItem(name, price);
        menu.add(item);
        System.out.println("Item cadastrado: " + item);
        return item;
    }

    public Optional<FoodItem> findById(int id) {
        return menu.stream().filter(f -> f.getId() == id).findFirst();
    }

    public void listMenu() {
        if (menu.isEmpty()) { System.out.println("Cardápio vazio."); return; }
        System.out.println("===== CARDÁPIO =====");
        menu.forEach(System.out::println);
    }

    public List<FoodItem> getMenu() { return menu; }
}
