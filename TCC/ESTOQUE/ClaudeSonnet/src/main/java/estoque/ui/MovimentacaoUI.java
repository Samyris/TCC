package estoque.ui;

import estoque.model.Armazem;
import estoque.model.Movimentacao;
import estoque.model.Produto;
import estoque.service.EstoqueService;
import estoque.util.Console;
import estoque.util.Leitor;

import java.util.List;
import java.util.Optional;

public class MovimentacaoUI {
    private final EstoqueService service;

    public MovimentacaoUI(EstoqueService service) {
        this.service = service;
    }

    public void menu() {
        boolean voltar = false;
        while (!voltar) {
            Console.titulo("MOVIMENTAÇÕES DE ESTOQUE");
            System.out.println();
            System.out.println(Console.CYAN + "  [1]" + Console.WHITE + " Registrar Entrada");
            System.out.println(Console.CYAN + "  [2]" + Console.WHITE + " Registrar Saída");
            System.out.println(Console.CYAN + "  [3]" + Console.WHITE + " Transferir entre Armazéns");
            System.out.println(Console.CYAN + "  [4]" + Console.WHITE + " Histórico de Movimentações");
            System.out.println(Console.CYAN + "  [5]" + Console.WHITE + " Movimentações por Armazém");
            System.out.println(Console.CYAN + "  [6]" + Console.WHITE + " Movimentações por Produto");
            System.out.println(Console.CYAN + "  [0]" + Console.WHITE + " Voltar");
            System.out.println();
            Console.linhaDupla(60);

            int op = Leitor.inteiro("Escolha:", 0, 6);
            switch (op) {
                case 1 -> registrarEntrada();
                case 2 -> registrarSaida();
                case 3 -> transferir();
                case 4 -> historico();
                case 5 -> historicoPorArmazem();
                case 6 -> historicoPorProduto();
                case 0 -> voltar = true;
            }
        }
    }

