package biblioteca.repository;

import biblioteca.model.Livro;
import java.util.*;
import java.util.stream.Collectors;

public class LivroRepository {
    private Map<String, Livro> livros = new LinkedHashMap<>();

    public void salvar(Livro livro) {
        livros.put(livro.getIsbn(), livro);
    }

    public Optional<Livro> buscarPorIsbn(String isbn) {
        return Optional.ofNullable(livros.get(isbn));
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        return livros.values().stream()
            .filter(l -> l.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Livro> buscarPorAutor(String autor) {
        return livros.values().stream()
            .filter(l -> l.getAutor().toLowerCase().contains(autor.toLowerCase()))
            .collect(Collectors.toList());
    }

    public boolean deletar(String isbn) {
        return livros.remove(isbn) != null;
    }

    public List<Livro> listarTodos() {
        return new ArrayList<>(livros.values());
    }

    public boolean existe(String isbn) {
        return livros.containsKey(isbn);
    }
}
