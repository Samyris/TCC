public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Cadastro de livros
        biblioteca.cadastrarLivro(new Livro("Dom Casmurro", "Machado de Assis", "001"));
        biblioteca.cadastrarLivro(new Livro("O Hobbit", "J.R.R. Tolkien", "002"));
        biblioteca.cadastrarLivro(new Livro("1984", "George Orwell", "003"));

        System.out.println();

        // Deletar livro
        biblioteca.deletarLivro("003");
        biblioteca.deletarLivro("999"); // inexistente

        System.out.println();

        // Cadastro de usuários
        biblioteca.cadastrarUsuario(new Usuario("Ana Silva", "111.111.111-11"));
        biblioteca.cadastrarUsuario(new Usuario("João Souza", "222.222.222-22"));
        biblioteca.cadastrarUsuario(new Usuario("Ana Silva", "111.111.111-11")); // duplicado

        System.out.println();

        // Realizar empréstimos
        biblioteca.realizarEmprestimo("111.111.111-11", "001");
        biblioteca.realizarEmprestimo("111.111.111-11", "001"); // livro indisponível
        biblioteca.realizarEmprestimo("999.999.999-99", "002"); // usuário inexistente

        System.out.println();

        // Finalizar empréstimo
        biblioteca.finalizarEmprestimo("001");
        biblioteca.finalizarEmprestimo("001"); // já devolvido
    }
}
