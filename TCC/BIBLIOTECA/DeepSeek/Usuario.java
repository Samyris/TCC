import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String endereco;
    private List<Integer> livrosEmprestados;
    
    public Usuario(int id, String nome, String email, String telefone, String endereco) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
        this.livrosEmprestados = new ArrayList<>();
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    
    public List<Integer> getLivrosEmprestados() { return livrosEmprestados; }
    public void setLivrosEmprestados(List<Integer> livrosEmprestados) { 
        this.livrosEmprestados = livrosEmprestados; 
    }
    
    public void adicionarLivroEmprestado(int idLivro) {
        livrosEmprestados.add(idLivro);
    }
    
    public void removerLivroEmprestado(int idLivro) {
        livrosEmprestados.remove(Integer.valueOf(idLivro));
    }
    
    public int getQuantidadeLivrosEmprestados() {
        return livrosEmprestados.size();
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Email: %s | Telefone: %s | Livros emprestados: %d",
                id, nome, email, telefone, getQuantidadeLivrosEmprestados());
    }
}