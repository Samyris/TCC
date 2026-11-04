package com.stockcontrol.model;

/**
 * Representa um produto no sistema de controle de estoque.
 */
public class Product {

    private int id;
    private String name;
    private String description;
    private double price;
    private String sku;

    public Product(int id, String name, String description, double price, String sku) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.sku = sku;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    @Override
    public String toString() {
        return String.format("Product{id=%d, sku='%s', name='%s', price=R$%.2f}",
                id, sku, name, price);
    }
}
