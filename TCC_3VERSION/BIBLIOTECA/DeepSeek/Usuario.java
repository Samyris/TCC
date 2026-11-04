import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Usuario {
    private String id;
    private String nome;
    private String email;
    private String telefone;
    private List<String> livrosEmprestados;
    private double multaPendente;

    public Usuario(String nome, String email, String telefone) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.livrosEmprestados = new ArrayList<>();
        this.multaPendente = 0.0;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public List<String> getLivrosEmprestados() { return livrosEmprestados; }
    public double getMultaPendente() { return multaPendente; }
    public void setMultaPendente(double multaPendente) { this.multaPendente = multaPendente; }
    
    public void adicionarLivroEmprestado(String livroId) {
        livrosEmprestados.add(livroId);
    }
    
    public void removerLivroEmprestado(String livroId) {
        livrosEmprestados.remove(livroId);
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Nome: %s | Email: %s | Telefone: %s | Multa: R$ %.2f",
                id.substring(0, 8), nome, email, telefone, multaPendente);
    }
}