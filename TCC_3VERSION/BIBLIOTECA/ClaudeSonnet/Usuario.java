public class Usuario {
    private int id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;

    public Usuario(int id, String nome, String cpf, String email, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
    }

    // Getters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-25s | %-14s | %-28s | %-15s |",
                id, nome, cpf, email, telefone);
    }
}
