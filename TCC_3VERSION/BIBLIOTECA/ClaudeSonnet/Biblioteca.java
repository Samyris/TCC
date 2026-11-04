import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Biblioteca {
    private List<Livro> livros;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;
    private int proximoIdLivro;
    private int proximoIdUsuario;
    private int proximoIdEmprestimo;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
        this.proximoIdLivro = 1;
        this.proximoIdUsuario = 1;
        this.proximoIdEmprestimo = 1;
        carregarDadosIniciais();
    }

    private void carregarDadosIniciais() {
        // Livros de exemplo
        cadastrarLivro("Dom Quixote", "Miguel de Cervantes", "978-85-359-0277-5", 1605);
        cadastrarLivro("O Senhor dos Anéis", "J.R.R. Tolkien", "978-85-331-0235-5", 1954);
        cadastrarLivro("1984", "George Orwell", "978-85-351-0087-0", 1949);
        cadastrarLivro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", "978-85-259-0207-0", 1943);
        cadastrarLivro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", "978-85-325-1234-5", 1997);

        // Usuários de exemplo
        cadastrarUsuario("Maria Silva", "123.456.789-00", "maria@email.com", "(31) 99999-1111");
        cadastrarUsuario("João Santos", "987.654.321-00", "joao@email.com", "(31) 99999-2222");
        cadastrarUsuario("Ana Costa", "456.789.123-00", "ana@email.com", "(31) 99999-3333");
    }

    // ===================== LIVROS =====================

    public String cadastrarLivro(String titulo, String autor, String isbn, int anoPublicacao) {
        // Verifica se ISBN já existe
        boolean isbnExiste = livros.stream().anyMatch(l -> l.getIsbn().equalsIgnoreCase(isbn));
        if (isbnExiste) {
            return "ERRO: Já existe um livro cadastrado com o ISBN: " + isbn;
        }
        Livro novoLivro = new Livro(proximoIdLivro++, titulo, autor, isbn, anoPublicacao);
        livros.add(novoLivro);
        return "SUCESSO: Livro '" + titulo + "' cadastrado com ID #" + novoLivro.getId();
    }

    public String deletarLivro(int id) {
        Optional<Livro> livroOpt = livros.stream().filter(l -> l.getId() == id).findFirst();
        if (livroOpt.isEmpty()) {
            return "ERRO: Livro com ID #" + id + " não encontrado.";
        }
        Livro livro = livroOpt.get();
        boolean temEmprestimoAtivo = emprestimos.stream()
                .anyMatch(e -> e.getLivro().getId() == id && e.isAtivo());
        if (temEmprestimoAtivo) {
            return "ERRO: O livro '" + livro.getTitulo() + "' está emprestado e não pode ser removido.";
        }
        livros.remove(livro);
        return "SUCESSO: Livro '" + livro.getTitulo() + "' removido do acervo.";
    }

    public List<Livro> listarLivros() {
        return new ArrayList<>(livros);
    }

    public List<Livro> listarLivrosDisponiveis() {
        return livros.stream().filter(Livro::isDisponivel).collect(Collectors.toList());
    }

    public Optional<Livro> buscarLivroPorId(int id) {
        return livros.stream().filter(l -> l.getId() == id).findFirst();
    }

    public List<Livro> buscarLivrosPorTitulo(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ===================== USUÁRIOS =====================

    public String cadastrarUsuario(String nome, String cpf, String email, String telefone) {
        // Valida CPF único
        boolean cpfExiste = usuarios.stream().anyMatch(u -> u.getCpf().equals(cpf));
        if (cpfExiste) {
            return "ERRO: Já existe um usuário cadastrado com o CPF: " + cpf;
        }
        // Valida email único
        boolean emailExiste = usuarios.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
        if (emailExiste) {
            return "ERRO: Já existe um usuário cadastrado com o e-mail: " + email;
        }
        Usuario novoUsuario = new Usuario(proximoIdUsuario++, nome, cpf, email, telefone);
        usuarios.add(novoUsuario);
        return "SUCESSO: Usuário '" + nome + "' cadastrado com ID #" + novoUsuario.getId();
    }

    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public Optional<Usuario> buscarUsuarioPorId(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst();
    }

    public Optional<Usuario> buscarUsuarioPorCpf(String cpf) {
        return usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst();
    }

    // ===================== EMPRÉSTIMOS =====================

    public String realizarEmprestimo(int idUsuario, int idLivro, int diasPrazo) {
        Optional<Usuario> usuarioOpt = buscarUsuarioPorId(idUsuario);
        if (usuarioOpt.isEmpty()) {
            return "ERRO: Usuário com ID #" + idUsuario + " não encontrado.";
        }

        Optional<Livro> livroOpt = buscarLivroPorId(idLivro);
        if (livroOpt.isEmpty()) {
            return "ERRO: Livro com ID #" + idLivro + " não encontrado.";
        }

        Livro livro = livroOpt.get();
        if (!livro.isDisponivel()) {
            return "ERRO: O livro '" + livro.getTitulo() + "' não está disponível para empréstimo.";
        }

        // Verifica se usuário tem empréstimo em atraso
        boolean temAtraso = emprestimos.stream()
                .anyMatch(e -> e.getUsuario().getId() == idUsuario
                        && e.isAtivo()
                        && e.calcularDiasAtraso() > 0);
        if (temAtraso) {
            return "ERRO: O usuário possui empréstimo(s) em atraso. Regularize antes de realizar novo empréstimo.";
        }

        Usuario usuario = usuarioOpt.get();
        Emprestimo emprestimo = new Emprestimo(proximoIdEmprestimo++, usuario, livro, diasPrazo);
        livro.setDisponivel(false);
        emprestimos.add(emprestimo);

        return String.format("SUCESSO: Empréstimo #%d realizado!\n" +
                "  Usuário : %s\n" +
                "  Livro   : %s\n" +
                "  Retirada: %s\n" +
                "  Prazo   : %s (%d dias)",
                emprestimo.getId(),
                usuario.getNome(),
                livro.getTitulo(),
                emprestimo.getDataEmprestimo(),
                emprestimo.getDataPrevistaDevolucao(),
                diasPrazo);
    }

    public String finalizarEmprestimo(int idEmprestimo) {
        Optional<Emprestimo> emprestimoOpt = emprestimos.stream()
                .filter(e -> e.getId() == idEmprestimo).findFirst();

        if (emprestimoOpt.isEmpty()) {
            return "ERRO: Empréstimo com ID #" + idEmprestimo + " não encontrado.";
        }

        Emprestimo emprestimo = emprestimoOpt.get();
        if (!emprestimo.isAtivo()) {
            return "ERRO: O empréstimo #" + idEmprestimo + " já foi finalizado em " + emprestimo.getDataDevolucao();
        }

        long diasAtraso = emprestimo.calcularDiasAtraso();
        double multa = emprestimo.calcularMulta();
        emprestimo.finalizar();

        StringBuilder resultado = new StringBuilder();
        resultado.append(String.format("SUCESSO: Empréstimo #%d finalizado!\n", idEmprestimo));
        resultado.append(String.format("  Usuário    : %s\n", emprestimo.getUsuario().getNome()));
        resultado.append(String.format("  Livro      : %s\n", emprestimo.getLivro().getTitulo()));
        resultado.append(String.format("  Devolvido  : %s\n", emprestimo.getDataDevolucao()));

        if (diasAtraso > 0) {
            resultado.append(String.format("  ⚠ ATRASO   : %d dia(s)\n", diasAtraso));
            resultado.append(String.format("  💰 MULTA    : R$ %.2f (R$ %.2f/dia x %d dias)",
                    multa, Emprestimo.getMultaPorDia(), diasAtraso));
        } else {
            resultado.append("  ✓ Devolvido no prazo. Sem multa!");
        }

        return resultado.toString();
    }

    public String consultarMulta(int idEmprestimo) {
        Optional<Emprestimo> emprestimoOpt = emprestimos.stream()
                .filter(e -> e.getId() == idEmprestimo).findFirst();

        if (emprestimoOpt.isEmpty()) {
            return "ERRO: Empréstimo com ID #" + idEmprestimo + " não encontrado.";
        }

        Emprestimo emprestimo = emprestimoOpt.get();
        long diasAtraso = emprestimo.calcularDiasAtraso();
        double multa = emprestimo.calcularMulta();

        if (diasAtraso == 0) {
            return String.format("Empréstimo #%d — Sem multa. Prazo: %s",
                    idEmprestimo, emprestimo.getDataPrevistaDevolucao());
        }
        return String.format("Empréstimo #%d — Atraso: %d dia(s) | Multa atual: R$ %.2f",
                idEmprestimo, diasAtraso, multa);
    }

    public List<Emprestimo> listarEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        return emprestimos.stream().filter(Emprestimo::isAtivo).collect(Collectors.toList());
    }

    public List<Emprestimo> listarEmprestimosEmAtraso() {
        return emprestimos.stream()
                .filter(e -> e.isAtivo() && e.calcularDiasAtraso() > 0)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> listarEmprestimosPorUsuario(int idUsuario) {
        return emprestimos.stream()
                .filter(e -> e.getUsuario().getId() == idUsuario)
                .collect(Collectors.toList());
    }
}
