import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Quadro implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String nome;
    private String descricao;
    private List<Lista> listas;
    
    public Quadro(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.listas = new ArrayList<>();
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public List<Lista> getListas() {
        return listas;
    }
    
    public void adicionarLista(Lista lista) {
        listas.add(lista);
    }
    
    public boolean removerLista(int indice) {
        if (indice >= 0 && indice < listas.size()) {
            listas.remove(indice);
            return true;
        }
        return false;
    }
    
    public Lista getLista(int indice) {
        if (indice >= 0 && indice < listas.size()) {
            return listas.get(indice);
        }
        return null;
    }
    
    public void atualizarLista(int indice, Lista listaAtualizada) {
        if (indice >= 0 && indice < listas.size()) {
            listas.set(indice, listaAtualizada);
        }
    }
    
    public void moverCartaoEntreListas(int indiceListaOrigem, int indiceCartao, 
                                       int indiceListaDestino) {
        if (indiceListaOrigem >= 0 && indiceListaOrigem < listas.size() &&
            indiceListaDestino >= 0 && indiceListaDestino < listas.size()) {
            
            Cartao cartao = listas.get(indiceListaOrigem).getCartao(indiceCartao);
            if (cartao != null) {
                listas.get(indiceListaOrigem).removerCartao(indiceCartao);
                listas.get(indiceListaDestino).adicionarCartao(cartao);
            }
        }
    }
    
    @Override
    public String toString() {
        return String.format("Quadro: %s - %s", nome, descricao);
    }
}