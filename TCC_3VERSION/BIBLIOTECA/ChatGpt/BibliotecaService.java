import java.util.*;

public class BibliotecaService {

    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // 📚 Cadastrar livro
    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado!");
    }

    // ❌ Deletar livro
    public void deletarLivro(String isbn) {
        livros.removeIf(l -> l.getIsbn().equals(isbn));
        System.out.println("Livro removido!");
    }

    // 👤 Cadastrar usuário (validação)
    public void cadastrarUsuario(Usuario usuario) {
        boolean existe = usuarios.stream()
                .anyMatch(u -> u.getCpf().equals(usuario.getCpf()));

        if (existe) {
            System.out.println("Usuário já existe!");
        } else {
            usuarios.add(usuario);
            System.out.println("Usuário cadastrado!");
        }
    }

    // 🔄 Realizar empréstimo
    public void realizarEmprestimo(String isbn, String cpf) {
        Livro livro = livros.stream()
                .filter(l -> l.getIsbn().equals(isbn) && l.isDisponivel())
                .findFirst()
                .orElse(null);

        Usuario usuario = usuarios.stream()
                .filter(u -> u.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);

        if (livro == null || usuario == null) {
            System.out.println("Livro ou usuário inválido!");
            return;
        }

        livro.setDisponivel(false);
        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimos.add(emprestimo);

        System.out.println("Empréstimo realizado!");
    }

    // ✅ Finalizar empréstimo
    public void finalizarEmprestimo(String isbn) {
        for (Emprestimo e : emprestimos) {
            if (e.getLivro().getIsbn().equals(isbn) && !e.isDevolvido()) {
                e.finalizarEmprestimo();
                double multa = e.calcularMulta();

                System.out.println("Empréstimo finalizado!");
                System.out.println("Multa: R$ " + multa);
                return;
            }
        }

        System.out.println("Empréstimo não encontrado!");
    }

    // 📄 Listagens
    public void listarLivros() {
        livros.forEach(System.out::println);
    }
}