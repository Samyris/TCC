// Classe ContaPoupanca
class ContaPoupanca extends Conta {
    private double taxaJurosMensal;
    
    public ContaPoupanca(Cliente cliente, double taxaJurosMensal) {
        super(cliente);
        this.taxaJurosMensal = taxaJurosMensal;
    }
    
    public double getTaxaJurosMensal() {
        return taxaJurosMensal;
    }
    
    public void setTaxaJurosMensal(double taxaJurosMensal) {
        this.taxaJurosMensal = taxaJurosMensal;
    }
    
    public void aplicarRendimentoMensal() {
        double rendimento = saldo * (taxaJurosMensal / 100);
        saldo += rendimento;
        System.out.println("Rendimento mensal aplicado: R$ " + String.format("%.2f", rendimento));
        System.out.println("Novo saldo: R$ " + String.format("%.2f", saldo));
    }
    
    public void simularRendimentoMensal() {
        double rendimento = saldo * (taxaJurosMensal / 100);
        double novoSaldo = saldo + rendimento;
        System.out.println("\n=== Simulação de Rendimento Mensal ===");
        System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
        System.out.println("Taxa de juros mensal: " + taxaJurosMensal + "%");
        System.out.println("Rendimento do mês: R$ " + String.format("%.2f", rendimento));
        System.out.println("Saldo após rendimento: R$ " + String.format("%.2f", novoSaldo));
    }
    
    public void simularRendimentoAnual() {
        double saldoSimulado = saldo;
        double rendimentoTotal = 0;
        
        System.out.println("\n=== Simulação de Rendimento Anual ===");
        System.out.println("Saldo inicial: R$ " + String.format("%.2f", saldoSimulado));
        System.out.println("Taxa de juros mensal: " + taxaJurosMensal + "%");
        System.out.println("\nMês a mês:");
        
        for (int mes = 1; mes <= 12; mes++) {
            double rendimento = saldoSimulado * (taxaJurosMensal / 100);
            rendimentoTotal += rendimento;
            saldoSimulado += rendimento;
            System.out.printf("Mês %d: R$ %.2f (Rendimento: R$ %.2f)%n", 
                              mes, saldoSimulado, rendimento);
        }
        
        System.out.println("\n=== Resumo Anual ===");
        System.out.println("Saldo final: R$ " + String.format("%.2f", saldoSimulado));
        System.out.println("Rendimento total no ano: R$ " + String.format("%.2f", rendimentoTotal));
    }
    
    @Override
    public void exibirTipoConta() {
        System.out.println("Tipo: Conta Poupança");
        System.out.println("Taxa de juros mensal: " + taxaJurosMensal + "%");
    }
}

