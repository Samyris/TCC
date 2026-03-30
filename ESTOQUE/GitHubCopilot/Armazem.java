public class Armazem {
    private int id;
    private String nome;
    private String localizacao;

    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    @Override
    public String toString() {
        return "Armazem [id=" + id + ", nome=" + nome + ", localizacao=" + localizacao + "]";
    }
}
