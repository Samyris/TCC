package estoque.ui;

import estoque.model.Produto;
import estoque.service.EstoqueService;
import estoque.util.Console;
import estoque.util.Leitor;

import java.util.List;
import java.util.Optional;

public class ProdutoUI {
    private final EstoqueService service;

    public ProdutoUI(EstoqueService service) {
        this.service = service;
    }

    public void menu() {
        boolean voltar = false;
        while (!voltar) {
            Console.titulo("GERENCIAMENTO DE PRODUTOS");
            System.out.println();
            System.out.println(Console.CYAN + "  [1]" + Console.WHITE + " Registrar Produto");
            System.out.println(Console.CYAN + "  [2]" + Console.WHITE + " Listar Todos os Produtos");
            System.out.println(Console.CYAN + "  [3]" + Console.WHITE + " Detalhar Produto");
            System.out.println(Console.CYAN + "  [4]" + Console.WHITE + " Atualizar Produto");
            System.out.println(Console.CYAN + "  [5]" + Console.WHITE + " Excluir Produto");
            System.out.println(Console.CYAN + "  [0]" + Console.WHITE + " Voltar");
            System.out.println();
            Console.linhaDupla(60);

            int op = Leitor.inteiro("Escolha:", 0, 5);
            switch (op) {
                case 1 -> registrarProduto();
                case 2 -> listarProdutos();
                case 3 -> detalharProduto();
                case 4 -> atualizarProduto();
                case 5 -> excluirProduto();
                case 0 -> voltar = true;
            }
        }
    }

    private void registrarProduto() {
        Console.subtitulo("REGISTRAR PRODUTO");
        String nome = Leitor.texto("Nome do produto:");
        String desc = Leitor.texto("Descrição:");
        double preco = Leitor.decimal("Preço (R$):");
        try {
            Produto p = service.registrarProduto(nome, desc, preco);
            Console.sucesso("Produto registrado! ID: " + p.getId());
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void listarProdutos() {
        Console.subtitulo("PRODUTOS CADASTRADOS");
        List<Produto> lista = service.listarProdutos();
        if (lista.isEmpty()) {
            Console.aviso("Nenhum produto cadastrado.");
        } else {
            System.out.println();
            System.out.printf("  %s%-5s %-22s %-12s %-10s %s%s%n",
                    Console.BOLD_BLUE, "ID", "NOME", "PREÇO", "ESTOQUE TOTAL", "DESCRIÇÃO", Console.RESET);
            Console.linhaSimplesColor(Console.BLUE, 80);
            for (Produto p : lista) {
                int total = service.totalProdutoGlobal(p.getId());
                String corEstoque = total == 0 ? Console.RED : total < 5 ? Console.YELLOW : Console.GREEN;
                System.out.printf("  %s%-5d%s %-22s %sR$ %-9.2f%s %s%-10d%s %s%n",
                        Console.BOLD_CYAN, p.getId(), Console.RESET,
                        p.getNome(),
                        Console.WHITE, p.getPreco(), Console.RESET,
                        corEstoque, total, Console.RESET,
                        p.getDescricao());
            }
        }
        Console.pressEnter();
    }

    private void detalharProduto() {
        Console.subtitulo("DETALHAR PRODUTO");
        listarProdutosResumido();
        int id = Leitor.inteiro("ID do produto:");
        Optional<Produto> opt = service.buscarProduto(id);
        if (opt.isEmpty()) {
            Console.erro("Produto não encontrado.");
            Console.pressEnter();
            return;
        }
        Produto p = opt.get();
        System.out.println();
        Console.campo("ID", String.valueOf(p.getId()));
        Console.campo("Nome", p.getNome());
        Console.campo("Descrição", p.getDescricao());
        Console.campo("Preço", String.format("R$ %.2f", p.getPreco()));
        Console.campo("Estoque Total", service.totalProdutoGlobal(p.getId()) + " unidades");
        Console.pressEnter();
    }

    private void atualizarProduto() {
        Console.subtitulo("ATUALIZAR PRODUTO");
        listarProdutosResumido();
        int id = Leitor.inteiro("ID do produto a atualizar:");
        Optional<Produto> opt = service.buscarProduto(id);
        if (opt.isEmpty()) {
            Console.erro("Produto não encontrado.");
            Console.pressEnter();
            return;
        }
        Produto p = opt.get();
        String nome = Leitor.textoOpcional("Novo nome:", p.getNome());
        String desc = Leitor.textoOpcional("Nova descrição:", p.getDescricao());
        Double preco = Leitor.decimalOpcional("Novo preço (R$):", p.getPreco());
        try {
            service.atualizarProduto(id, nome, desc, preco);
            Console.sucesso("Produto atualizado com sucesso!");
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void excluirProduto() {
        Console.subtitulo("EXCLUIR PRODUTO");
        listarProdutosResumido();
        int id = Leitor.inteiro("ID do produto a excluir:");
        Optional<Produto> opt = service.buscarProduto(id);
        if (opt.isEmpty()) {
            Console.erro("Produto não encontrado.");
            Console.pressEnter();
            return;
        }
        Console.aviso("Você está prestes a excluir: " + opt.get().getNome());
        if (Leitor.confirmar("Confirmar exclusão?")) {
            try {
                service.excluirProduto(id);
                Console.sucesso("Produto excluído com sucesso!");
            } catch (Exception e) {
                Console.erro(e.getMessage());
            }
        } else {
            Console.info("Operação cancelada.");
        }
        Console.pressEnter();
    }

    public void listarProdutosResumido() {
        List<Produto> lista = service.listarProdutos();
        if (!lista.isEmpty()) {
            System.out.println();
            for (Produto p : lista) {
                Console.itemLista(String.format("%s#%d%s %s — R$ %.2f",
                        Console.BOLD_CYAN, p.getId(), Console.WHITE,
                        p.getNome(), p.getPreco()));
            }
            System.out.println();
        }
    }
}
