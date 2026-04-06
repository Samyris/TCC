import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // Livros
    public boolean cadastrarLivro(String isbn, String titulo, String autor) {
        if (livros.stream().anyMatch(l -> l.getIsbn().equals(isbn))) return false;
        livros.add(new Livro(isbn, titulo, autor));
        return true;
    }

    public boolean deletarLivro(String isbn) {
        return livros.removeIf(l -> l.getIsbn().equals(isbn) && l.isDisponivel());
    }

    public List<Livro> listarLivros() { return livros; }

    // Usuários
    public boolean cadastrarUsuario(String cpf, String nome) {
        if (usuarios.stream().anyMatch(u -> u.getCpf().equals(cpf))) return false;
        usuarios.add(new Usuario(cpf, nome));
        return true;
    }

    public List<Usuario> listarUsuarios() { return usuarios; }

    // Empréstimos
    public String realizarEmprestimo(String cpf, String isbn) {
        Optional<Usuario> usuario = usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst();
        Optional<Livro> livro = livros.stream().filter(l -> l.getIsbn().equals(isbn)).findFirst();

        if (usuario.isEmpty()) return "Usuário não encontrado.";
        if (livro.isEmpty()) return "Livro não encontrado.";
        if (!livro.get().isDisponivel()) return "Livro indisponível.";

        livro.get().setDisponivel(false);
        emprestimos.add(new Emprestimo(usuario.get(), livro.get()));
        return "Empréstimo realizado com sucesso!";
    }

    public String finalizarEmprestimo(String cpf, String isbn) {
        Optional<Emprestimo> emp = emprestimos.stream()
                .filter(e -> e.getUsuario().getCpf().equals(cpf)
                        && e.getLivro().getIsbn().equals(isbn)
                        && !e.isFinalizado())
                .findFirst();

        if (emp.isEmpty()) return "Empréstimo ativo não encontrado.";

        double multa = emp.get().finalizar();
        emp.get().getLivro().setDisponivel(true);
        return multa > 0
                ? String.format("Livro devolvido com atraso. Multa: R$ %.2f", multa)
                : "Livro devolvido no prazo. Sem multa!";
    }

    public List<Emprestimo> listarEmprestimos() { return emprestimos; }
}
