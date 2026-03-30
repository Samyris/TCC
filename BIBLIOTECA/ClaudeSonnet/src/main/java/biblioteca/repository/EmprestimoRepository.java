package biblioteca.repository;

import biblioteca.model.Emprestimo;
import java.util.*;
import java.util.stream.Collectors;

public class EmprestimoRepository {
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void salvar(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public Optional<Emprestimo> buscarPorId(int id) {
        return emprestimos.stream().filter(e -> e.getId() == id).findFirst();
    }

    public List<Emprestimo> buscarPorCpf(String cpf) {
        return emprestimos.stream()
            .filter(e -> e.getCpfUsuario().equals(cpf))
            .collect(Collectors.toList());
    }

    public List<Emprestimo> buscarEmprestimosAtivos() {
        return emprestimos.stream()
            .filter(e -> e.getStatus() == Emprestimo.StatusEmprestimo.ATIVO
                      || e.getStatus() == Emprestimo.StatusEmprestimo.ATRASADO)
            .collect(Collectors.toList());
    }

    public List<Emprestimo> buscarEmprestimosAtivosPorIsbn(String isbn) {
        return emprestimos.stream()
            .filter(e -> e.getIsbnLivro().equals(isbn)
                      && (e.getStatus() == Emprestimo.StatusEmprestimo.ATIVO
                       || e.getStatus() == Emprestimo.StatusEmprestimo.ATRASADO))
            .collect(Collectors.toList());
    }

    public List<Emprestimo> buscarEmprestimosAtivosPorCpf(String cpf) {
        return emprestimos.stream()
            .filter(e -> e.getCpfUsuario().equals(cpf)
                      && (e.getStatus() == Emprestimo.StatusEmprestimo.ATIVO
                       || e.getStatus() == Emprestimo.StatusEmprestimo.ATRASADO))
            .collect(Collectors.toList());
    }

    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(emprestimos);
    }
}
