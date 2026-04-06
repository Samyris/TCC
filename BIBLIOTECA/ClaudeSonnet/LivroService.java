import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LivroService {
    private List<Livro> livros = new ArrayList<>();

    public String cadastrar(String isbn, String titulo, String autor, String genero, int ano) {
        if (buscarPorIsbn(isbn).isPresent()) {
            return "ERRO: Já existe um livro com o ISBN '" + isbn + "'.";
        }
        livros.add(new Livro(isbn, titulo, autor, genero, ano));
        return "OK: Livro '" + titulo + "' cadastrado com sucesso!";
    }

    public String deletar(String isbn) {
        Optional<Livro> opt = buscarPorIsbn(isbn);
        if (opt.isEmpty()) return "ERRO: Livro com ISBN '" + isbn + "' não encontrado.";
        Livro livro = opt.get();
        if (!livro.isDisponivel()) return "ERRO: O livro está emprestado e não pode ser removido.";
        livros.remove(livro);
        return "OK: Livro '" + livro.getTitulo() + "' removido com sucesso!";
    }

    public Optional<Livro> buscarPorIsbn(String isbn) {
        return livros.stream().filter(l -> l.getIsbn().equalsIgnoreCase(isbn)).findFirst();
    }

    public List<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }

    public List<Livro> listarDisponiveis() {
        return livros.stream().filter(Livro::isDisponivel).toList();
    }
}
