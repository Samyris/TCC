package com.stockcontrol.service;

import com.stockcontrol.model.Product;
import com.stockcontrol.repository.RepositoryManager;

import java.util.List;
import java.util.Optional;

/**
 * Serviço responsável pelas operações de produtos.
 * Implementa todas as regras de negócio relacionadas à gestão de produtos.
 */
public class ProductService {

    private final RepositoryManager repo = RepositoryManager.getInstance();

    /**
     * Registra um novo produto no sistema.
     *
     * @param name        Nome do produto
     * @param description Descrição detalhada
     * @param price       Preço unitário
     * @param sku         Código SKU único do produto
     * @return O produto criado
     */
    public Product registerProduct(String name, String description, double price, String sku) {
        validateNotBlank(name, "Nome do produto");
        validateNotBlank(sku, "SKU");
        if (price < 0) throw new IllegalArgumentException("Preço não pode ser negativo.");

        boolean skuExists = repo.products().findAll().stream()
                .anyMatch(p -> p.getSku().equalsIgnoreCase(sku.trim()));
        if (skuExists) {
            throw new IllegalArgumentException("SKU '" + sku + "' já está em uso por outro produto.");
        }

        return repo.products().save(name.trim(), description, price, sku.trim().toUpperCase());
    }

    /**
     * Retorna todos os produtos cadastrados.
     */
    public List<Product> getAllProducts() {
        return repo.products().findAll();
    }

    /**
     * Busca um produto pelo ID.
     */
    public Optional<Product> getProductById(int id) {
        return repo.products().findById(id);
    }

    /**
     * Atualiza as informações de um produto existente.
     *
     * @param id             ID do produto a atualizar
     * @param newName        Novo nome (null para manter o atual)
     * @param newDescription Nova descrição
     * @param newPrice       Novo preço (-1 para manter o atual)
     * @param newSku         Novo SKU (null para manter o atual)
     * @return O produto atualizado
     */
    public Product updateProduct(int id, String newName, String newDescription, double newPrice, String newSku) {
        Product product = repo.products().findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado com ID: " + id));

        if (newName != null && !newName.isBlank()) product.setName(newName.trim());
        if (newDescription != null) product.setDescription(newDescription);
        if (newPrice >= 0) product.setPrice(newPrice);
        if (newSku != null && !newSku.isBlank()) {
            boolean skuUsed = repo.products().findAll().stream()
                    .anyMatch(p -> p.getId() != id && p.getSku().equalsIgnoreCase(newSku.trim()));
            if (skuUsed) throw new IllegalArgumentException("SKU '" + newSku + "' já está em uso.");
            product.setSku(newSku.trim().toUpperCase());
        }

        return product;
    }

    /**
     * Exclui um produto e todo o estoque associado a ele.
     *
     * @param id ID do produto a excluir
     */
    public void deleteProduct(int id) {
        if (!repo.products().findById(id).isPresent()) {
            throw new IllegalArgumentException("Produto não encontrado com ID: " + id);
        }
        repo.products().delete(id);
        repo.stock().removeByProduct(id);
    }

    private void validateNotBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " não pode ser vazio.");
        }
    }
}
