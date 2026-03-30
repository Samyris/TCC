package com.stockcontrol.ui;

import com.stockcontrol.model.Movement;
import com.stockcontrol.model.Product;
import com.stockcontrol.model.StockItem;
import com.stockcontrol.model.Warehouse;
import com.stockcontrol.service.ProductService;
import com.stockcontrol.service.StockService;
import com.stockcontrol.service.WarehouseService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Interface de usuário baseada em console para o sistema de controle de estoque.
 * Fornece menus interativos para todas as operações do sistema.
 */
public class ConsoleUI {

    private static final String SEP = "─".repeat(60);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Scanner scanner = new Scanner(System.in);
    private final WarehouseService warehouseService = new WarehouseService();
    private final ProductService productService = new ProductService();
    private final StockService stockService = new StockService();

    public void start() {
        printHeader("Sistema de Controle de Estoque v1.0");
        boolean running = true;
        while (running) {
            printMainMenu();
            int option = readInt("Opção");
            switch (option) {
                case 1  -> menuArmazens();
                case 2  -> menuProdutos();
                case 3  -> menuMovimentacoes();
                case 4  -> menuRelatorios();
                case 0  -> { running = false; println("\nSistema encerrado. Até logo!"); }
                default -> println("Opção inválida.");
            }
        }
    }

    // =========================================================================
    // MENU PRINCIPAL
    // =========================================================================

    private void printMainMenu() {
        println("\n" + SEP);
        println("  MENU PRINCIPAL");
        println(SEP);
        println("  1. Gerenciar Armazéns");
        println("  2. Gerenciar Produtos");
        println("  3. Movimentações de Estoque");
        println("  4. Relatórios");
        println("  0. Sair");
        println(SEP);
    }

    // =========================================================================
    // MENU ARMAZÉNS
    // =========================================================================

    private void menuArmazens() {
        boolean back = false;
        while (!back) {
            println("\n" + SEP);
            println("  GERENCIAR ARMAZÉNS");
            println(SEP);
            println("  1. Criar Armazém");
            println("  2. Visualizar Armazéns");
            println("  3. Atualizar Armazém");
            println("  4. Excluir Armazém");
            println("  0. Voltar");
            println(SEP);
            switch (readInt("Opção")) {
                case 1 -> criarArmazem();
                case 2 -> listarArmazens();
                case 3 -> atualizarArmazem();
                case 4 -> excluirArmazem();
                case 0 -> back = true;
                default -> println("Opção inválida.");
            }
        }
    }

    private void criarArmazem() {
        printHeader("Criar Novo Armazém");
        String name = readString("Nome do armazém");
        String location = readString("Localização");
        int capacity = readInt("Capacidade (unidades)");
        try {
            Warehouse w = warehouseService.createWarehouse(name, location, capacity);
            println("\n✓ Armazém criado com sucesso! ID: " + w.getId());
        } catch (Exception e) {
            println("✗ Erro: " + e.getMessage());
        }
    }

    private void listarArmazens() {
        printHeader("Armazéns Cadastrados");
        List<Warehouse> list = warehouseService.getAllWarehouses();
        if (list.isEmpty()) { println("Nenhum armazém cadastrado."); return; }
        println(String.format("%-4s %-25s %-20s %-10s %-8s %s",
                "ID", "Nome", "Localização", "Capacidade", "Status", "Em Estoque"));
        println(SEP);
        for (Warehouse w : list) {
            int inStock = stockService.getStockByWarehouse(w.getId())
                    .stream().mapToInt(StockItem::getQuantity).sum();
            println(String.format("%-4d %-25s %-20s %-10d %-8s %d unidades",
                    w.getId(), w.getName(), w.getLocation(), w.getCapacity(),
                    w.isActive() ? "Ativo" : "Inativo", inStock));
        }
    }

