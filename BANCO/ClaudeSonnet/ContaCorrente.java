

public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;

    public ContaCorrente(Cliente cliente, double saldoInicial, double limiteChequeEspecial) {
        super(cliente, saldoInicial);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public boolean transferir(Conta destino, double valor) {
        if (valor <= 0) {
            System.out.println("  ✗ Valor de transferência inválido.");
            return false;
        }
        double limiteTotal = saldo + limiteChequeEspecial;
        if (valor > limiteTotal) {
            System.out.printf("  ✗ Saldo + cheque especial insuficientes. Disponível: R$ %.2f%n", limiteTotal);
            return false;
        }
        saldo -= valor;
        destino.depositar(valor);
        registrarTransacao(String.format("Transferência enviada: - R$ %.2f para Conta %s | Saldo: R$ %.2f",
                valor, destino.getNumeroConta(), saldo));
        System.out.printf("  ✓ Transferência de R$ %.2f para %s (Conta %s) realizada com sucesso.%n",
                valor, destino.getCliente().getNome(), destino.getNumeroConta());
        return true;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("  ✗ Valor de saque inválido.");
            return false;
        }
        double limiteTotal = saldo + limiteChequeEspecial;
        if (valor > limiteTotal) {
            System.out.printf("  ✗ Limite excedido. Disponível (com cheque especial): R$ %.2f%n", limiteTotal);
            return false;
        }
        saldo -= valor;
        registrarTransacao(String.format("Saque:    - R$ %.2f | Saldo: R$ %.2f", valor, saldo));
        System.out.printf("  ✓ Saque de R$ %.2f realizado. %s%n", valor,
                saldo < 0 ? "⚠ Usando cheque especial!" : "");
        return true;
    }

    @Override
    public String getTipoConta() { return "Conta Corrente"; }

    @Override
    public void exibirDetalhes() {
        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │         CONTA CORRENTE                  │");
        System.out.println("  ├─────────────────────────────────────────┤");
        System.out.printf("  │ Titular        : %-23s │%n", getCliente().getNome());
        System.out.printf("  │ Nº da Conta    : %-23s │%n", numeroConta);
        System.out.printf("  │ CPF            : %-23s │%n", getCliente().getCpf());
        System.out.printf("  │ Saldo Atual    : R$ %-20s │%n", String.format("%.2f", saldo));
        System.out.printf("  │ Cheque Especial: R$ %-20s │%n", String.format("%.2f", limiteChequeEspecial));
        System.out.printf("  │ Limite Total   : R$ %-20s │%n", String.format("%.2f", saldo + limiteChequeEspecial));
        System.out.println("  └─────────────────────────────────────────┘");
    }

    public double getLimiteChequeEspecial() { return limiteChequeEspecial; }
}
