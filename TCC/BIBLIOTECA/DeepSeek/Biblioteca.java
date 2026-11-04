import java.util.*;
import java.time.LocalDate;

public class Biblioteca {
    private Map<Integer, Livro> livros;
    private Map<Integer, Usuario> usuarios;
    private Map<Integer, Emprestimo> emprestimos;
    private int nextLivroId;
    private int nextUsuarioId;
    private int nextEmprestimoId;
    
    public Biblioteca() {
        this.livros = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.emprestimos = new HashMap<>();
        this.nextLivroId = 1;
        this.nextUsuarioId = 1;
        this.nextEmprestimoId = 1;
    }
    
    // CRUD Livros
    public void cadastrarLivro(String titulo, String autor, String isbn, int anoPublicacao) {
        Livro livro = new Livro(nextLivroId++, titulo, autor, isbn, anoPublicacao);
        livros.put(livro.getId(), livro);
        System.out.println("Livro cadastrado com sucesso! ID: " + livro.getId());
    }
    
    public void deletarLivro(int id) {
        if (livros.containsKey(id)) {
            Livro livro = livros.get(id);
            if (!livro.isDisponivel()) {
                System.out.println("Não é possível deletar um livro emprestado!");
                return;
            }
            livros.remove(id);
            System.out.println("Livro deletado com sucesso!");
        } else {
            System.out.println("Livro não encontrado!");
        }
    }
    
    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        System.out.println("\n=== LISTA DE LIVROS ===");
        for (Livro livro : livros.values()) {
            System.out.println(livro);
        }
    }
    
    public Livro buscarLivro(int id) {
        return livros.get(id);
    }
    
    // CRUD Usuários
    public void cadastrarUsuario(String nome, String email, String telefone, String endereco) {
        // Validar se usuário já existe pelo email
        for (Usuario usuario : usuarios.values()) {
            if (usuario.getEmail().equalsIgnoreCase(email)) {
                System.out.println("Erro: Já existe um usuário cadastrado com este email!");
                return;
            }
        }
        
        Usuario usuario = new Usuario(nextUsuarioId++, nome, email, telefone, endereco);
        usuarios.put(usuario.getId(), usuario);
        System.out.println("Usuário cadastrado com sucesso! ID: " + usuario.getId());
    }
    
    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("\n=== LISTA DE USUÁRIOS ===");
        for (Usuario usuario : usuarios.values()) {
            System.out.println(usuario);
        }
    }
    
    public Usuario buscarUsuario(int id) {
        return usuarios.get(id);
    }
    
    public Usuario buscarUsuarioPorEmail(String email) {
        for (Usuario usuario : usuarios.values()) {
            if (usuario.getEmail().equalsIgnoreCase(email)) {
                return usuario;
            }
        }
        return null;
    }
    
    // Gerenciamento de Empréstimos
    public void realizarEmprestimo(int idLivro, int idUsuario) {
        Livro livro = livros.get(idLivro);
        Usuario usuario = usuarios.get(idUsuario);
        
        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return;
        }
        
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }
        
        if (!livro.isDisponivel()) {
            System.out.println("Livro não está disponível para empréstimo!");
            return;
        }
        
        if (usuario.getQuantidadeLivrosEmprestados() >= 5) {
            System.out.println("Usuário já atingiu o limite máximo de 5 livros emprestados!");
            return;
        }
        
        Emprestimo emprestimo = new Emprestimo(nextEmprestimoId++, idLivro, idUsuario);
        emprestimos.put(emprestimo.getId(), emprestimo);
        
        livro.setDisponivel(false);
        livro.setIdUsuarioEmprestimo(idUsuario);
        livro.setDataDevolucaoPrevista(emprestimo.getDataDevolucaoPrevista());
        usuario.adicionarLivroEmprestado(idLivro);
        
        System.out.println("Empréstimo realizado com sucesso!");
        System.out.println("Data de devolução prevista: " + emprestimo.getDataDevolucaoPrevista());
        System.out.println("ID do Empréstimo: " + emprestimo.getId());
    }
    
    public void finalizarEmprestimo(int idEmprestimo) {
        Emprestimo emprestimo = emprestimos.get(idEmprestimo);
        
        if (emprestimo == null) {
            System.out.println("Empréstimo não encontrado!");
            return;
        }
        
        if (!emprestimo.isAtivo()) {
            System.out.println("Este empréstimo já foi finalizado!");
            return;
        }
        
        Livro livro = livros.get(emprestimo.getIdLivro());
        Usuario usuario = usuarios.get(emprestimo.getIdUsuario());
        
        if (livro == null || usuario == null) {
            System.out.println("Erro: Livro ou usuário não encontrado!");
            return;
        }
        
        emprestimo.setDataDevolucaoReal(LocalDate.now());
        emprestimo.setAtivo(false);
        
        livro.setDisponivel(true);
        livro.setIdUsuarioEmprestimo(-1);
        livro.setDataDevolucaoPrevista(null);
        usuario.removerLivroEmprestado(livro.getId());
        
        double multa = emprestimo.calcularMulta();
        if (multa > 0) {
            System.out.printf("Devolução realizada com atraso! Multa: R$ %.2f%n", multa);
        } else {
            System.out.println("Devolução realizada dentro do prazo! Sem multa.");
        }
    }
    
    public void calcularMultaEmprestimo(int idEmprestimo) {
        Emprestimo emprestimo = emprestimos.get(idEmprestimo);
        
        if (emprestimo == null) {
            System.out.println("Empréstimo não encontrado!");
            return;
        }
        
        if (emprestimo.isAtivo()) {
            System.out.println("Empréstimo ainda está ativo. Calcule a multa após a devolução.");
            return;
        }
        
        double multa = emprestimo.getMulta();
        long diasAtraso = emprestimo.getDiasAtraso();
        
        if (multa > 0) {
            System.out.printf("Multa por atraso: R$ %.2f (%d dias de atraso)%n", multa, diasAtraso);
        } else {
            System.out.println("Não há multa para este empréstimo.");
        }
    }
    
    public void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
            return;
        }
        System.out.println("\n=== LISTA DE EMPRÉSTIMOS ===");
        for (Emprestimo emprestimo : emprestimos.values()) {
            System.out.println(emprestimo);
        }
    }
    
    public void listarEmprestimosAtivos() {
        boolean encontrou = false;
        System.out.println("\n=== EMPRÉSTIMOS ATIVOS ===");
        for (Emprestimo emprestimo : emprestimos.values()) {
            if (emprestimo.isAtivo()) {
                System.out.println(emprestimo);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum empréstimo ativo.");
        }
    }
    
    public void listarLivrosDisponiveis() {
        boolean encontrou = false;
        System.out.println("\n=== LIVROS DISPONÍVEIS ===");
        for (Livro livro : livros.values()) {
            if (livro.isDisponivel()) {
                System.out.println(livro);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum livro disponível.");
        }
    }
}