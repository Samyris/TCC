import java.util.ArrayList;
import java.util.List;

public class SistemaBancario {
    private List<ContaBancaria> contas;
    private int geradorNumeroConta = 1000;

    public SistemaBancario() {
        this.contas = new ArrayList<>();
    }

    public ContaCorrente cadastrarContaCorrente(Cliente cliente) {
        ContaCorrente novaConta = new ContaCorrente(cliente, ++geradorNumeroConta);
        contas.add(novaConta);
        System.out.println("Conta Corrente criada com sucesso! Número: " + novaConta.getNumeroConta());
        return novaConta;
    }

    public ContaPoupanca cadastrarContaPoupanca(Cliente cliente, double taxaJurosMensal) {
        ContaPoupanca novaConta = new ContaPoupanca(cliente, ++geradorNumeroConta, taxaJurosMensal);
        contas.add(novaConta);
        System.out.println("Conta Poupança criada com sucesso! Número: " + novaConta.getNumeroConta());
        return novaConta;
    }

    public ContaBancaria buscarConta(int numeroConta) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumeroConta() == numeroConta) {
                return conta;
            }
        }
        System.out.println("Conta não encontrada.");
        return null;
    }

    public static void main(String[] args) {
        SistemaBancario banco = new SistemaBancario();

        // 1. Cadastrando clientes
        Cliente c1 = new Cliente("Alice", "111.222.333-44");
        Cliente c2 = new Cliente("Bob", "555.666.777-88");

        // Escolhendo os tipos de conta
        ContaCorrente ccAlice = banco.cadastrarContaCorrente(c1);
        // Conta Poupança com rendimento de 0.5% ao mês (0.005)
        ContaPoupanca cpBob = banco.cadastrarContaPoupanca(c2, 0.005); 

        System.out.println("\n--- Operações ---");
        
        // Operações em Conta Corrente
        ccAlice.depositar(1500.0);
        ccAlice.consultarSaldo();
        
        // Transferência da Corrente para a Poupança
        ccAlice.transferir(cpBob, 500.0);
        ccAlice.consultarSaldo();
        
        // Operações em Conta Poupança
        cpBob.consultarSaldo();
        
        System.out.println("\n--- Simulações Conta Poupança do Bob ---");
        System.out.printf("Simulação de rendimento para 1 mês: R$%.2f\n", cpBob.simularRendimentoMensal());
        System.out.printf("Simulação de rendimento para 1 ano (juros compostos): R$%.2f\n", cpBob.simularRendimentoAnual());
        
        // Aplicando o rendimento real na conta
        cpBob.aplicarRendimento();
    }
}