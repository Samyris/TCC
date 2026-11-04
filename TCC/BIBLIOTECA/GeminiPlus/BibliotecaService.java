import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

class BibliotecaService {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();
    
    private static final int DIAS_EMPRESTIMO = 7;
    private static final double MULTA_DIARIA = 2.50; // R$ 2,50 por dia de atraso

    // --- GERENCIAMENTO DE LIVROS ---

    public void cadastrarLivro(Livro livro) {
        boolean existe = livros.stream().anyMatch(l -> l.getIsbn().equals(livro.getIsbn()));
        if (existe) {
            throw new IllegalArgumentException("Livro com ISBN " + livro.getIsbn() + " já cadastrado.");
        }
        livros.add(livro);
    }

    public void deletarLivro(String isbn) {
        Livro livro = buscarLivroPorIsbn(isbn);
        
        boolean temEmprestimoAtivo = emprestimos.stream()
            .anyMatch(e -> e.getLivro().getIsbn().equals(isbn) && e.isAtivo());
            
        if (temEmprestimoAtivo) {
            throw new IllegalStateException("Não é possível deletar um livro que está emprestado no momento.");
        }
        
        livros.remove(livro);
    }

    // --- GERENCIAMENTO DE USUÁRIOS ---

    public void cadastrarUsuario(Usuario usuario) {
        boolean existe = usuarios.stream().anyMatch(u -> u.getCpf().equals(usuario.getCpf()));
        if (existe) {
            throw new UsuarioJaCadastradoException("Usuário com CPF " + usuario.getCpf() + " já existe no sistema.");
        }
        usuarios.add(usuario);
    }

    // --- GERENCIAMENTO DE EMPRÉSTIMOS ---

    public String realizarEmprestimo(String cpfUsuario, String isbnLivro) {
        Usuario usuario = buscarUsuarioPorCpf(cpfUsuario);
        Livro livro = buscarLivroPorIsbn(isbnLivro);

        if (!livro.isDisponivel()) {
            throw new LivroIndisponivelException("O livro '" + livro.getTitulo() + "' não está disponível para empréstimo.");
        }

        livro.emprestar();
        String idEmprestimo = UUID.randomUUID().toString();
        Emprestimo novoEmprestimo = new Emprestimo(idEmprestimo, usuario, livro, DIAS_EMPRESTIMO);
        emprestimos.add(novoEmprestimo);

        return idEmprestimo;
    }

    public double finalizarEmprestimo(String idEmprestimo) {
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.getId().equals(idEmprestimo) && e.isAtivo())
                .findFirst()
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Empréstimo ativo não encontrado."));

        emprestimo.finalizarEmprestimo(MULTA_DIARIA);
        return emprestimo.getValorMulta();
    }

    // --- MÉTODOS AUXILIARES (Encapsulados) ---

    private Livro buscarLivroPorIsbn(String isbn) {
        return livros.stream()
                .filter(l -> l.getIsbn().equals(isbn))
                .findFirst()
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Livro não encontrado."));
    }

    private Usuario buscarUsuarioPorCpf(String cpf) {
        return usuarios.stream()
                .filter(u -> u.getCpf().equals(cpf))
                .findFirst()
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuário não encontrado."));
    }
}