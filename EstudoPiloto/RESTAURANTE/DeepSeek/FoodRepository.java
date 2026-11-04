import java.util.*;

public class FoodRepository {
    private Map<Integer, FoodItem> foods;
    private int nextId;
    
    public FoodRepository() {
        this.foods = new HashMap<>();
        this.nextId = 1;
        initializeDefaultFoods();
    }
    
    private void initializeDefaultFoods() {
        addFood(new FoodItem(nextId++, "Hambúrguer Simples", "Pão, hambúrguer, alface e tomate", 25.90, "Lanches"));
        addFood(new FoodItem(nextId++, "Pizza Margherita", "Molho, mussarela, tomate e manjericão", 45.90, "Pizzas"));
        addFood(new FoodItem(nextId++, "Salada Caesar", "Alface, frango, parmesão e molho caesar", 32.90, "Saladas"));
        addFood(new FoodItem(nextId++, "Refrigerante", "Lata 350ml", 6.90, "Bebidas"));
        addFood(new FoodItem(nextId++, "Suco Natural", "Laranja, limão ou manga", 8.90, "Bebidas"));
        addFood(new FoodItem(nextId++, "Macarrão à Bolonhesa", "Macarrão com molho de carne", 38.90, "Massas"));
        addFood(new FoodItem(nextId++, "Filé à Parmegiana", "Filé mignon com queijo e molho", 52.90, "Carnes"));
    }
    
    public void addFood(FoodItem food) {
        foods.put(food.getId(), food);
    }
    
    public FoodItem getFood(int id) {
        return foods.get(id);
    }
    
    public List<FoodItem> getAllFoods() {
        return new ArrayList<>(foods.values());
    }
    
    public List<FoodItem> searchByName(String name) {
        return foods.values().stream()
            .filter(food -> food.getName().toLowerCase().contains(name.toLowerCase()))
            .toList();
    }
    
    public void updateFood(FoodItem food) {
        foods.put(food.getId(), food);
    }
    
    public void deleteFood(int id) {
        foods.remove(id);
    }
    
    public boolean exists(int id) {
        return foods.containsKey(id);
    }
}