import java.util.ArrayList;
import java.util.List;

public class Lista {
    private String nome;
    private List<Cartao> cartoes;

    public Lista(String nome) {
        this.nome = nome;
        this.cartoes = new ArrayList<>();
    }

    public void adicionarCartao(Cartao c) { cartoes.add(c); }
    
    public Cartao buscarCartao(String titulo) {
        return cartoes.stream()
                .filter(c -> c.getTitulo().equalsIgnoreCase(titulo))
                .findFirst().orElse(null);
    }

    public boolean removerCartao(String titulo) {
        return cartoes.removeIf(c -> c.getTitulo().equalsIgnoreCase(titulo));
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<Cartao> getCartoes() { return cartoes; }
}