package com.stockcontrol.repository;

import com.stockcontrol.model.Movement;
import com.stockcontrol.model.Product;
import com.stockcontrol.model.StockItem;
import com.stockcontrol.model.Warehouse;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Repositório em memória para Armazéns.
 */
class WarehouseRepository {

    private final List<Warehouse> warehouses = new ArrayList<>();
    private int nextId = 1;

    public Warehouse save(String name, String location, int capacity) {
        Warehouse w = new Warehouse(nextId++, name, location, capacity);
        warehouses.add(w);
        return w;
    }

    public Optional<Warehouse> findById(int id) {
        return warehouses.stream().filter(w -> w.getId() == id).findFirst();
    }

    public List<Warehouse> findAll() {
        return new ArrayList<>(warehouses);
    }

    public boolean delete(int id) {
        return warehouses.removeIf(w -> w.getId() == id);
    }
}

/**
 * Repositório em memória para Produtos.
 */
class ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public Product save(String name, String description, double price, String sku) {
        Product p = new Product(nextId++, name, description, price, sku);
        products.add(p);
        return p;
    }

    public Optional<Product> findById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }

    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    public boolean delete(int id) {
        return products.removeIf(p -> p.getId() == id);
    }
}

/**
 * Repositório em memória para itens de estoque por armazém.
 */
class StockRepository {

    private final List<StockItem> stock = new ArrayList<>();

    public StockItem getOrCreate(int warehouseId, int productId) {
        return stock.stream()
                .filter(s -> s.getWarehouseId() == warehouseId && s.getProductId() == productId)
                .findFirst()
                .orElseGet(() -> {
                    StockItem item = new StockItem(warehouseId, productId, 0);
                    stock.add(item);
                    return item;
                });
    }

    public int getQuantity(int warehouseId, int productId) {
        return stock.stream()
                .filter(s -> s.getWarehouseId() == warehouseId && s.getProductId() == productId)
                .mapToInt(StockItem::getQuantity)
                .findFirst()
                .orElse(0);
    }

    public List<StockItem> findByWarehouse(int warehouseId) {
        return stock.stream()
                .filter(s -> s.getWarehouseId() == warehouseId && s.getQuantity() > 0)
                .collect(Collectors.toList());
    }

    public List<StockItem> findAll() {
        return new ArrayList<>(stock);
    }

    public void removeByWarehouse(int warehouseId) {
        stock.removeIf(s -> s.getWarehouseId() == warehouseId);
    }

    public void removeByProduct(int productId) {
        stock.removeIf(s -> s.getProductId() == productId);
    }
}

/**
 * Repositório em memória para Movimentações.
 */
class MovementRepository {

    private final List<Movement> movements = new ArrayList<>();
    private int nextId = 1;

    public int nextId() { return nextId++; }

    public void save(Movement movement) {
        movements.add(movement);
    }

    public List<Movement> findAll() {
        return new ArrayList<>(movements);
    }

    public List<Movement> findByType(Movement.Type type) {
        return movements.stream()
                .filter(m -> m.getType() == type)
                .collect(Collectors.toList());
    }

    public List<Movement> findByWarehouse(int warehouseId) {
        return movements.stream()
                .filter(m -> m.getWarehouseId() == warehouseId ||
                        m.getFromWarehouseId() == warehouseId ||
                        m.getToWarehouseId() == warehouseId)
                .collect(Collectors.toList());
    }
}

/**
 * Ponto de acesso centralizado a todos os repositórios.
 */
public class RepositoryManager {

    private static RepositoryManager instance;

    private final WarehouseRepository warehouseRepository = new WarehouseRepository();
    private final ProductRepository productRepository = new ProductRepository();
    private final StockRepository stockRepository = new StockRepository();
    private final MovementRepository movementRepository = new MovementRepository();

    private RepositoryManager() {}

    public static RepositoryManager getInstance() {
        if (instance == null) instance = new RepositoryManager();
        return instance;
    }

    public WarehouseRepository warehouses() { return warehouseRepository; }
    public ProductRepository products() { return productRepository; }
    public StockRepository stock() { return stockRepository; }
    public MovementRepository movements() { return movementRepository; }
}
