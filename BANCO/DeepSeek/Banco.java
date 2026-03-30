
import java.util.ArrayList;
import java.util.List;

// Classe Banco
public class Banco {
    private List<Conta> contas;
    
    public Banco() {
        this.contas = new ArrayList<>();
    }
    
    public void cadastrarCliente(Cliente cliente, String tipoConta, double taxaJuros) {
        Conta novaConta;
        
        if (tipoConta.equalsIgnoreCase("corrente")) {
            novaConta = new ContaCorrente(cliente);
            contas.add(novaConta);
            System.out.println("\n=== Conta Corrente Criada com Sucesso! ===");
        } else if (tipoConta.equalsIgnoreCase("poupanca")) {
            novaConta = new ContaPoupanca(cliente, taxaJuros);
            contas.add(novaConta);
            System.out.println("\n=== Conta Poupança Criada com Sucesso! ===");
        } else {
            System.out.println("Tipo de conta inválido!");
            return;
        }
        
        novaConta.exibirDados();
    }
    
    public Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }
    
    public void exibirTodasContas() {
        if (contas.isEmpty()) {
            System.out.println("Não há contas cadastradas!");
            return;
        }
        
        System.out.println("\n=== Lista de Contas Cadastradas ===");
        for (Conta conta : contas) {
            conta.exibirDados();
            System.out.println("------------------------");
        }
    }
}
