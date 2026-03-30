package biblioteca.model;

import java.time.LocalDate;

public class Usuario {
    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataCadastro;
    private boolean ativo;

    public Usuario(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.dataCadastro = LocalDate.now();
        this.ativo = true;
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public LocalDate getDataCadastro() { return dataCadastro; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    @Override
    public String toString() {
        return String.format(
            "  CPF        : %s\n" +
            "  Nome       : %s\n" +
            "  E-mail     : %s\n" +
            "  Telefone   : %s\n" +
            "  Cadastro   : %s\n" +
            "  Status     : %s",
            cpf, nome, email, telefone, dataCadastro, ativo ? "Ativo" : "Inativo"
        );
    }
}
