import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransacaoRepository {

    private List<Transacao> transacoes = new ArrayList<>();
    private int contadorId = 1;

    public int gerarId() {
        return contadorId++;
    }

    public void salvar(Transacao t) {
        transacoes.add(t);
    }

    public List<Transacao> listar() {
        return transacoes;
    }

    public Optional<Transacao> buscarPorId(int id) {
        return transacoes.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }

    public void remover(int id) {
        transacoes.removeIf(t -> t.getId() == id);
    }
}