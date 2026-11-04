public class Armazem {
    private int id;
    private String nome;
    private String localizacao;

    public Armazem(int id, String nome, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
    }

    public void atualizarInfo(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
    }

    @Override
    public String toString() {
        return "Armazem [id=" + id + ", nome=" + nome + ", localizacao=" + localizacao + "]";
    }

    String getNome() {
        return nome;
    }
}