    private void atualizarArmazem() {
        printHeader("Atualizar Armazém");
        listarArmazens();
        int id = readInt("\nID do armazém a atualizar");
        warehouseService.getWarehouseById(id).ifPresentOrElse(w -> {
            println("Deixe em branco para manter o valor atual.");
            String name = readStringOptional("Nome (" + w.getName() + ")");
            String location = readStringOptional("Localização (" + w.getLocation() + ")");
            String capStr = readStringOptional("Capacidade (" + w.getCapacity() + ")");
            int cap = capStr.isBlank() ? -1 : Integer.parseInt(capStr);
            String statusStr = readStringOptional("Ativo? (s/n) - atual: " + (w.isActive() ? "s" : "n"));
            boolean active = statusStr.isBlank() ? w.isActive() : statusStr.equalsIgnoreCase("s");
            try {
                warehouseService.updateWarehouse(id,
                        name.isBlank() ? null : name,
                        location.isBlank() ? null : location,
                        cap, active);
                println("\n✓ Armazém atualizado com sucesso!");
            } catch (Exception e) {
                println("✗ Erro: " + e.getMessage());
            }
        }, () -> println("✗ Armazém não encontrado."));
    }

    private void excluirArmazem() {
        printHeader("Excluir Armazém");
        listarArmazens();
        int id = readInt("\nID do armazém a excluir");
        print("Confirma a exclusão? Todo o estoque será removido. (s/n): ");
        if (scanner.nextLine().equalsIgnoreCase("s")) {
            try {
                warehouseService.deleteWarehouse(id);
                println("✓ Armazém excluído com sucesso!");
            } catch (Exception e) {
                println("✗ Erro: " + e.getMessage());
            }
        } else {
            println("Operação cancelada.");
        }
    }

    // =========================================================================
    // MENU PRODUTOS
    // =========================================================================

    private void menuProdutos() {
        boolean back = false;
        while (!back) {
            println("\n" + SEP);
            println("  GERENCIAR PRODUTOS");
            println(SEP);
            println("  1. Registrar Produto");
            println("  2. Visualizar Produtos");
            println("  3. Atualizar Produto");
            println("  4. Excluir Produto");
            println("  0. Voltar");
            println(SEP);
            switch (readInt("Opção")) {
                case 1 -> registrarProduto();
                case 2 -> listarProdutos();
                case 3 -> atualizarProduto();
                case 4 -> excluirProduto();
                case 0 -> back = true;
                default -> println("Opção inválida.");
            }
        }
    }

    private void registrarProduto() {
        printHeader("Registrar Novo Produto");
        String name = readString("Nome do produto");
        String desc = readStringOptional("Descrição");
        double price = readDouble("Preço (R$)");
        String sku = readString("SKU");
        try {
            Product p = productService.registerProduct(name, desc, price, sku);
            println("\n✓ Produto registrado! ID: " + p.getId() + ", SKU: " + p.getSku());
        } catch (Exception e) {
            println("✗ Erro: " + e.getMessage());
        }
    }

    private void listarProdutos() {
        printHeader("Produtos Cadastrados");
        List<Product> list = productService.getAllProducts();
        if (list.isEmpty()) { println("Nenhum produto cadastrado."); return; }
        println(String.format("%-4s %-12s %-25s %-30s %s",
                "ID", "SKU", "Nome", "Descrição", "Preço"));
        println(SEP);
        for (Product p : list) {
            println(String.format("%-4d %-12s %-25s %-30s R$ %.2f",
                    p.getId(), p.getSku(), p.getName(),
                    truncate(p.getDescription(), 28), p.getPrice()));
        }
    }

    private void atualizarProduto() {
        printHeader("Atualizar Produto");
        listarProdutos();
        int id = readInt("\nID do produto a atualizar");
        productService.getProductById(id).ifPresentOrElse(p -> {
            println("Deixe em branco para manter o valor atual.");
            String name = readStringOptional("Nome (" + p.getName() + ")");
            String desc = readStringOptional("Descrição");
            String priceStr = readStringOptional("Preço (" + p.getPrice() + ")");
            double price = priceStr.isBlank() ? -1 : Double.parseDouble(priceStr);
            String sku = readStringOptional("SKU (" + p.getSku() + ")");
            try {
                productService.updateProduct(id,
                        name.isBlank() ? null : name,
                        desc.isBlank() ? null : desc,
                        price,
                        sku.isBlank() ? null : sku);
                println("\n✓ Produto atualizado com sucesso!");
            } catch (Exception e) {
                println("✗ Erro: " + e.getMessage());
            }
        }, () -> println("✗ Produto não encontrado."));
    }

