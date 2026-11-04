package restaurante.service;

import restaurante.model.Alimento;
import restaurante.repository.AlimentoRepository;
import restaurante.util.ConsoleUI;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class AlimentoService {
    private static AlimentoService instancia;
    private AlimentoRepository repo;

    private AlimentoService() {
        this.repo = AlimentoRepository.getInstance();
    }

    public static AlimentoService getInstance() {
        if (instancia == null) instancia = new AlimentoService();
        return instancia;
    }

    public void cadastrarAlimento(Scanner scanner) {
        ConsoleUI.titulo("➕  CADASTRAR NOVO ALIMENTO");

        String nome = ConsoleUI.lerString("Nome do alimento");
        if (nome.isEmpty()) { ConsoleUI.erro("Nome é obrigatório."); return; }

        System.out.println("\n  Categorias existentes: " + repo.listarCategorias());
        String categoria = ConsoleUI.lerString("Categoria (ex: Lanches, Bebidas, Sobremesas)");
        if (categoria.isEmpty()) categoria = "Geral";

        double preco = ConsoleUI.lerDouble("Preço (R$)");
        String descricao = ConsoleUI.lerStringOpcional("Descrição breve");

        Alimento alimento = new Alimento(nome, categoria, preco, descricao);
        repo.salvar(alimento);

        ConsoleUI.sucesso("Alimento cadastrado com sucesso!");
        ConsoleUI.info("ID gerado: " + alimento.getId());
        System.out.println("  " + alimento);
    }

    public void listarCardapio() {
        ConsoleUI.titulo("📖  CARDÁPIO COMPLETO");

        List<String> categorias = repo.listarCategorias();
        if (categorias.isEmpty()) { ConsoleUI.info("Nenhum alimento cadastrado."); return; }

        for (String cat : categorias) {
            ConsoleUI.subtitulo(cat.toUpperCase());
            System.out.printf("  %-10s %-28s %-12s %s%n", "ID", "Nome", "Preço", "Descrição");
            ConsoleUI.linhaSimples();
            repo.buscarPorCategoria(cat).forEach(a -> {
                String disp = a.isDisponivel() ? ConsoleUI.GREEN + "✓" + ConsoleUI.RESET : ConsoleUI.RED + "✗" + ConsoleUI.RESET;
                System.out.printf("  %-10s %-28s R$ %-9.2f %s  %s%n",
                        a.getId(), a.getNome(), a.getPreco(), a.getDescricao(), disp);
            });
        }
        ConsoleUI.linhaSimples();
        System.out.println("  Total: " + repo.totalAlimentos() + " itens cadastrados.");
    }

    public void editarAlimento(Scanner scanner) {
        ConsoleUI.titulo("✏️  EDITAR ALIMENTO");
        listarCardapio();

        String id = ConsoleUI.lerString("ID do alimento para editar");
        Optional<Alimento> opt = repo.buscarPorId(id);
        if (opt.isEmpty()) { ConsoleUI.erro("Alimento não encontrado."); return; }

        Alimento alimento = opt.get();
        System.out.println("\n  Alimento atual: " + alimento);
        System.out.println();

        ConsoleUI.subtitulo("O QUE DESEJA EDITAR?");
        ConsoleUI.opcaoMenu(1, "Nome (" + alimento.getNome() + ")");
        ConsoleUI.opcaoMenu(2, "Categoria (" + alimento.getCategoria() + ")");
        ConsoleUI.opcaoMenu(3, "Preço (R$ " + String.format("%.2f", alimento.getPreco()) + ")");
        ConsoleUI.opcaoMenu(4, "Descrição (" + alimento.getDescricao() + ")");
        ConsoleUI.opcaoMenu(5, "Disponibilidade (" + (alimento.isDisponivel() ? "Disponível" : "Indisponível") + ")");
        ConsoleUI.opcaoMenu(0, "Cancelar");

        int opcao = ConsoleUI.lerInteiro("Opção", 0, 5);
        switch (opcao) {
            case 1 -> {
                String novo = ConsoleUI.lerString("Novo nome");
                if (!novo.isEmpty()) { alimento.setNome(novo); ConsoleUI.sucesso("Nome atualizado."); }
            }
            case 2 -> {
                String nova = ConsoleUI.lerString("Nova categoria");
                if (!nova.isEmpty()) { alimento.setCategoria(nova); ConsoleUI.sucesso("Categoria atualizada."); }
            }
            case 3 -> {
                double novoPreco = ConsoleUI.lerDouble("Novo preço (R$)");
                alimento.setPreco(novoPreco);
                ConsoleUI.sucesso("Preço atualizado para R$ " + String.format("%.2f", novoPreco));
            }
            case 4 -> {
                String nova = ConsoleUI.lerString("Nova descrição");
                alimento.setDescricao(nova);
                ConsoleUI.sucesso("Descrição atualizada.");
            }
            case 5 -> {
                alimento.setDisponivel(!alimento.isDisponivel());
                ConsoleUI.sucesso("Disponibilidade: " + (alimento.isDisponivel() ? "✓ Disponível" : "✗ Indisponível"));
            }
            case 0 -> ConsoleUI.info("Edição cancelada.");
        }
    }

    public void removerAlimento(Scanner scanner) {
        ConsoleUI.titulo("🗑️  REMOVER ALIMENTO");
        listarCardapio();

        String id = ConsoleUI.lerString("ID do alimento para remover");
        Optional<Alimento> opt = repo.buscarPorId(id);
        if (opt.isEmpty()) { ConsoleUI.erro("Alimento não encontrado."); return; }

        System.out.println("  Alimento: " + opt.get());
        if (ConsoleUI.confirmar("Confirmar remoção?")) {
            repo.remover(id);
            ConsoleUI.sucesso("Alimento removido.");
        } else {
            ConsoleUI.info("Operação cancelada.");
        }
    }

    public void alternarDisponibilidade(Scanner scanner) {
        ConsoleUI.titulo("🔄  ALTERAR DISPONIBILIDADE");
        listarCardapio();

        String id = ConsoleUI.lerString("ID do alimento");
        Optional<Alimento> opt = repo.buscarPorId(id);
        if (opt.isEmpty()) { ConsoleUI.erro("Alimento não encontrado."); return; }

        Alimento alimento = opt.get();
        alimento.setDisponivel(!alimento.isDisponivel());
        ConsoleUI.sucesso(alimento.getNome() + ": " + (alimento.isDisponivel() ? "✓ Disponível" : "✗ Indisponível"));
    }
}
