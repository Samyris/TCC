import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Lista implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String nome;
    private String descricao;
    private List<Cartao> cartoes;
    
    public Lista(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.cartoes = new ArrayList<>();
    }
    
    // Getters e Setters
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
    
    public List<Cartao> getCartoes() {
        return cartoes;
    }
    
    // Métodos para cartões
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
    
    public void moverCartaoPara(int indiceCartao, Lista listaDestino) {
        if (indiceCartao >= 0 && indiceCartao < cartoes.size()) {
            Cartao cartao = cartoes.remove(indiceCartao);
            listaDestino.adicionarCartao(cartao);
        }
    }
    
    public void exibirCartoes() {
        if (cartoes.isEmpty()) {
            System.out.println("   📭 Nenhum cartão nesta lista");
        } else {
            for (int i = 0; i < cartoes.size(); i++) {
                System.out.printf("   [%d] %s\n", i + 1, cartoes.get(i).toResumo());
            }
        }
    }
    
    public void exibirCartaoDetalhado(int indice) {
        if (indice >= 0 && indice < cartoes.size()) {
            System.out.println("\n   " + cartoes.get(indice).toString());
        }
    }
    
    @Override
    public String toString() {
        return String.format("📋 %s - %s (%d cartões)", nome, descricao, cartoes.size());
    }
}