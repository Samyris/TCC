import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe Cliente
class Cliente {
    private String nome;
    private String cpf;
    private String endereco;
    
    public Cliente(String nome, String cpf, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }
    
    public String getNome() {
        return nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    @Override
    public String toString() {
        return "Nome: " + nome + ", CPF: " + cpf + ", Endereço: " + endereco;
    }
}

