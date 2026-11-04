import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean emprestado;

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.emprestado = false;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public boolean isEmprestado() { return emprestado; }
    public void setEmprestado(boolean emprestado) { this.emprestado = emprestado; }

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
        this.dataDevolucao = null;
        livro.setEmprestado(true);
    }

    public void finalizarEmprestimo() {
        this.dataDevolucao = LocalDate.now();
        livro.setEmprestado(false);
    }

    public double calcularMulta() {
        if (dataDevolucao == null) return 0;
        long dias = ChronoUnit.DAYS.between(dataEmprestimo, dataDevolucao);
        long atraso = dias - 7; // prazo de 7 dias
        return atraso > 0 ? atraso * 2.0 : 0; // multa de R$2 por dia
    }

    @Override
    public String toString() {
        return "Livro: " + livro.getTitulo() + " | Usuário: " + usuario.getNome() +
               " | Data Empréstimo: " + dataEmprestimo +
               (dataDevolucao != null ? " | Devolvido em: " + dataDevolucao : "");
    }
}

class Biblioteca {
    private Map<String, Livro> livros = new HashMap<>();
    private Map<String, Usuario> usuarios = new HashMap<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        livros.put(livro.getIsbn(), livro);
        System.out.println("Livro cadastrado: " + livro);
    }

    public void deletarLivro(String isbn) {
        if (livros.containsKey(isbn)) {
            livros.remove(isbn);
            System.out.println("Livro removido com sucesso.");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (usuarios.containsKey(usuario.getCpf())) {
            System.out.println("Usuário já cadastrado!");
        } else {
            usuarios.put(usuario.getCpf(), usuario);
            System.out.println("Usuário cadastrado: " + usuario);
        }
    }

    public void realizarEmprestimo(String isbn, String cpf) {
        Livro livro = livros.get(isbn);
        Usuario usuario = usuarios.get(cpf);

        if (livro == null || usuario == null) {
            System.out.println("Livro ou usuário não encontrado.");
            return;
        }
        if (livro.isEmprestado()) {
            System.out.println("Livro já está emprestado.");
            return;
        }

        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimos.add(emprestimo);
        System.out.println("Empréstimo realizado: " + emprestimo);
    }

    public void finalizarEmprestimo(String isbn, String cpf) {
        for (Emprestimo e : emprestimos) {
            if (e.toString().contains(isbn) && e.toString().contains(cpf) && e.calcularMulta() == 0) {
                e.finalizarEmprestimo();
                double multa = e.calcularMulta();
                System.out.println("Empréstimo finalizado. Multa: R$" + multa);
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
        biblioteca.cadastrarUsuario(new Usuario("Maria", "111"));
        biblioteca.cadastrarUsuario(new Usuario("João", "222"));

        // Empréstimo
        biblioteca.realizarEmprestimo("123", "111");

        // Finalizar empréstimo (simulando devolução após alguns dias)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        biblioteca.finalizarEmprestimo("123", "111");
    }
}
