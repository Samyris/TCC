import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.time.LocalDateTime;

// --- Exceções Customizadas ---
class EstoqueException extends RuntimeException {
    public EstoqueException(String mensagem) { super(mensagem); }
}

class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem) { super(mensagem); }
}

// --- Entidade Produto ---
class Produto {
    private String id;
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String nome, String descricao, double preco) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return "Produto[" + nome + " | R$" + preco + "]";
    }
}