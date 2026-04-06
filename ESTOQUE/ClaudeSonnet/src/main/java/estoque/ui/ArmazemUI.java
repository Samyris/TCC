package estoque.ui;

import estoque.model.Armazem;
import estoque.model.Produto;
import estoque.service.EstoqueService;
import estoque.util.Console;
import estoque.util.Leitor;

import java.util.List;
import java.util.Optional;

public class ArmazemUI {
    private final EstoqueService service;

    public ArmazemUI(EstoqueService service) {
        this.service = service;
    }

    public void menu() {
        boolean voltar = false;
        while (!voltar) {
            Console.titulo("GERENCIAMENTO DE ARMAZÉNS");
            System.out.println();
            System.out.println(Console.CYAN + "  [1]" + Console.WHITE + " Criar Armazém");
            System.out.println(Console.CYAN + "  [2]" + Console.WHITE + " Visualizar Todos os Armazéns");
            System.out.println(Console.CYAN + "  [3]" + Console.WHITE + " Visualizar Estoque de um Armazém");
            System.out.println(Console.CYAN + "  [4]" + Console.WHITE + " Atualizar Armazém");
            System.out.println(Console.CYAN + "  [5]" + Console.WHITE + " Excluir Armazém");
            System.out.println(Console.CYAN + "  [0]" + Console.WHITE + " Voltar");
            System.out.println();
            Console.linhaDupla(60);

            int op = Leitor.inteiro("Escolha:", 0, 5);
            switch (op) {
                case 1 -> criarArmazem();
                case 2 -> visualizarArmazens();
                case 3 -> visualizarEstoqueArmazem();
                case 4 -> atualizarArmazem();
                case 5 -> excluirArmazem();
                case 0 -> voltar = true;
            }
        }
    }

    private void criarArmazem() {
        Console.subtitulo("CRIAR ARMAZÉM");
        String nome = Leitor.texto("Nome do armazém:");
        String local = Leitor.texto("Localização:");
        try {
            Armazem a = service.criarArmazem(nome, local);
            Console.sucesso("Armazém criado com sucesso! ID: " + a.getId());
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void visualizarArmazens() {
        Console.subtitulo("ARMAZÉNS CADASTRADOS");
        List<Armazem> lista = service.listarArmazens();
        if (lista.isEmpty()) {
            Console.aviso("Nenhum armazém cadastrado.");
        } else {
            System.out.println();
            System.out.printf("  %s%-5s %-25s %-25s %s%s%n",
                    Console.BOLD_BLUE, "ID", "NOME", "LOCALIZAÇÃO", "PRODUTOS", Console.RESET);
            Console.linhaSimplesColor(Console.BLUE, 70);
            for (Armazem a : lista) {
                int totalItens = a.getEstoqueLocal().values().stream().mapToInt(Integer::intValue).sum();
                System.out.printf("  %s%-5d%s %-25s %-25s %s%d item(s)%s%n",
                        Console.BOLD_CYAN, a.getId(), Console.RESET,
                        a.getNome(), a.getLocalizacao(),
                        Console.GREEN, totalItens, Console.RESET);
            }
        }
        Console.pressEnter();
    }

    private void visualizarEstoqueArmazem() {
        Console.subtitulo("ESTOQUE DE UM ARMAZÉM");
        listarArmazensResumido();
        int id = Leitor.inteiro("ID do armazém:");
        Optional<Armazem> opt = service.buscarArmazem(id);
        if (opt.isEmpty()) {
            Console.erro("Armazém não encontrado.");
            Console.pressEnter();
            return;
        }
        Armazem armazem = opt.get();
        System.out.println();
        Console.campo("Armazém", armazem.getNome());
        Console.campo("Localização", armazem.getLocalizacao());
        System.out.println();

        if (armazem.getEstoqueLocal().isEmpty()) {
            Console.aviso("Nenhum produto em estoque neste armazém.");
        } else {
            System.out.printf("  %s%-6s %-25s %s%s%n",
                    Console.BOLD_BLUE, "PROD.", "NOME", "QUANTIDADE", Console.RESET);
            Console.linhaSimplesColor(Console.BLUE, 50);
            for (var entry : armazem.getEstoqueLocal().entrySet()) {
                Optional<Produto> prod = service.buscarProduto(entry.getKey());
                String nomeProd = prod.map(Produto::getNome).orElse("(removido)");
                String cor = entry.getValue() < 5 ? Console.BOLD_RED : Console.GREEN;
                System.out.printf("  %s#%-5d%s %-25s %s%d un.%s%n",
                        Console.CYAN, entry.getKey(), Console.RESET,
                        nomeProd, cor, entry.getValue(), Console.RESET);
            }
        }
        Console.pressEnter();
    }

    private void atualizarArmazem() {
        Console.subtitulo("ATUALIZAR ARMAZÉM");
        listarArmazensResumido();
        int id = Leitor.inteiro("ID do armazém a atualizar:");
        Optional<Armazem> opt = service.buscarArmazem(id);
        if (opt.isEmpty()) {
            Console.erro("Armazém não encontrado.");
            Console.pressEnter();
            return;
        }
        Armazem a = opt.get();
        String nome = Leitor.textoOpcional("Novo nome:", a.getNome());
        String local = Leitor.textoOpcional("Nova localização:", a.getLocalizacao());
        try {
            service.atualizarArmazem(id, nome, local);
            Console.sucesso("Armazém atualizado com sucesso!");
        } catch (Exception e) {
            Console.erro(e.getMessage());
        }
        Console.pressEnter();
    }

    private void excluirArmazem() {
        Console.subtitulo("EXCLUIR ARMAZÉM");
        listarArmazensResumido();
        int id = Leitor.inteiro("ID do armazém a excluir:");
        Optional<Armazem> opt = service.buscarArmazem(id);
        if (opt.isEmpty()) {
            Console.erro("Armazém não encontrado.");
            Console.pressEnter();
            return;
        }
        Console.aviso("Você está prestes a excluir: " + opt.get().getNome());
        if (Leitor.confirmar("Confirmar exclusão?")) {
            try {
                service.excluirArmazem(id);
                Console.sucesso("Armazém excluído com sucesso!");
            } catch (Exception e) {
                Console.erro(e.getMessage());
            }
        } else {
            Console.info("Operação cancelada.");
        }
        Console.pressEnter();
    }

    private void listarArmazensResumido() {
        List<Armazem> lista = service.listarArmazens();
        if (!lista.isEmpty()) {
            System.out.println();
            for (Armazem a : lista) {
                Console.itemLista(String.format("%s#%d%s %s — %s",
                        Console.BOLD_CYAN, a.getId(), Console.WHITE,
                        a.getNome(), a.getLocalizacao()));
            }
            System.out.println();
        }
    }
}
