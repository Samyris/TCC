import java.util.ArrayList;
import java.util.List;

public class Armazem {
    private int id;
    private String nome;
    private String localizacao;
    private List<EstoqueItem> itens;

    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.itens = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getLocalizacao() { return localizacao; }
    public List<EstoqueItem> getItens() { return itens; }

    public void setNome(String nome) { this.nome = nome; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public EstoqueItem buscarItem(int produtoId) {
        for (EstoqueItem item : itens) {
            if (item.getProduto().getId() == produtoId) return item;
        }
        return null;
    }

    public void adicionarOuAtualizarItem(Produto produto, int quantidade) {
        EstoqueItem item = buscarItem(produto.getId());
        if (item != null) {
            item.setQuantidade(item.getQuantidade() + quantidade);
        } else {
            itens.add(new EstoqueItem(produto, quantidade));
        }
    }

    public boolean removerQuantidade(int produtoId, int quantidade) {
        EstoqueItem item = buscarItem(produtoId);
        if (item == null || item.getQuantidade() < quantidade) return false;
        item.setQuantidade(item.getQuantidade() - quantidade);
        if (item.getQuantidade() == 0) itens.remove(item);
        return true;
    }

    @Override
    public String toString() {
        return String.format("  ID: %d | Nome: %-20s | Local: %s", id, nome, localizacao);
    }
}