    private void excluirProduto() {
        printHeader("Excluir Produto");
        listarProdutos();
        int id = readInt("\nID do produto a excluir");
        print("Confirma a exclusão? Todo o estoque relacionado será removido. (s/n): ");
        if (scanner.nextLine().equalsIgnoreCase("s")) {
            try {
                productService.deleteProduct(id);
                println("✓ Produto excluído com sucesso!");
            } catch (Exception e) {
                println("✗ Erro: " + e.getMessage());
            }
        } else {
            println("Operação cancelada.");
        }
    }

    // =========================================================================
    // MENU MOVIMENTAÇÕES
    // =========================================================================

    private void menuMovimentacoes() {
        boolean back = false;
        while (!back) {
            println("\n" + SEP);
            println("  MOVIMENTAÇÕES DE ESTOQUE");
            println(SEP);
            println("  1. Registrar Entrada de Produtos");
            println("  2. Registrar Saída de Produtos");
            println("  3. Transferir Produtos entre Armazéns");
            println("  0. Voltar");
            println(SEP);
            switch (readInt("Opção")) {
                case 1 -> registrarEntrada();
                case 2 -> registrarSaida();
                case 3 -> registrarTransferencia();
                case 0 -> back = true;
                default -> println("Opção inválida.");
            }
        }
    }

    private void registrarEntrada() {
        printHeader("Entrada de Produtos");
        listarArmazens();
        int wId = readInt("\nID do armazém destino");
        listarProdutos();
        int pId = readInt("\nID do produto");
        int qty = readInt("Quantidade");
        LocalDate date = readDate("Data (dd/mm/aaaa) [Enter = hoje]");
        String note = readStringOptional("Observação (fornecedor, NF, etc.)");
        try {
            Movement m = stockService.registerEntry(wId, pId, qty, date, note);
            println("\n✓ Entrada registrada! Movimento ID: " + m.getId());
            println("  Estoque atual: " + stockService.getStock(wId, pId) + " unidades");
        } catch (Exception e) {
            println("✗ Erro: " + e.getMessage());
        }
    }

    private void registrarSaida() {
        printHeader("Saída de Produtos");
        listarArmazens();
        int wId = readInt("\nID do armazém origem");
        listarProdutos();
        int pId = readInt("\nID do produto");
        println("  Estoque disponível: " + stockService.getStock(wId, pId) + " unidades");
        int qty = readInt("Quantidade a retirar");
        LocalDate date = readDate("Data (dd/mm/aaaa) [Enter = hoje]");
        String note = readStringOptional("Observação (cliente, pedido, motivo)");
        try {
            Movement m = stockService.registerExit(wId, pId, qty, date, note);
            println("\n✓ Saída registrada! Movimento ID: " + m.getId());
            println("  Estoque restante: " + stockService.getStock(wId, pId) + " unidades");
        } catch (Exception e) {
            println("✗ Erro: " + e.getMessage());
        }
    }

    private void registrarTransferencia() {
        printHeader("Transferência entre Armazéns");
        listarArmazens();
        int fromId = readInt("\nID do armazém ORIGEM");
        int toId = readInt("ID do armazém DESTINO");
        listarProdutos();
        int pId = readInt("\nID do produto");
        println("  Estoque no armazém origem: " + stockService.getStock(fromId, pId) + " unidades");
        int qty = readInt("Quantidade a transferir");
        LocalDate date = readDate("Data (dd/mm/aaaa) [Enter = hoje]");
        String note = readStringOptional("Observação (motivo da transferência)");
        try {
            Movement m = stockService.transferProduct(fromId, toId, pId, qty, date, note);
            println("\n✓ Transferência realizada! Movimento ID: " + m.getId());
            println("  Estoque na origem: " + stockService.getStock(fromId, pId) + " unidades");
            println("  Estoque no destino: " + stockService.getStock(toId, pId) + " unidades");
        } catch (Exception e) {
            println("✗ Erro: " + e.getMessage());
        }
    }

    // =========================================================================
    // MENU RELATÓRIOS
    // =========================================================================

