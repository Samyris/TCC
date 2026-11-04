package biblioteca.service;

import biblioteca.model.Livro;
import biblioteca.repository.EmprestimoRepository;
import biblioteca.repository.LivroRepository;
import biblioteca.util.Console;
import biblioteca.util.Validador;
import java.util.List;

public class LivroService {
    private LivroRepository livroRepo;
    private EmprestimoRepository emprestimoRepo;

    public LivroService(LivroRepository livroRepo, EmprestimoRepository emprestimoRepo) {
        this.livroRepo = livroRepo;
        this.emprestimoRepo = emprestimoRepo;
    }

    public boolean cadastrar(String isbn, String titulo, String autor, String categoria, int ano, int quantidade) {
        if (!Validador.validarIsbn(isbn)) {
            Console.erro("ISBN inválido. Use formato ISBN-10 ou ISBN-13.");
            return false;
        }
        if (livroRepo.existe(isbn)) {
            Console.erro("Livro com ISBN " + isbn + " já está cadastrado.");
            return false;
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            Console.erro("Título não pode ser vazio.");
            return false;
        }
        if (autor == null || autor.trim().isEmpty()) {
            Console.erro("Autor não pode ser vazio.");
            return false;
        }
        if (!Validador.validarAno(ano)) {
            Console.erro("Ano de publicação inválido.");
            return false;
        }
        if (quantidade <= 0) {
            Console.erro("Quantidade deve ser maior que zero.");
            return false;
        }

        Livro livro = new Livro(isbn, titulo.trim(), autor.trim(), categoria.trim(), ano, quantidade);
        livroRepo.salvar(livro);
        Console.sucesso("Livro \"" + titulo + "\" cadastrado com sucesso!");
        return true;
    }

    public boolean deletar(String isbn) {
        if (!livroRepo.existe(isbn)) {
            Console.erro("Livro com ISBN " + isbn + " não encontrado.");
            return false;
        }
        List<?> emprestimosAtivos = emprestimoRepo.buscarEmprestimosAtivosPorIsbn(isbn);
        if (!emprestimosAtivos.isEmpty()) {
            Console.erro("Não é possível deletar: o livro possui " + emprestimosAtivos.size() + " empréstimo(s) ativo(s).");
            return false;
        }
        livroRepo.deletar(isbn);
        Console.sucesso("Livro removido com sucesso.");
        return true;
    }

    public void listarTodos() {
        List<Livro> livros = livroRepo.listarTodos();
        if (livros.isEmpty()) {
            Console.aviso("Nenhum livro cadastrado.");
            return;
        }
        System.out.println();
        for (Livro l : livros) {
            Console.separador();
            System.out.println(l);
        }
        Console.separador();
        Console.info("Total: " + livros.size() + " livro(s).");
    }

    public void buscarPorTitulo(String titulo) {
        List<Livro> livros = livroRepo.buscarPorTitulo(titulo);
        if (livros.isEmpty()) {
            Console.aviso("Nenhum livro encontrado com título contendo \"" + titulo + "\".");
            return;
        }
        for (Livro l : livros) {
            Console.separador();
            System.out.println(l);
        }
        Console.separador();
    }

    public void buscarPorAutor(String autor) {
        List<Livro> livros = livroRepo.buscarPorAutor(autor);
        if (livros.isEmpty()) {
            Console.aviso("Nenhum livro encontrado com autor contendo \"" + autor + "\".");
            return;
        }
        for (Livro l : livros) {
            Console.separador();
            System.out.println(l);
        }
        Console.separador();
    }

    public LivroRepository getRepo() { return livroRepo; }
}
