package com.stockcontrol.service;

import com.stockcontrol.model.Warehouse;
import com.stockcontrol.repository.RepositoryManager;

import java.util.List;
import java.util.Optional;

/**
 * Serviço responsável pelas operações de armazéns.
 * Implementa todas as regras de negócio relacionadas à gestão de armazéns.
 */
public class WarehouseService {

    private final RepositoryManager repo = RepositoryManager.getInstance();

    /**
     * Cria um novo armazém.
     *
     * @param name     Nome do armazém
     * @param location Localização do armazém
     * @param capacity Capacidade máxima em unidades
     * @return O armazém criado
     */
    public Warehouse createWarehouse(String name, String location, int capacity) {
        validateNotBlank(name, "Nome do armazém");
        validateNotBlank(location, "Localização");
        if (capacity <= 0) throw new IllegalArgumentException("Capacidade deve ser maior que zero.");

        return repo.warehouses().save(name.trim(), location.trim(), capacity);
    }

    /**
     * Retorna todos os armazéns cadastrados.
     */
    public List<Warehouse> getAllWarehouses() {
        return repo.warehouses().findAll();
    }

    /**
     * Busca um armazém pelo ID.
     */
    public Optional<Warehouse> getWarehouseById(int id) {
        return repo.warehouses().findById(id);
    }

    /**
     * Atualiza as informações de um armazém existente.
     *
     * @param id          ID do armazém a atualizar
     * @param newName     Novo nome (null para manter o atual)
     * @param newLocation Nova localização (null para manter a atual)
     * @param newCapacity Nova capacidade (-1 para manter a atual)
     * @param active      Novo status de atividade
     * @return O armazém atualizado
     */
    public Warehouse updateWarehouse(int id, String newName, String newLocation, int newCapacity, boolean active) {
        Warehouse warehouse = repo.warehouses().findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Armazém não encontrado com ID: " + id));

        if (newName != null && !newName.isBlank()) warehouse.setName(newName.trim());
        if (newLocation != null && !newLocation.isBlank()) warehouse.setLocation(newLocation.trim());
        if (newCapacity > 0) warehouse.setCapacity(newCapacity);
        warehouse.setActive(active);

        return warehouse;
    }

    /**
     * Exclui um armazém e todo o estoque associado a ele.
     *
     * @param id ID do armazém a excluir
     */
    public void deleteWarehouse(int id) {
        if (!repo.warehouses().findById(id).isPresent()) {
            throw new IllegalArgumentException("Armazém não encontrado com ID: " + id);
        }
        repo.warehouses().delete(id);
        repo.stock().removeByWarehouse(id);
    }

    /**
     * Retorna o total de unidades em estoque em um armazém.
     */
    public int getTotalStockInWarehouse(int warehouseId) {
        return repo.stock().findByWarehouse(warehouseId)
                .stream()
                .mapToInt(s -> s.getQuantity())
                .sum();
    }

    private void validateNotBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " não pode ser vazio.");
        }
    }
}
