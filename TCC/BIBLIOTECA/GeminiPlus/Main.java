public class Main {
    public static void main(String[] args) {
        BibliotecaService biblioteca = new BibliotecaService();

        try {
            // 1. Cadastrar Usuários
            System.out.println("--- Cadastrando Usuários ---");
            Usuario u1 = new Usuario("111.111.111-11", "Alice");
            biblioteca.cadastrarUsuario(u1);
            System.out.println("Usuário Alice cadastrada com sucesso.");

            // Validando usuário duplicado
            try {
                biblioteca.cadastrarUsuario(new Usuario("111.111.111-11", "Alice Clone"));
            } catch (UsuarioJaCadastradoException e) {
                System.out.println("Erro esperado capturado: " + e.getMessage());
            }

            // 2. Cadastrar Livros
            System.out.println("\n--- Cadastrando Livros ---");
            Livro l1 = new Livro("978-3-16-148410-0", "Clean Code", "Robert C. Martin");
            biblioteca.cadastrarLivro(l1);
            System.out.println("Livro Clean Code cadastrado com sucesso.");

            // 3. Realizar Empréstimo
            System.out.println("\n--- Realizando Empréstimo ---");
            String idEmprestimo = biblioteca.realizarEmprestimo("111.111.111-11", "978-3-16-148410-0");
            System.out.println("Empréstimo realizado. ID: " + idEmprestimo);

            // Validando indisponibilidade
            try {
                biblioteca.realizarEmprestimo("111.111.111-11", "978-3-16-148410-0");
            } catch (LivroIndisponivelException e) {
                System.out.println("Erro esperado capturado: " + e.getMessage());
            }

            // 4. Finalizar Empréstimo
            System.out.println("\n--- Finalizando Empréstimo ---");
            double multa = biblioteca.finalizarEmprestimo(idEmprestimo);
            
            if (multa > 0) {
                System.out.println("Empréstimo finalizado. Multa a pagar: R$ " + multa);
            } else {
                System.out.println("Empréstimo finalizado no prazo. Nenhuma multa gerada.");
            }

            // 5. Deletar Livro
            System.out.println("\n--- Deletando Livro ---");
            biblioteca.deletarLivro("978-3-16-148410-0");
            System.out.println("Livro deletado com sucesso do acervo.");

        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }
}