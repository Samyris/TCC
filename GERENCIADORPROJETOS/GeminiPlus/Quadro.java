import java.util.ArrayList;
import java.util.List;

public class Quadro {
    private String nome;
    private String descricao;
    private List<Lista> listas;

    public Quadro(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.listas = new ArrayList<>();
    }

    // Gerenciamento de Listas
    public void criarLista(String nome) { listas.add(new Lista(nome)); }

    public Lista buscarLista(String nome) {
        return listas.stream()
                .filter(l -> l.getNome().equalsIgnoreCase(nome))
                .findFirst().orElse(null);
    }

    // Lógica para mover cartões entre listas do mesmo quadro
    public boolean moverCartao(String tituloCartao, String nomeListaOrigem, String nomeListaDestino) {
        Lista origem = buscarLista(nomeListaOrigem);
        Lista destino = buscarLista(nomeListaDestino);

        if (origem != null && destino != null) {
            Cartao cartao = origem.buscarCartao(tituloCartao);
            if (cartao != null) {
                origem.removerCartao(tituloCartao);
                destino.adicionarCartao(cartao);
                return true;
            }
        }
        return false;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Lista> getListas() { return listas; }
}