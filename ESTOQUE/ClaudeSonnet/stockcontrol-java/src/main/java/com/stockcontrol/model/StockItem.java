package com.stockcontrol.model;

/**
 * Representa a quantidade de um produto em um armazém específico.
 */
public class StockItem {

    private int warehouseId;
    private int productId;
    private int quantity;

    public StockItem(int warehouseId, int productId, int quantity) {
        this.warehouseId = warehouseId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getWarehouseId() { return warehouseId; }
    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }

    public void addQuantity(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        this.quantity += qty;
    }

    public void removeQuantity(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        if (qty > this.quantity) throw new IllegalStateException("Estoque insuficiente. Disponível: " + this.quantity);
        this.quantity -= qty;
    }

    @Override
    public String toString() {
        return String.format("StockItem{warehouseId=%d, productId=%d, quantity=%d}",
                warehouseId, productId, quantity);
    }
}
