import java.util.*;

public class FoodService {
    private Map<Integer, Food> foods = new HashMap<>();

    public void addFood(Food food) {
        foods.put(food.getId(), food);
    }

    public Food getFood(int id) {
        return foods.get(id);
    }

    public void listFoods() {
        foods.values().forEach(f ->
            System.out.println(f.getId() + " - " + f.getName() + " R$" + f.getPrice())
        );
    }
}