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
    
    public List<Lista> getListas() {
        return listas;
    }
    
    // Métodos para listas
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
    
    public void exibirListas() {
        if (listas.isEmpty()) {
            System.out.println("📭 Nenhuma lista neste quadro");
        } else {
            for (int i = 0; i < listas.size(); i++) {
                System.out.printf("[%d] %s\n", i + 1, listas.get(i).toString());
            }
        }
    }
    
    public void exibirQuadroCompleto() {
        System.out.println("\n" + "=".repeat(60));
        System.out.printf("📊 QUADRO: %s\n", nome);
        System.out.printf("📝 Descrição: %s\n", descricao);
        System.out.println("=".repeat(60));
        
        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista criada ainda.");
        } else {
            for (int i = 0; i < listas.size(); i++) {
                Lista lista = listas.get(i);
                System.out.printf("\n[%d] %s\n", i + 1, lista.toString());
                lista.exibirCartoes();
            }
        }
        System.out.println("=".repeat(60));
    }
    
    @Override
    public String toString() {
        return String.format("📁 %s - %s (%d listas)", nome, descricao, listas.size());
    }
}