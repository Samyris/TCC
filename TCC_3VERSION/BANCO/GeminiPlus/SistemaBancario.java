public class SistemaBancario {
    public static void main(String[] args) {
        
        // 1. Cadastro de Clientes
        Cliente cliente1 = new Cliente("Alice Santos", "111.222.333-44");
        Cliente cliente2 = new Cliente("Bob Oliveira", "555.666.777-88");

        // 2. Criação das Contas
        ContaCorrente cc = new ContaCorrente("1001-X", cliente1);
        // Conta poupança com taxa de juros de 0.8% ao mês (0.008)
        ContaPoupanca cp = new ContaPoupanca("2002-Y", cliente2, 0.008);

        System.out.println("=== OPERAÇÕES NA CONTA CORRENTE ===");
        cc.depositar(1500.00);
        cc.consultarSaldo();
        cc.sacar(200.00);
        cc.consultarSaldo();

        System.out.println("\n=== OPERAÇÕES NA CONTA POUPANÇA ===");
        cp.depositar(5000.00);
        cp.consultarSaldo();
        
        // Testando saque na poupança
        cp.sacar(500.00);
        cp.consultarSaldo();

        System.out.println("\n=== TRANSFERÊNCIA (CC -> CP) ===");
        cc.transferir(300.00, cp);
        cc.consultarSaldo();
        cp.consultarSaldo();

        System.out.println("\n=== RENDIMENTOS DA POUPANÇA ===");
        // Aplicando rendimento real de um mês
        cp.aplicarRendimentoMensal();
        
        // Simulação de rendimento mensal (1 mês à frente)
        cp.simularRendimento(1);
        
        // Simulação de rendimento anual (12 meses)
        cp.simularRendimentoAnual();
    }
}