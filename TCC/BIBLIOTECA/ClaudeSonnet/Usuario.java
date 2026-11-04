public class Usuario {
    private String cpf;
    private String nome;
    private String email;
    private String telefone;

    public Usuario(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }

    @Override
    public String toString() {
        return String.format("┌─────────────────────────────────────────\n" +
                "│ CPF      : %s\n" +
                "│ Nome     : %s\n" +
                "│ E-mail   : %s\n" +
                "│ Telefone : %s\n" +
                "└─────────────────────────────────────────",
                cpf, nome, email, telefone);
    }
}