    private void menuRelatorios() {
        boolean back = false;
        while (!back) {
            println("\n" + SEP);
            println("  RELATÓRIOS");
            println(SEP);
            println("  1. Estoque Atual por Armazém");
            println("  2. Histórico de Movimentações");
            println("  3. Entradas Registradas");
            println("  4. Saídas Registradas");
            println("  5. Transferências Realizadas");
            println("  0. Voltar");
            println(SEP);
            switch (readInt("Opção")) {
                case 1 -> relatorioEstoque();
                case 2 -> relatorioHistorico(stockService.getAllMovements());
                case 3 -> relatorioHistorico(stockService.getEntries());
                case 4 -> relatorioHistorico(stockService.getExits());
                case 5 -> relatorioHistorico(stockService.getTransfers());
                case 0 -> back = true;
                default -> println("Opção inválida.");
            }
        }
    }

    private void relatorioEstoque() {
        printHeader("Estoque Atual por Armazém");
        for (Warehouse w : warehouseService.getAllWarehouses()) {
            println("\n▸ " + w.getName() + " — " + w.getLocation());
            println(String.format("  %-12s %-25s %-10s %s", "SKU", "Produto", "Qtd", "Valor Total"));
            println("  " + "─".repeat(55));
            List<StockItem> items = stockService.getStockByWarehouse(w.getId());
            if (items.isEmpty()) {
                println("  (sem estoque)");
            } else {
                double totalValue = 0;
                for (StockItem item : items) {
                    productService.getProductById(item.getProductId()).ifPresent(p -> {
                        println(String.format("  %-12s %-25s %-10d R$ %.2f",
                                p.getSku(), p.getName(), item.getQuantity(),
                                item.getQuantity() * p.getPrice()));
                    });
                }
            }
        }
    }

    private void relatorioHistorico(List<Movement> movements) {
        printHeader("Histórico de Movimentações");
        if (movements.isEmpty()) { println("Nenhuma movimentação encontrada."); return; }
        println(String.format("%-4s %-14s %-25s %-25s %-6s %s",
                "ID", "Data/Tipo", "Produto", "Armazém", "Qtd", "Observação"));
        println(SEP);
        for (Movement m : movements) {
            String tipo = m.getType() == Movement.Type.ENTRADA ? "[ENTRADA]" :
                          m.getType() == Movement.Type.SAIDA    ? "[SAIDA]"   : "[TRANSFER]";
            String prod = productService.getProductById(m.getProductId())
                    .map(Product::getName).orElse("?");
            String local = m.getType() == Movement.Type.TRANSFERENCIA
                    ? warehouseService.getWarehouseById(m.getFromWarehouseId()).map(Warehouse::getName).orElse("?") +
                      " → " + warehouseService.getWarehouseById(m.getToWarehouseId()).map(Warehouse::getName).orElse("?")
                    : warehouseService.getWarehouseById(m.getWarehouseId()).map(Warehouse::getName).orElse("?");
            println(String.format("%-4d %s %-9s %-25s %-25s %-6d %s",
                    m.getId(), m.getDate().format(DATE_FMT), tipo,
                    truncate(prod, 23), truncate(local, 23),
                    m.getQuantity(), m.getNote() != null ? m.getNote() : ""));
        }
    }

    // =========================================================================
    // UTILITÁRIOS DE I/O
    // =========================================================================

    private void printHeader(String title) {
        println("\n" + SEP);
        println("  " + title.toUpperCase());
        println(SEP);
    }

    private String readString(String label) {
        print("  " + label + ": ");
        return scanner.nextLine().trim();
    }

    private String readStringOptional(String label) {
        print("  " + label + ": ");
        return scanner.nextLine().trim();
    }

    private int readInt(String label) {
        while (true) {
            try {
                print("  " + label + ": ");
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                println("  ✗ Valor inválido. Digite um número inteiro.");
            }
        }
    }

    private double readDouble(String label) {
        while (true) {
            try {
                print("  " + label + ": ");
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                println("  ✗ Valor inválido. Digite um número.");
            }
        }
    }

    private LocalDate readDate(String label) {
        while (true) {
            print("  " + label + ": ");
            String input = scanner.nextLine().trim();
            if (input.isBlank()) return LocalDate.now();
            try {
                return LocalDate.parse(input, DATE_FMT);
            } catch (Exception e) {
                println("  ✗ Formato inválido. Use dd/mm/aaaa.");
            }
        }
    }

    private String truncate(String s, int maxLen) {
        if (s == null) return "";
        return s.length() <= maxLen ? s : s.substring(0, maxLen - 2) + "..";
    }

    private void println(String s) { System.out.println(s); }
    private void print(String s) { System.out.print(s); }
}
