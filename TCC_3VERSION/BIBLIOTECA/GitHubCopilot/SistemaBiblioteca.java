import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

class Livro {
    private String titulo;
    private String autor;
    private String isbn;

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }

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
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}

class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = dataEmprestimo.plusDays(7); // prazo de 7 dias
    }

    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }

    public double calcularMulta() {
        LocalDate hoje = LocalDate.now();
        if (hoje.isAfter(dataDevolucao)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataDevolucao, hoje);
            return diasAtraso * 2.0; // multa de R$2 por dia
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return "Livro: " + livro.getTitulo() + " | Usuário: " + usuario.getNome() +
               " | Devolução até: " + dataDevolucao;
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
    public void realizarEmprestimo(String isbn, String cpf) {
        Livro livro = livros.stream().filter(l -> l.getIsbn().equals(isbn)).findFirst().orElse(null);
        Usuario usuario = usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst().orElse(null);

        if (livro == null || usuario == null) {
            System.out.println("Livro ou usuário não encontrado!");
            return;
        }

        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimos.add(emprestimo);
        System.out.println("Empréstimo realizado: " + emprestimo);
    }

    // Finalizar empréstimo
    public void finalizarEmprestimo(String isbn, String cpf) {
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.getLivro().getIsbn().equals(isbn) && e.getUsuario().getCpf().equals(cpf))
                .findFirst().orElse(null);

        if (emprestimo == null) {
            System.out.println("Empréstimo não encontrado!");
            return;
        }

        double multa = emprestimo.calcularMulta();
        emprestimos.remove(emprestimo);

        if (multa > 0) {
            System.out.println("Devolução atrasada! Multa: R$" + multa);
        } else {
            System.out.println("Devolução realizada sem multa.");
        }
    }
}

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Exemplos de uso
        biblioteca.cadastrarLivro(new Livro("Dom Casmurro", "Machado de Assis", "123"));
        biblioteca.cadastrarUsuario(new Usuario("Maria", "11111111111"));

        biblioteca.realizarEmprestimo("123", "11111111111");

        // Simular devolução
        biblioteca.finalizarEmprestimo("123", "11111111111");
    }
}
