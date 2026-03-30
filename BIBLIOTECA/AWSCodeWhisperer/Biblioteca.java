import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro);
    }

    public void deletarLivro(String isbn) {
        boolean removido = livros.removeIf(l -> l.getIsbn().equals(isbn));
        System.out.println(removido ? "Livro removido: ISBN " + isbn : "Livro não encontrado: ISBN " + isbn);
    }

    public void cadastrarUsuario(Usuario usuario) {
        boolean existe = usuarios.stream().anyMatch(u -> u.getCpf().equals(usuario.getCpf()));
        if (existe) {
            System.out.println("Usuário já cadastrado: " + usuario.getCpf());
            return;
        }
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado: " + usuario);
    }

    public void realizarEmprestimo(String cpf, String isbn) {
        Usuario usuario = usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst().orElse(null);
        Livro livro = livros.stream().filter(l -> l.getIsbn().equals(isbn) && l.isDisponivel()).findFirst().orElse(null);

        if (usuario == null) { System.out.println("Usuário não encontrado: " + cpf); return; }
        if (livro == null) { System.out.println("Livro indisponível ou não encontrado: " + isbn); return; }

        Emprestimo e = new Emprestimo(usuario, livro);
        emprestimos.add(e);
        System.out.println("Empréstimo realizado: " + e);
    }

    public void finalizarEmprestimo(String isbn) {
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.isAtivo() && e.getLivro().getIsbn().equals(isbn))
                .findFirst().orElse(null);

        if (emprestimo == null) { System.out.println("Empréstimo ativo não encontrado para ISBN: " + isbn); return; }

        double multa = emprestimo.finalizar();
        System.out.println("Devolução registrada: " + emprestimo);
        System.out.println(multa > 0 ? "Multa por atraso: R$ " + multa : "Sem multa.");
    }
}
