package biblioteca.service;

import biblioteca.model.Emprestimo;
import biblioteca.model.Livro;
import biblioteca.model.Usuario;
import biblioteca.repository.EmprestimoRepository;
import biblioteca.repository.LivroRepository;
import biblioteca.repository.UsuarioRepository;
import biblioteca.util.Console;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EmprestimoService {
    private EmprestimoRepository emprestimoRepo;
    private LivroRepository livroRepo;
    private UsuarioRepository usuarioRepo;

    public EmprestimoService(EmprestimoRepository emprestimoRepo,
                             LivroRepository livroRepo,
                             UsuarioRepository usuarioRepo) {
        this.emprestimoRepo = emprestimoRepo;
        this.livroRepo = livroRepo;
        this.usuarioRepo = usuarioRepo;
    }

    public boolean realizarEmprestimo(String cpf, String isbn) {
        Optional<Usuario> usuarioOpt = usuarioRepo.buscarPorCpf(cpf);
        if (!usuarioOpt.isPresent()) {
            Console.erro("Usuário com CPF " + cpf + " não encontrado.");
            return false;
        }
        Usuario usuario = usuarioOpt.get();
        if (!usuario.isAtivo()) {
            Console.erro("Usuário inativo. Não é possível realizar empréstimo.");
            return false;
        }

        Optional<Livro> livroOpt = livroRepo.buscarPorIsbn(isbn);
        if (!livroOpt.isPresent()) {
            Console.erro("Livro com ISBN " + isbn + " não encontrado.");
            return false;
        }
        Livro livro = livroOpt.get();
        if (!livro.isDisponivel()) {
            Console.erro("Livro \"" + livro.getTitulo() + "\" sem exemplares disponíveis.");
            return false;
        }

        // Verifica limite de empréstimos do usuário (máx 3)
        List<Emprestimo> ativos = emprestimoRepo.buscarEmprestimosAtivosPorCpf(cpf);
        if (ativos.size() >= 3) {
            Console.erro("Usuário já possui 3 empréstimos ativos (limite máximo).");
            return false;
        }

        // Verifica se já tem esse livro emprestado
        boolean jaTemEsseLivro = ativos.stream()
            .anyMatch(e -> e.getIsbnLivro().equals(isbn));
        if (jaTemEsseLivro) {
            Console.erro("Usuário já possui um exemplar desse livro emprestado.");
            return false;
        }

        Emprestimo emprestimo = new Emprestimo(cpf, isbn);
        emprestimoRepo.salvar(emprestimo);
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);

        System.out.println();
        Console.sucesso("Empréstimo realizado com sucesso!");
        System.out.println(Console.CYAN + "  Livro      : " + livro.getTitulo() + Console.RESET);
        System.out.println(Console.CYAN + "  Usuário    : " + usuario.getNome() + Console.RESET);
        System.out.println(Console.CYAN + "  ID         : #" + emprestimo.getId() + Console.RESET);
        System.out.println(Console.CYAN + "  Devolução  : " + emprestimo.getDataPrevistaDevolucao()
            + " (em " + Emprestimo.DIAS_PRAZO + " dias)" + Console.RESET);
        return true;
    }

    public boolean finalizarEmprestimo(int id) {
        Optional<Emprestimo> opt = emprestimoRepo.buscarPorId(id);
        if (!opt.isPresent()) {
            Console.erro("Empréstimo #" + id + " não encontrado.");
            return false;
        }
        Emprestimo emprestimo = opt.get();
        if (emprestimo.getStatus() == Emprestimo.StatusEmprestimo.DEVOLVIDO) {
            Console.aviso("Empréstimo #" + id + " já foi devolvido.");
            return false;
        }

        LocalDate hoje = LocalDate.now();
        double multa = emprestimo.calcularMulta(hoje);
        emprestimo.setDataDevolucaoReal(hoje);
        emprestimo.setMulta(multa);
        emprestimo.setStatus(Emprestimo.StatusEmprestimo.DEVOLVIDO);

        // Devolve exemplar ao estoque
        livroRepo.buscarPorIsbn(emprestimo.getIsbnLivro()).ifPresent(livro ->
            livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1)
        );

        System.out.println();
        Console.sucesso("Devolução registrada com sucesso!");

        if (multa > 0) {
            long dias = emprestimo.getDiasAtraso();
            System.out.println(Console.YELLOW + "  ⚠  DEVOLUÇÃO ATRASADA!" + Console.RESET);
            System.out.println(Console.YELLOW + "  Dias de atraso : " + dias + " dia(s)" + Console.RESET);
            System.out.println(Console.RED + Console.BOLD + "  Multa devida   : R$ " + String.format("%.2f", multa) + Console.RESET);
            System.out.println(Console.CYAN + "  (R$ " + Emprestimo.MULTA_POR_DIA + " por dia de atraso)" + Console.RESET);
        } else {
            Console.info("Devolução no prazo. Sem multa!");
        }
        return true;
    }

    public void listarAtivos() {
        List<Emprestimo> ativos = emprestimoRepo.buscarEmprestimosAtivos();
        // Atualiza status antes de exibir
        ativos.forEach(Emprestimo::atualizarStatus);

        if (ativos.isEmpty()) {
            Console.aviso("Nenhum empréstimo ativo.");
            return;
        }
        System.out.println();
        for (Emprestimo e : ativos) {
            e.atualizarStatus();
            Console.separador();
            System.out.println(e);
            if (e.getDiasAtraso() > 0) {
                System.out.println(Console.RED + "  Atraso     : " + e.getDiasAtraso() + " dia(s)" + Console.RESET);
                System.out.println(Console.RED + "  Multa acc. : R$ " + String.format("%.2f", e.getDiasAtraso() * Emprestimo.MULTA_POR_DIA) + Console.RESET);
            }
        }
        Console.separador();
        Console.info("Total: " + ativos.size() + " empréstimo(s) ativo(s).");
    }

    public void listarPorUsuario(String cpf) {
        List<Emprestimo> lista = emprestimoRepo.buscarPorCpf(cpf);
        if (lista.isEmpty()) {
            Console.aviso("Nenhum empréstimo encontrado para o CPF " + cpf + ".");
            return;
        }
        System.out.println();
        for (Emprestimo e : lista) {
            e.atualizarStatus();
            Console.separador();
            System.out.println(e);
        }
        Console.separador();
        Console.info("Total: " + lista.size() + " empréstimo(s).");
    }

    public void listarTodos() {
        List<Emprestimo> todos = emprestimoRepo.listarTodos();
        if (todos.isEmpty()) {
            Console.aviso("Nenhum empréstimo registrado.");
            return;
        }
        System.out.println();
        for (Emprestimo e : todos) {
            e.atualizarStatus();
            Console.separador();
            System.out.println(e);
        }
        Console.separador();
        Console.info("Total: " + todos.size() + " empréstimo(s).");
    }

    public EmprestimoRepository getRepo() { return emprestimoRepo; }
}
