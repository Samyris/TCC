public class Usuario {
    private String nome;
    private String cpf;

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}
