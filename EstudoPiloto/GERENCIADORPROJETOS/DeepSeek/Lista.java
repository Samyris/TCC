
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Lista implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String nome;
    private List<Cartao> cartoes;
    
    public Lista(String nome) {
        this.nome = nome;
        this.cartoes = new ArrayList<>();
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public List<Cartao> getCartoes() {
        return cartoes;
    }
    
    public void adicionarCartao(Cartao cartao) {
        cartoes.add(cartao);
    }
    
    public boolean removerCartao(int indice) {
        if (indice >= 0 && indice < cartoes.size()) {
            cartoes.remove(indice);
            return true;
        }
        return false;
    }
    
    public Cartao getCartao(int indice) {
        if (indice >= 0 && indice < cartoes.size()) {
            return cartoes.get(indice);
        }
        return null;
    }
    
    public void atualizarCartao(int indice, Cartao cartaoAtualizado) {
        if (indice >= 0 && indice < cartoes.size()) {
            cartoes.set(indice, cartaoAtualizado);
        }
    }
    
    @Override
    public String toString() {
        return String.format("Lista: %s (Cartões: %d)", nome, cartoes.size());
    }
}