    private void registrarEntrada() {
        Console.subtitulo("ENTRADA DE PRODUTOS");
        int armazemId = selecionarArmazem("Selecione o armazém de destino:");
        if (armazemId == -1) return;
        int produtoId = selecionarProduto("Selecione o produto:");
        if (produtoId == -1) return;
        int qtd = Leitor.inteiro("Quantidade a receber:");
        String obs = Leitor.texto("Observação (ENTER para padrão):");
        try {
            Movimentacao m = service.registrarEntrada(armazemId, produtoId, qtd, obs.isBlank() ? null : obs);
            Console.sucesso("Entrada registrada! ID movimentação: " + m.getId());
            mostrarEstoqueAtual(armazemId, produtoId);
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void registrarSaida() {
        Console.subtitulo("SAÍDA DE PRODUTOS");
        int armazemId = selecionarArmazem("Selecione o armazém de origem:");
        if (armazemId == -1) return;
        mostrarEstoqueArmazem(armazemId);
        int produtoId = selecionarProduto("Selecione o produto:");
        if (produtoId == -1) return;
        int qtd = Leitor.inteiro("Quantidade a retirar:");
        String obs = Leitor.texto("Observação (ENTER para padrão):");
        try {
            Movimentacao m = service.registrarSaida(armazemId, produtoId, qtd, obs.isBlank() ? null : obs);
            Console.sucesso("Saída registrada! ID movimentação: " + m.getId());
            mostrarEstoqueAtual(armazemId, produtoId);
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void transferir() {
        Console.subtitulo("TRANSFERÊNCIA ENTRE ARMAZÉNS");
        System.out.println();
        Console.info("=== Armazém de ORIGEM ===");
        int origemId = selecionarArmazem("Selecione o armazém de origem:");
        if (origemId == -1) return;
        mostrarEstoqueArmazem(origemId);
        int produtoId = selecionarProduto("Selecione o produto:");
        if (produtoId == -1) return;

        Console.info("=== Armazém de DESTINO ===");
        int destinoId = selecionarArmazem("Selecione o armazém de destino:");
        if (destinoId == -1) return;

        int qtd = Leitor.inteiro("Quantidade a transferir:");
        String obs = Leitor.texto("Observação (ENTER para padrão):");
        try {
            Movimentacao m = service.transferirProduto(origemId, destinoId, produtoId, qtd, obs.isBlank() ? null : obs);
            Console.sucesso("Transferência realizada! ID movimentação: " + m.getId());
            System.out.println();
            mostrarEstoqueAtual(origemId, produtoId);
            mostrarEstoqueAtual(destinoId, produtoId);
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void historico() {
        Console.subtitulo("HISTÓRICO DE MOVIMENTAÇÕES");
        List<Movimentacao> lista = service.listarMovimentacoes();
        imprimirMovimentacoes(lista);
        Console.pressEnter();
    }

    private void historicoPorArmazem() {
        Console.subtitulo("MOVIMENTAÇÕES POR ARMAZÉM");
        int armazemId = selecionarArmazem("Selecione o armazém:");
        if (armazemId == -1) return;
        List<Movimentacao> lista = service.listarMovimentacoesPorArmazem(armazemId);
        imprimirMovimentacoes(lista);
        Console.pressEnter();
    }

    private void historicoPorProduto() {
        Console.subtitulo("MOVIMENTAÇÕES POR PRODUTO");
        int produtoId = selecionarProduto("Selecione o produto:");
        if (produtoId == -1) return;
        List<Movimentacao> lista = service.listarMovimentacoesPorProduto(produtoId);
        imprimirMovimentacoes(lista);
        Console.pressEnter();
    }

    // ─── HELPERS ─────────────────────────────────────────────────────────────

    private void imprimirMovimentacoes(List<Movimentacao> lista) {
        if (lista.isEmpty()) {
            Console.aviso("Nenhuma movimentação encontrada.");
            return;
        }
        System.out.println();
        System.out.printf("  %s%-5s %-16s %-8s %-8s %-7s %-20s %s%s%n",
                Console.BOLD_BLUE, "ID", "TIPO", "PROD.", "QTDE.", "DATA/HORA", "OBSERVAÇÃO", "OBS", Console.RESET);
        Console.linhaSimplesColor(Console.BLUE, 80);

        for (Movimentacao m : lista) {
            String cor = switch (m.getTipo()) {
                case ENTRADA -> Console.BOLD_GREEN;
                case SAIDA -> Console.BOLD_RED;
                case TRANSFERENCIA -> Console.BOLD_YELLOW;
            };

            Optional<Produto> prod = service.buscarProduto(m.getProdutoId());
            String nomeProd = prod.map(Produto::getNome).orElse("(removido)");

            System.out.printf("  %s%-5d%s %s%-16s%s %s#%-7d%s %-8d %-20s %s%n",
                    Console.CYAN, m.getId(), Console.RESET,
                    cor, m.getTipo(), Console.RESET,
                    Console.CYAN, m.getProdutoId(), Console.RESET,
                    m.getQuantidade(),
                    m.getDataHoraFormatada(),
                    m.getObservacao());
        }
    }

    private int selecionarArmazem(String prompt) {
        List<Armazem> lista = service.listarArmazens();
        if (lista.isEmpty()) {
            Console.aviso("Nenhum armazém cadastrado. Crie um armazém primeiro.");
            Console.pressEnter();
            return -1;
        }
        System.out.println();
        for (Armazem a : lista) {
            Console.itemLista(String.format("%s#%d%s %s — %s",
                    Console.BOLD_CYAN, a.getId(), Console.WHITE, a.getNome(), a.getLocalizacao()));
        }
        System.out.println();
        return Leitor.inteiro(prompt);
    }

    private int selecionarProduto(String prompt) {
        List<Produto> lista = service.listarProdutos();
        if (lista.isEmpty()) {
            Console.aviso("Nenhum produto cadastrado. Registre um produto primeiro.");
            Console.pressEnter();
            return -1;
        }
        System.out.println();
        for (Produto p : lista) {
            Console.itemLista(String.format("%s#%d%s %s — R$ %.2f",
                    Console.BOLD_CYAN, p.getId(), Console.WHITE, p.getNome(), p.getPreco()));
        }
        System.out.println();
        return Leitor.inteiro(prompt);
    }

    private void mostrarEstoqueAtual(int armazemId, int produtoId) {
        service.buscarArmazem(armazemId).ifPresent(a -> {
            service.buscarProduto(produtoId).ifPresent(p -> {
                int qtd = a.getQuantidadeProduto(produtoId);
                String cor = qtd == 0 ? Console.RED : qtd < 5 ? Console.YELLOW : Console.GREEN;
                Console.info(String.format("Estoque atual de '%s' em '%s': %s%d un.%s",
                        p.getNome(), a.getNome(), cor, qtd, Console.RESET));
            });
        });
    }

    private void mostrarEstoqueArmazem(int armazemId) {
        service.buscarArmazem(armazemId).ifPresent(a -> {
            if (!a.getEstoqueLocal().isEmpty()) {
                System.out.println();
                Console.info("Estoque atual do armazém " + Console.BOLD_CYAN + a.getNome() + Console.RESET + ":");
                for (var entry : a.getEstoqueLocal().entrySet()) {
                    service.buscarProduto(entry.getKey()).ifPresent(p -> {
                        String cor = entry.getValue() < 5 ? Console.RED : Console.GREEN;
                        System.out.printf("     %s#%d%s %-20s → %s%d un.%s%n",
                                Console.CYAN, p.getId(), Console.WHITE,
                                p.getNome(), cor, entry.getValue(), Console.RESET);
                    });
                }
                System.out.println();
            }
        });
    }
}
