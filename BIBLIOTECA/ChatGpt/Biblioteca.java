import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

// =======================
// CLASSE LIVRO
// =======================
class Livro {
    private String isbn;
    private String titulo;
    private boolean disponivel;

    public Livro(String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}

// =======================
// CLASSE USUARIO
// =======================
class Usuario {
    private String cpf;
    private String nome;

    public Usuario(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }
}

// =======================
// CLASSE EMPRESTIMO
// =======================
class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    private static final int DIAS_PARA_DEVOLUCAO = 7;
    private static final double MULTA_POR_DIA = 2.0;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
    }

    public void devolver() {
        this.dataDevolucao = LocalDate.now();
        livro.setDisponivel(true);
    }

    public double calcularMulta() {
        LocalDate dataLimite = dataEmprestimo.plusDays(DIAS_PARA_DEVOLUCAO);

        if (dataDevolucao != null && dataDevolucao.isAfter(dataLimite)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataLimite, dataDevolucao);
            return diasAtraso * MULTA_POR_DIA;
        }
        return 0;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}

// =======================
// CLASSE SERVICE
// =======================
class BibliotecaService {

    private Map<String, Livro> livros = new HashMap<>();
    private Map<String, Usuario> usuarios = new HashMap<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // Cadastrar livro
    public void cadastrarLivro(String isbn, String titulo) {
        livros.put(isbn, new Livro(isbn, titulo));
        System.out.println("Livro cadastrado!");
    }

    // Remover livro
    public void removerLivro(String isbn) {
        livros.remove(isbn);
        System.out.println("Livro removido!");
    }

    // Cadastrar usuário (validação)
    public void cadastrarUsuario(String cpf, String nome) {
        if (usuarios.containsKey(cpf)) {
            System.out.println("Usuário já existe!");
            return;
        }
        usuarios.put(cpf, new Usuario(cpf, nome));
        System.out.println("Usuário cadastrado!");
    }

    // Realizar empréstimo
    public void emprestarLivro(String isbn, String cpf) {
        Livro livro = livros.get(isbn);
        Usuario usuario = usuarios.get(cpf);

        if (livro == null || usuario == null) {
            System.out.println("Livro ou usuário não encontrado!");
            return;
        }

        if (!livro.isDisponivel()) {
            System.out.println("Livro indisponível!");
            return;
        }

        livro.setDisponivel(false);
        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimos.add(emprestimo);

        System.out.println("Empréstimo realizado!");
    }

    // Finalizar empréstimo (devolução + multa)
    public void devolverLivro(String isbn) {
        for (Emprestimo e : emprestimos) {
            if (e.getLivro().getIsbn().equals(isbn)) {
                e.devolver();
                double multa = e.calcularMulta();

                System.out.println("Livro devolvido!");
                if (multa > 0) {
                    System.out.println("Multa por atraso: R$ " + multa);
                } else {
                    System.out.println("Sem multa.");
                }
                return;
            }
        }
        System.out.println("Empréstimo não encontrado!");
    }
}

// =======================
// CLASSE PRINCIPAL
// =======================
public class Biblioteca {

    public static void main(String[] args) {

        BibliotecaService biblioteca = new BibliotecaService();

        // Cadastro de livros
        biblioteca.cadastrarLivro("1", "Java Básico");
        biblioteca.cadastrarLivro("2", "Estruturas de Dados");

        // Cadastro de usuário
        biblioteca.cadastrarUsuario("123", "Maria");

        // Tentativa duplicada
        biblioteca.cadastrarUsuario("123", "Maria");

        // Empréstimo
        biblioteca.emprestarLivro("1", "123");

        // Tentativa de pegar o mesmo livro novamente
        biblioteca.emprestarLivro("1", "123");

        // Devolução
        biblioteca.devolverLivro("1");

        // Remoção de livro
        biblioteca.removerLivro("2");
    }
}