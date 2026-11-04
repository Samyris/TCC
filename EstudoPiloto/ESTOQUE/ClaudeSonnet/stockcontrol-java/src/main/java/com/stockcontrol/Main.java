package com.stockcontrol;

import com.stockcontrol.service.ProductService;
import com.stockcontrol.service.StockService;
import com.stockcontrol.service.WarehouseService;
import com.stockcontrol.ui.ConsoleUI;

import java.time.LocalDate;

/**
 * Ponto de entrada principal do Sistema de Controle de Estoque.
 * Inicializa dados de exemplo e lança a interface de usuário.
 */
public class Main {

    public static void main(String[] args) {
        seedDatabase();
        new ConsoleUI().start();
    }

    /**
     * Popula o banco de dados em memória com dados iniciais para demonstração.
     */
    private static void seedDatabase() {
        WarehouseService wSvc = new WarehouseService();
        ProductService pSvc = new ProductService();
        StockService sSvc = new StockService();

        // Armazéns
        wSvc.createWarehouse("Armazém Central", "São Paulo, SP", 1000);
        wSvc.createWarehouse("Depósito Norte", "Belo Horizonte, MG", 500);
        wSvc.createWarehouse("Filial Sul", "Curitiba, PR", 300);

        // Produtos
        pSvc.registerProduct("Notebook Dell Inspiron", "Notebook i7 16GB RAM 512GB SSD", 4500.00, "NOTE-001");
        pSvc.registerProduct("Mouse Logitech MX Master", "Mouse sem fio ergonômico", 180.00, "MOUS-001");
        pSvc.registerProduct("Teclado Mecânico Redragon", "Teclado RGB switches blue", 320.00, "TECL-001");
        pSvc.registerProduct("Monitor LG 27\"", "Monitor 4K IPS 144Hz", 2800.00, "MONI-001");
        pSvc.registerProduct("Headset HyperX Cloud", "Headset gamer 7.1 surround", 450.00, "HEAD-001");

        // Entradas de estoque iniciais
        LocalDate d = LocalDate.of(2025, 3, 1);
        sSvc.registerEntry(1, 1, 20, d, "Compra inicial — Fornecedor TechParts");
        sSvc.registerEntry(1, 2, 100, d, "Compra inicial — Fornecedor LogiSupply");
        sSvc.registerEntry(1, 3, 50, d, "Compra inicial — Fornecedor GamerGear");
        sSvc.registerEntry(1, 4, 15, d, "Compra inicial — Fornecedor ScreenPro");
        sSvc.registerEntry(1, 5, 30, d.plusDays(5), "Reposição — Fornecedor AudioMax");
        sSvc.registerEntry(2, 2, 60, d.plusDays(3), "Transferência de estoque");
        sSvc.registerEntry(3, 3, 20, d.plusDays(7), "Abertura de filial");

        // Algumas saídas
        sSvc.registerExit(1, 2, 25, d.plusDays(10), "Venda — Pedido #1001");
        sSvc.registerExit(1, 3, 10, d.plusDays(12), "Venda — Pedido #1002");
        sSvc.registerExit(2, 2, 15, d.plusDays(15), "Venda — Pedido #1003");

        // Uma transferência
        sSvc.transferProduct(1, 3, 4, 5, d.plusDays(20), "Rebalanceamento de estoque");
    }
}
