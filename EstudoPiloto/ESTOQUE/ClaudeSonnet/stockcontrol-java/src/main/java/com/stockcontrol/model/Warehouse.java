package com.stockcontrol.model;

/**
 * Representa um armazém no sistema de controle de estoque.
 */
public class Warehouse {

    private int id;
    private String name;
    private String location;
    private int capacity;
    private boolean active;

    public Warehouse(int id, String name, String location, int capacity) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.active = true;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return String.format("Warehouse{id=%d, name='%s', location='%s', capacity=%d, active=%b}",
                id, name, location, capacity, active);
    }
}
