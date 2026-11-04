import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FinancasService {

    private TransacaoRepository repository;

    public FinancasService(TransacaoRepository repository) {
        this.repository = repository;
    }

    public void adicionarReceita(double valor, LocalDate data, Categoria categoria) {
        Receita r = new Receita(repository.gerarId(), valor, data, categoria);
        repository.salvar(r);
    }

    public void adicionarDespesa(double valor, LocalDate data, Categoria categoria) {
        Despesa d = new Despesa(repository.gerarId(), valor, data, categoria);
        repository.salvar(d);
    }

    public void atualizar(int id, double valor, LocalDate data, Categoria categoria) {
        repository.buscarPorId(id).ifPresent(t -> {
            t.setValor(valor);
            t.setData(data);
            t.setCategoria(categoria);
        });
    }

    public void remover(int id) {
        repository.remover(id);
    }

    public double calcularSaldo() {
        double receitas = repository.listar().stream()
                .filter(t -> t instanceof Receita)
                .mapToDouble(Transacao::getValor)
                .sum();

        double despesas = repository.listar().stream()
                .filter(t -> t instanceof Despesa)
                .mapToDouble(Transacao::getValor)
                .sum();

        return receitas - despesas;
    }

    public Map<Categoria, Double> despesasPorCategoria() {
        return repository.listar().stream()
                .filter(t -> t instanceof Despesa)
                .collect(Collectors.groupingBy(
                        Transacao::getCategoria,
                        Collectors.summingDouble(Transacao::getValor)
                ));
    }

    public Map<Categoria, Double> receitasPorCategoria() {
        return repository.listar().stream()
                .filter(t -> t instanceof Receita)
                .collect(Collectors.groupingBy(
                        Transacao::getCategoria,
                        Collectors.summingDouble(Transacao::getValor)
                ));
    }

    public List<Transacao> listarTodas() {
        return repository.listar();
    }
}