import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {
    private Map<String, Livro> livros;
    private Map<String, Usuario> usuarios;
    private List<Emprestimo> emprestimos;
    private Scanner scanner;
    private static final int DIAS_EMPRIESTIMO = 14;

    public Biblioteca() {
        this.livros = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.emprestimos = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void executar() {
        while (true) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    deletarLivro();
                    break;
                case 3:
                    cadastrarUsuario();
                    break;
                case 4:
                    realizarEmprestimo();
                    break;
                case 5:
                    finalizarEmprestimo();
                    break;
                case 6:
                    listarLivros();
                    break;
                case 7:
                    listarUsuarios();
                    break;
                case 8:
                    listarEmprestimosAtivos();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void exibirMenu() {
        System.out.println("\n=== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA ===");
        System.out.println("1. Cadastrar Livro");
        System.out.println("2. Deletar Livro");
        System.out.println("3. Cadastrar Usuário");
        System.out.println("4. Realizar Empréstimo");
        System.out.println("5. Finalizar Empréstimo");
        System.out.println("6. Listar Livros");
        System.out.println("7. Listar Usuários");
        System.out.println("8. Listar Empréstimos Ativos");
        System.out.println("0. Sair");
    }

    private void cadastrarLivro() {
        System.out.println("\n--- CADASTRO DE LIVRO ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Ano de Publicação: ");
        int ano = lerInteiro("");

        Livro livro = new Livro(titulo, autor, isbn, ano);
        livros.put(livro.getId(), livro);
        System.out.println("Livro cadastrado com sucesso! ID: " + livro.getId().substring(0, 8));
    }

    private void deletarLivro() {
        System.out.println("\n--- DELETAR LIVRO ---");
        listarLivros();
        
        if (livros.isEmpty()) {
            return;
        }
        
        System.out.print("Digite o ID do livro: ");
        String id = scanner.nextLine();
        
        Livro livro = livros.get(id);
        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return;
        }
        
        if (!livro.isDisponivel()) {
            System.out.println("Não é possível deletar um livro emprestado!");
            return;
        }
        
        livros.remove(id);
        System.out.println("Livro deletado com sucesso!");
    }

    private void cadastrarUsuario() {
        System.out.println("\n--- CADASTRO DE USUÁRIO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        // Validar se usuário já existe
        if (usuarioExiste(email)) {
            System.out.println("Erro: Já existe um usuário cadastrado com este email!");
            return;
        }
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        Usuario usuario = new Usuario(nome, email, telefone);
        usuarios.put(usuario.getId(), usuario);
        System.out.println("Usuário cadastrado com sucesso! ID: " + usuario.getId().substring(0, 8));
    }
    
    private boolean usuarioExiste(String email) {
        return usuarios.values().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    private void realizarEmprestimo() {
        System.out.println("\n--- REALIZAR EMPRÉSTIMO ---");
        
        // Listar usuários
        System.out.println("\nUsuários disponíveis:");
        listarUsuarios();
        
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado!");
            return;
        }
        
        System.out.print("Digite o ID do usuário: ");
        String usuarioId = scanner.nextLine();
        Usuario usuario = usuarios.get(usuarioId);
        
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }
        
        // Verificar multa pendente
        if (usuario.getMultaPendente() > 0) {
            System.out.printf("Usuário possui multa pendente de R$ %.2f. Não pode realizar novo empréstimo!\n", 
                    usuario.getMultaPendente());
            return;
        }
        
        // Listar livros disponíveis
        System.out.println("\nLivros disponíveis:");
        List<Livro> livrosDisponiveis = livros.values().stream()
                .filter(Livro::isDisponivel)
                .collect(Collectors.toList());
        
        if (livrosDisponiveis.isEmpty()) {
            System.out.println("Nenhum livro disponível para empréstimo!");
            return;
        }
        
        for (Livro livro : livrosDisponiveis) {
            System.out.println(livro);
        }
        
        System.out.print("Digite o ID do livro: ");
        String livroId = scanner.nextLine();
        Livro livro = livros.get(livroId);
        
        if (livro == null || !livro.isDisponivel()) {
            System.out.println("Livro não disponível para empréstimo!");
            return;
        }
        
        // Realizar empréstimo
        Emprestimo emprestimo = new Emprestimo(livroId, usuarioId, LocalDate.now(), DIAS_EMPRIESTIMO);
        emprestimo.setId(UUID.randomUUID().toString());
        emprestimos.add(emprestimo);
        
        livro.setDisponivel(false);
        livro.setUsuarioEmprestimoId(usuarioId);
        livro.setDataEmprestimo(LocalDate.now());
        livro.setDataDevolucaoPrevista(LocalDate.now().plusDays(DIAS_EMPRIESTIMO));
        
        usuario.adicionarLivroEmprestado(livroId);
        
        System.out.println("Empréstimo realizado com sucesso!");
        System.out.println("Data de devolução prevista: " + livro.getDataDevolucaoPrevista());
    }

    private void finalizarEmprestimo() {
        System.out.println("\n--- FINALIZAR EMPRÉSTIMO ---");
        
        listarEmprestimosAtivos();
        
        if (emprestimos.stream().noneMatch(Emprestimo::isAtivo)) {
            System.out.println("Nenhum empréstimo ativo!");
            return;
        }
        
        System.out.print("Digite o ID do empréstimo: ");
        String emprestimoId = scanner.nextLine();
        
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.getId().equals(emprestimoId) && e.isAtivo())
                .findFirst()
                .orElse(null);
        
        if (emprestimo == null) {
            System.out.println("Empréstimo não encontrado ou já finalizado!");
            return;
        }
        
        // Calcular multa
        emprestimo.setDataDevolucaoReal(LocalDate.now());
        double multa = emprestimo.calcularMulta();
        emprestimo.setAtivo(false);
        
        // Atualizar livro
        Livro livro = livros.get(emprestimo.getLivroId());
        livro.setDisponivel(true);
        livro.setUsuarioEmprestimoId(null);
        livro.setDataEmprestimo(null);
        livro.setDataDevolucaoPrevista(null);
        
        // Atualizar usuário
        Usuario usuario = usuarios.get(emprestimo.getUsuarioId());
        usuario.removerLivroEmprestado(emprestimo.getLivroId());
        
        if (multa > 0) {
            usuario.setMultaPendente(usuario.getMultaPendente() + multa);
            System.out.printf("Livro devolvido com atraso! Multa gerada: R$ %.2f\n", multa);
            System.out.printf("Multa total pendente do usuário: R$ %.2f\n", usuario.getMultaPendente());
        } else {
            System.out.println("Livro devolvido no prazo! Nenhuma multa gerada.");
        }
        
        System.out.println("Empréstimo finalizado com sucesso!");
    }
    
    private void listarLivros() {
        System.out.println("\n--- LISTA DE LIVROS ---");
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        
        for (Livro livro : livros.values()) {
            System.out.println(livro);
            if (!livro.isDisponivel()) {
                System.out.println("  → Emprestado para: " + 
                        usuarios.get(livro.getUsuarioEmprestimoId()).getNome());
                System.out.println("  → Data prevista devolução: " + livro.getDataDevolucaoPrevista());
            }
        }
    }
    
    private void listarUsuarios() {
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        
        for (Usuario usuario : usuarios.values()) {
            System.out.println(usuario);
            if (!usuario.getLivrosEmprestados().isEmpty()) {
                System.out.println("  → Livros emprestados: " + usuario.getLivrosEmprestados().size());
            }
        }
    }
    
    private void listarEmprestimosAtivos() {
        System.out.println("\n--- EMPRÉSTIMOS ATIVOS ---");
        List<Emprestimo> ativos = emprestimos.stream()
                .filter(Emprestimo::isAtivo)
                .collect(Collectors.toList());
        
        if (ativos.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo.");
            return;
        }
        
        for (Emprestimo emp : ativos) {
            Livro livro = livros.get(emp.getLivroId());
            Usuario usuario = usuarios.get(emp.getUsuarioId());
            System.out.printf("ID: %s | Livro: %s | Usuário: %s | Data: %s | Previsão: %s\n",
                    emp.getId().substring(0, 8),
                    livro != null ? livro.getTitulo() : "N/A",
                    usuario != null ? usuario.getNome() : "N/A",
                    emp.getDataEmprestimo(),
                    emp.getDataDevolucaoPrevista());
        }
    }
    
    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
}