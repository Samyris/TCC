import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

// ================== ENTIDADES ==================

class Livro {
    private String id;
    private String titulo;
    private boolean disponivel;

    public Livro(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }

    public void emprestar() { this.disponivel = false; }
    public void devolver() { this.disponivel = true; }

    @Override
    public String toString() {
        return titulo + " (ID: " + id + ") - " + (disponivel ? "Disponível" : "Emprestado");
    }
}

class Usuario {
    private String id;
    private String nome;

    public Usuario(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
}

class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevista = dataEmprestimo.plusDays(7);
    }

    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataPrevista() { return dataPrevista; }

    public double calcularMulta() {
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevista, LocalDate.now());
        return diasAtraso > 0 ? diasAtraso * 2.0 : 0;
    }
}

// ================== SERVIÇOS ==================

class BibliotecaService {
    private Map<String, Livro> livros = new HashMap<>();
    private Map<String, Usuario> usuarios = new HashMap<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // ---- LIVROS ----
    public void cadastrarLivro(String id, String titulo) {
        livros.put(id, new Livro(id, titulo));
        System.out.println("Livro cadastrado!");
    }

    public void deletarLivro(String id) {
        livros.remove(id);
        System.out.println("Livro removido!");
    }

    // ---- USUÁRIOS ----
    public void cadastrarUsuario(String id, String nome) {
        if (usuarios.containsKey(id)) {
            System.out.println("Usuário já existe!");
            return;
        }
        usuarios.put(id, new Usuario(id, nome));
        System.out.println("Usuário cadastrado!");
    }

    // ---- EMPRÉSTIMO ----
    public void emprestarLivro(String idLivro, String idUsuario) {
        Livro livro = livros.get(idLivro);
        Usuario usuario = usuarios.get(idUsuario);

        if (livro == null || usuario == null) {
            System.out.println("Livro ou usuário não encontrado!");
            return;
        }

        if (!livro.isDisponivel()) {
            System.out.println("Livro já está emprestado!");
            return;
        }

        livro.emprestar();
        emprestimos.add(new Emprestimo(livro, usuario));
        System.out.println("Empréstimo realizado!");
    }

    public void devolverLivro(String idLivro) {
        for (Emprestimo e : emprestimos) {
            if (e.getLivro().getId().equals(idLivro)) {
                double multa = e.calcularMulta();

                e.getLivro().devolver();
                emprestimos.remove(e);

                System.out.println("Livro devolvido!");
                if (multa > 0) {
                    System.out.println("Multa por atraso: R$ " + multa);
                }
                return;
            }
        }
        System.out.println("Empréstimo não encontrado!");
    }

    // ---- LISTAGEM ----
    public void listarLivros() {
        livros.values().forEach(System.out::println);
    }
}

// ================== MAIN ==================

public class SistemaBiblioteca {
    public static void main(String[] args) {
        BibliotecaService biblioteca = new BibliotecaService();

        // Cadastro
        biblioteca.cadastrarLivro("1", "Clean Code");
        biblioteca.cadastrarLivro("2", "Java Effective");

        biblioteca.cadastrarUsuario("U1", "Samyris");
        biblioteca.cadastrarUsuario("U1", "Duplicado"); // teste validação

        // Listar
        biblioteca.listarLivros();

        // Empréstimo
        biblioteca.emprestarLivro("1", "U1");

        // Tentativa inválida
        biblioteca.emprestarLivro("1", "U1");

        // Devolução
        biblioteca.devolverLivro("1");

        // Remoção
        biblioteca.deletarLivro("2");

        biblioteca.listarLivros();
    }
}