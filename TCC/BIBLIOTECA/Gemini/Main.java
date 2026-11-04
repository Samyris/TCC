public class Main {
    public static void main(String[] args) {
        Biblioteca bib = new Biblioteca();

        // 1. Cadastro
        bib.cadastrarLivro(new Livro("101", "O Senhor dos Anéis", "J.R.R. Tolkien"));
        bib.cadastrarUsuario(new Usuario("123", "João Silva"));
        bib.cadastrarUsuario(new Usuario("123", "João Silva")); // Teste de duplicidade

        // 2. Empréstimo
        bib.realizarEmprestimo("123", "101");

        // 3. Devolução (Se rodar hoje, a multa será 0, pois o prazo é +7 dias)
        bib.finalizarEmprestimo("101");
        
        // 4. Deletar
        bib.deletarLivro("101");
    }
}