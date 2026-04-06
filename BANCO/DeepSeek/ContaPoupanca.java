public class ContaPoupanca extends Conta {
    private static double taxaJurosMensal = 0.005; // 0.5% ao mês
    
    public ContaPoupanca(String numeroConta, Cliente cliente) {
        super(numeroConta, cliente);
    }
    
    public static void setTaxaJurosMensal(double taxa) {
        if (taxa > 0 && taxa < 1) {
            taxaJurosMensal = taxa;
            System.out.printf("Taxa de juros alterada para %.2f%% ao mês%n", taxa * 100);
        } else {
            System.out.println("Taxa inválida! Use um valor entre 0 e 1.");
        }
    }
    
    public static double getTaxaJurosMensal() {
        return taxaJurosMensal;
    }
    
    public void aplicarRendimentoMensal() {
        double rendimento = saldo * taxaJurosMensal;
        saldo += rendimento;
        System.out.printf("Rendimento mensal aplicado: R$ %.2f (Taxa: %.2f%%)%n", 
                        rendimento, taxaJurosMensal * 100);
    }
    
    public void simularRendimentoMensal(int meses) {
        double saldoSimulado = saldo;
        System.out.printf("%n=== SIMULAÇÃO DE RENDIMENTO PARA %d MESES ===%n", meses);
        
        for (int i = 1; i <= meses; i++) {
            saldoSimulado += saldoSimulado * taxaJurosMensal;
            System.out.printf("Mês %d: R$ %.2f%n", i, saldoSimulado);
        }
        
        double totalRendimento = saldoSimulado - saldo;
        System.out.printf("Rendimento total após %d meses: R$ %.2f%n", meses, totalRendimento);
        System.out.printf("Saldo final simulado: R$ %.2f%n", saldoSimulado);
        System.out.println("=====================================");
    }
    
    @Override
    public void sacar(double valor) {
        super.sacar(valor);
    }
    
    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }
}