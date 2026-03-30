package com.stockcontrol.model;

import java.time.LocalDate;

/**
 * Representa uma movimentação de estoque (entrada, saída ou transferência).
 */
public class Movement {

    public enum Type {
        ENTRADA, SAIDA, TRANSFERENCIA
    }

    private int id;
    private Type type;
    private int productId;
    private int quantity;
    private LocalDate date;
    private String note;

    // Para ENTRADA e SAIDA
    private int warehouseId;

    // Para TRANSFERENCIA
    private int fromWarehouseId;
    private int toWarehouseId;

    /** Construtor para Entrada ou Saída */
    public Movement(int id, Type type, int warehouseId, int productId, int quantity, LocalDate date, String note) {
        if (type == Type.TRANSFERENCIA) {
            throw new IllegalArgumentException("Use o construtor de transferência para movimentos do tipo TRANSFERENCIA.");
        }
        this.id = id;
        this.type = type;
        this.warehouseId = warehouseId;
        this.productId = productId;
        this.quantity = quantity;
        this.date = date;
        this.note = note;
    }

    /** Construtor para Transferência */
    public Movement(int id, int fromWarehouseId, int toWarehouseId, int productId, int quantity, LocalDate date, String note) {
        this.id = id;
        this.type = Type.TRANSFERENCIA;
        this.fromWarehouseId = fromWarehouseId;
        this.toWarehouseId = toWarehouseId;
        this.productId = productId;
        this.quantity = quantity;
        this.date = date;
        this.note = note;
    }

    public int getId() { return id; }
    public Type getType() { return type; }
    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public LocalDate getDate() { return date; }
    public String getNote() { return note; }
    public int getWarehouseId() { return warehouseId; }
    public int getFromWarehouseId() { return fromWarehouseId; }
    public int getToWarehouseId() { return toWarehouseId; }

    @Override
    public String toString() {
        if (type == Type.TRANSFERENCIA) {
            return String.format("Movement{id=%d, type=TRANSFERENCIA, from=%d, to=%d, product=%d, qty=%d, date=%s}",
                    id, fromWarehouseId, toWarehouseId, productId, quantity, date);
        }
        return String.format("Movement{id=%d, type=%s, warehouse=%d, product=%d, qty=%d, date=%s}",
                id, type, warehouseId, productId, quantity, date);
    }
}
