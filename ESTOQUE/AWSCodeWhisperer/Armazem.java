public class Armazem {
    private static int contador = 1;
    private int id;
    private String nome;
    private String localizacao;

    public Armazem(String nome, String localizacao) {
        this.id = contador++;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s", id, nome, localizacao);
    }
}
