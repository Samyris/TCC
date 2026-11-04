import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.time.LocalDateTime;

// --- Entidade Armazém ---
class Armazem {
    private String id;
    private String nome;
    private String localizacao;
    // Mapeia o ID do Produto para a Quantidade em estoque neste armazém
    private Map<String, Integer> inventario;

    public Armazem(String nome, String localizacao) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.localizacao = localizacao;
        this.inventario = new HashMap<>();
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public Map<String, Integer> getInventario() { return inventario; }

    // Métodos de manipulação de inventário interno
    public void adicionarEstoque(String produtoId, int quantidade) {
        if (quantidade <= 0) throw new EstoqueException("Quantidade deve ser maior que zero.");
        inventario.put(produtoId, inventario.getOrDefault(produtoId, 0) + quantidade);
    }

    public void removerEstoque(String produtoId, int quantidade) {
        if (quantidade <= 0) throw new EstoqueException("Quantidade deve ser maior que zero.");
        int atual = inventario.getOrDefault(produtoId, 0);
        if (atual < quantidade) {
            throw new EstoqueException("Estoque insuficiente no armazém: " + nome);
        }
        inventario.put(produtoId, atual - quantidade);
    }

    @Override
    public String toString() {
        return "Armazem[" + nome + " | " + localizacao + "]";
    }
}