package com.stockcontrol.service;

import com.stockcontrol.model.Movement;
import com.stockcontrol.model.StockItem;
import com.stockcontrol.repository.RepositoryManager;

import java.time.LocalDate;
import java.util.List;

/**
 * Serviço responsável por todas as movimentações de estoque:
 * entradas, saídas e transferências entre armazéns.
 */
public class StockService {

    private final RepositoryManager repo = RepositoryManager.getInstance();

    // -------------------------------------------------------------------------
    // ENTRADA DE PRODUTOS
    // -------------------------------------------------------------------------

    /**
     * Registra a entrada de produtos em um armazém específico.
     *
     * @param warehouseId ID do armazém de destino
     * @param productId   ID do produto a ser entrado
     * @param quantity    Quantidade a ser adicionada ao estoque
     * @param date        Data da entrada
     * @param note        Observação (ex: fornecedor, nota fiscal)
     * @return A movimentação registrada
     */
    public Movement registerEntry(int warehouseId, int productId, int quantity, LocalDate date, String note) {
        validateWarehouseAndProduct(warehouseId, productId);
        validateQuantity(quantity);

        StockItem item = repo.stock().getOrCreate(warehouseId, productId);
        item.addQuantity(quantity);

        Movement movement = new Movement(
                repo.movements().nextId(),
                Movement.Type.ENTRADA,
                warehouseId, productId, quantity, date, note
        );
        repo.movements().save(movement);
        return movement;
    }

    // -------------------------------------------------------------------------
    // SAÍDA DE PRODUTOS
    // -------------------------------------------------------------------------

    /**
     * Registra a saída de produtos de um armazém específico.
     *
     * @param warehouseId ID do armazém de origem
     * @param productId   ID do produto a ser retirado
     * @param quantity    Quantidade a ser retirada do estoque
     * @param date        Data da saída
     * @param note        Observação (ex: cliente, pedido, motivo)
     * @return A movimentação registrada
     * @throws IllegalStateException se o estoque for insuficiente
     */
    public Movement registerExit(int warehouseId, int productId, int quantity, LocalDate date, String note) {
        validateWarehouseAndProduct(warehouseId, productId);
        validateQuantity(quantity);

        int available = repo.stock().getQuantity(warehouseId, productId);
        if (quantity > available) {
            throw new IllegalStateException(
                    String.format("Estoque insuficiente. Disponível: %d, solicitado: %d", available, quantity)
            );
        }

        StockItem item = repo.stock().getOrCreate(warehouseId, productId);
        item.removeQuantity(quantity);

        Movement movement = new Movement(
                repo.movements().nextId(),
                Movement.Type.SAIDA,
                warehouseId, productId, quantity, date, note
        );
        repo.movements().save(movement);
        return movement;
    }

    // -------------------------------------------------------------------------
    // TRANSFERÊNCIA DE PRODUTOS
    // -------------------------------------------------------------------------

    /**
     * Transfere produtos de um armazém para outro.
     *
     * @param fromWarehouseId ID do armazém de origem
     * @param toWarehouseId   ID do armazém de destino
     * @param productId       ID do produto a ser transferido
     * @param quantity        Quantidade a ser transferida
     * @param date            Data da transferência
     * @param note            Observação sobre a transferência
     * @return A movimentação registrada
     * @throws IllegalArgumentException se origem e destino forem iguais
     * @throws IllegalStateException    se o estoque na origem for insuficiente
     */
    public Movement transferProduct(int fromWarehouseId, int toWarehouseId, int productId,
                                    int quantity, LocalDate date, String note) {
        if (fromWarehouseId == toWarehouseId) {
            throw new IllegalArgumentException("Armazém de origem e destino não podem ser iguais.");
        }
        validateWarehouseAndProduct(fromWarehouseId, productId);
        validateWarehouse(toWarehouseId);
        validateQuantity(quantity);

        int available = repo.stock().getQuantity(fromWarehouseId, productId);
        if (quantity > available) {
            throw new IllegalStateException(
                    String.format("Estoque insuficiente na origem. Disponível: %d, solicitado: %d", available, quantity)
            );
        }

        // Remove da origem e adiciona no destino atomicamente
        StockItem fromItem = repo.stock().getOrCreate(fromWarehouseId, productId);
        fromItem.removeQuantity(quantity);

        StockItem toItem = repo.stock().getOrCreate(toWarehouseId, productId);
        toItem.addQuantity(quantity);

        Movement movement = new Movement(
                repo.movements().nextId(),
                fromWarehouseId, toWarehouseId, productId, quantity, date, note
        );
        repo.movements().save(movement);
        return movement;
    }

    // -------------------------------------------------------------------------
    // CONSULTAS DE ESTOQUE
    // -------------------------------------------------------------------------

    /**
     * Retorna a quantidade disponível de um produto em um armazém.
     */
    public int getStock(int warehouseId, int productId) {
        return repo.stock().getQuantity(warehouseId, productId);
    }

    /**
     * Retorna todos os itens de estoque de um armazém específico.
     */
    public List<StockItem> getStockByWarehouse(int warehouseId) {
        return repo.stock().findByWarehouse(warehouseId);
    }

    /**
     * Retorna o histórico completo de movimentações.
     */
    public List<Movement> getAllMovements() {
        return repo.movements().findAll();
    }

    /**
     * Retorna apenas as entradas registradas.
     */
    public List<Movement> getEntries() {
        return repo.movements().findByType(Movement.Type.ENTRADA);
    }

    /**
     * Retorna apenas as saídas registradas.
     */
    public List<Movement> getExits() {
        return repo.movements().findByType(Movement.Type.SAIDA);
    }

    /**
     * Retorna apenas as transferências registradas.
     */
    public List<Movement> getTransfers() {
        return repo.movements().findByType(Movement.Type.TRANSFERENCIA);
    }

    /**
     * Retorna as movimentações relacionadas a um armazém específico.
     */
    public List<Movement> getMovementsByWarehouse(int warehouseId) {
        return repo.movements().findByWarehouse(warehouseId);
    }

    // -------------------------------------------------------------------------
    // VALIDAÇÕES PRIVADAS
    // -------------------------------------------------------------------------

    private void validateWarehouseAndProduct(int warehouseId, int productId) {
        validateWarehouse(warehouseId);
        if (!repo.products().findById(productId).isPresent()) {
            throw new IllegalArgumentException("Produto não encontrado com ID: " + productId);
        }
    }

    private void validateWarehouse(int warehouseId) {
        if (!repo.warehouses().findById(warehouseId).isPresent()) {
            throw new IllegalArgumentException("Armazém não encontrado com ID: " + warehouseId);
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
    }
}
