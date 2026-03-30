import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel;

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
    }

    public String getIsbn() { return isbn; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (ISBN: " + isbn + ")";
    }
}

class Usuario {
    private String nome;
    private String cpf;

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}

class Emprestimo {
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Usuario usuario, Livro livro) {
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = null;
        livro.setDisponivel(false);
    }

    public void finalizarEmprestimo() {
        this.dataDevolucao = LocalDate.now();
        livro.setDisponivel(true);
    }

    public double calcularMulta() {
        if (dataDevolucao == null) return 0;
        long dias = ChronoUnit.DAYS.between(dataEmprestimo, dataDevolucao);
        long atraso = dias - 7; // prazo de 7 dias
        return atraso > 0 ? atraso * 2.0 : 0; // multa de R$2 por dia
    }

    @Override
    public String toString() {
        return "Empréstimo: " + livro + " para " + usuario +
               " em " + dataEmprestimo +
               (dataDevolucao != null ? ", devolvido em " + dataDevolucao : "");
    }
}

class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // Cadastro de livro
    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro);
    }

    // Deletar livro
    public void deletarLivro(String isbn) {
        livros.removeIf(l -> l.getIsbn().equals(isbn));
        System.out.println("Livro com ISBN " + isbn + " removido.");
    }

    // Cadastro de usuário com validação
    public void cadastrarUsuario(Usuario usuario) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(usuario.getCpf())) {
                System.out.println("Usuário já existe!");
                return;
            }
        }
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado: " + usuario);
    }

    // Realizar empréstimo
    public void realizarEmprestimo(String cpf, String isbn) {
        Usuario usuario = usuarios.stream()
                .filter(u -> u.getCpf().equals(cpf))
                .findFirst().orElse(null);

        Livro livro = livros.stream()
                .filter(l -> l.getIsbn().equals(isbn) && l.isDisponivel())
                .findFirst().orElse(null);

        if (usuario != null && livro != null) {
            Emprestimo e = new Emprestimo(usuario, livro);
            emprestimos.add(e);
            System.out.println("Empréstimo realizado: " + e);
        } else {
            System.out.println("Usuário ou livro inválido/disponível.");
        }
    }

    // Finalizar empréstimo
    public void finalizarEmprestimo(String isbn) {
        for (Emprestimo e : emprestimos) {
            if (e.toString().contains(isbn) && e.calcularMulta() == 0) {
                e.finalizarEmprestimo();
                System.out.println("Devolução realizada: " + e);
                System.out.println("Multa: R$" + e.calcularMulta());
                return;
            }
        }
        System.out.println("Empréstimo não encontrado.");
    }
}

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Cadastro de livros
        biblioteca.cadastrarLivro(new Livro("Dom Casmurro", "Machado de Assis", "123"));
        biblioteca.cadastrarLivro(new Livro("O Hobbit", "J.R.R. Tolkien", "456"));

        // Cadastro de usuários
        biblioteca.cadastrarUsuario(new Usuario("Ana", "111"));
        biblioteca.cadastrarUsuario(new Usuario("João", "222"));

        // Empréstimo
        biblioteca.realizarEmprestimo("111", "123");

        // Simulação de devolução atrasada
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        biblioteca.finalizarEmprestimo("123");
    }
}