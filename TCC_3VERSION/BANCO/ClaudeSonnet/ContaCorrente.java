public class ContaCorrente extends Conta {
    private double limite;

    public ContaCorrente(String titular, double depositoInicial, double limite) {
        super(titular, depositoInicial);
        this.limite = limite;
    }

    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("  [ERRO] Valor de saque inválido.");
            return false;
        }
        if (valor > saldo + limite) {
            System.out.printf("  [ERRO] Saldo + limite insuficiente. Disponível: R$ %.2f%n", saldo + limite);
            return false;
        }
        saldo -= valor;
        System.out.printf("  [OK] Saque de R$ %.2f realizado. Saldo atual: R$ %.2f%n", valor, saldo);
        return true;
    }

    public boolean transferir(double valor, Conta destino) {
        System.out.printf("%n  >> Iniciando transferência de R$ %.2f para %s (Conta #%d)...%n",
                valor, destino.getTitular(), destino.getNumeroConta());
        if (sacar(valor)) {
            destino.depositar(valor);
            System.out.println("  [OK] Transferência concluída com sucesso!");
            return true;
        }
        System.out.println("  [ERRO] Transferência não realizada.");
        return false;
    }

    @Override
    public void consultarSaldo() {
        System.out.println("  ┌─────────────────────────────────────────┐");
        System.out.printf("  │ Conta #%d | %s%n", numeroConta, getTipoConta());
        System.out.printf("  │ Titular  : %s%n", titular);
        System.out.printf("  │ Saldo    : R$ %.2f%n", saldo);
        System.out.printf("  │ Limite   : R$ %.2f%n", limite);
        System.out.printf("  │ Disponív.: R$ %.2f%n", saldo + limite);
        System.out.println("  └─────────────────────────────────────────┘");
    }

    public double getLimite() { return limite; }
}
