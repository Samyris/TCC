
public class Main {

    public static void main(String[] args) {

        BibliotecaService service = new BibliotecaService();

        // Cadastrar livros
        service.cadastrarLivro(new Livro("Clean Code", "Robert C. Martin", "1"));
        service.cadastrarLivro(new Livro("Java POO", "Autor X", "2"));

        // Cadastrar usuários
        service.cadastrarUsuario(new Usuario("Ana", "123"));
        service.cadastrarUsuario(new Usuario("Ana", "123")); // duplicado

        // Listar livros
        service.listarLivros();

        // Empréstimo
        service.realizarEmprestimo("1", "123");

        // Finalizar empréstimo
        service.finalizarEmprestimo("1");
    }
}