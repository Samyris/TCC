import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmprestimoService {
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public String realizarEmprestimo(Usuario usuario, Livro livro) {
        if (!livro.isDisponivel()) {
            return "ERRO: O livro '" + livro.getTitulo() + "' não está disponível no momento.";
        }
        boolean possuiPendente = emprestimos.stream()
                .anyMatch(e -> !e.isFinalizado()
                        && e.getUsuario().getCpf().equals(usuario.getCpf()));
        if (possuiPendente) {
            return "ERRO: O usuário '" + usuario.getNome() + "' já possui um empréstimo ativo.";
        }
        Emprestimo emp = new Emprestimo(usuario, livro);
        emprestimos.add(emp);
        livro.setDisponivel(false);
        return "OK: Empréstimo #" + emp.getId() + " realizado!\n" +
               "    Devolução prevista: " + emp.getDataPrevistaDevolucao();
    }

    public String finalizarEmprestimo(int id) {
        Optional<Emprestimo> opt = buscarPorId(id);
        if (opt.isEmpty()) return "ERRO: Empréstimo #" + id + " não encontrado.";
        Emprestimo emp = opt.get();
        if (emp.isFinalizado()) return "ERRO: Empréstimo #" + id + " já foi finalizado.";

        emp.finalizar();
        emp.getLivro().setDisponivel(true);

        StringBuilder sb = new StringBuilder();
        sb.append("OK: Empréstimo #").append(id).append(" finalizado!\n");
        double multa = emp.calcularMulta();
        if (multa > 0) {
            sb.append(String.format("    ⚠ MULTA POR ATRASO: R$ %.2f (%d dia(s) de atraso)\n",
                    multa, emp.getDiasAtraso()));
        } else {
            sb.append("    ✔ Devolvido no prazo — sem multa!");
        }
        return sb.toString();
    }

    public Optional<Emprestimo> buscarPorId(int id) {
        return emprestimos.stream().filter(e -> e.getId() == id).findFirst();
    }

    public List<Emprestimo> listarAtivos() {
        return emprestimos.stream().filter(e -> !e.isFinalizado()).toList();
    }

    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(emprestimos);
    }

    public List<Emprestimo> listarAtrasados() {
        return emprestimos.stream()
                .filter(e -> !e.isFinalizado() && e.isAtrasado())
                .toList();
    }
}
