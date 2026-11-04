import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    protected String numeroConta;
    protected Cliente cliente;
    protected double saldo;
    protected List<String> extrato;

    public Conta(String numeroConta, Cliente cliente, double depositoInicial) {
        this.numeroConta = numeroConta;
        this.cliente     = cliente;
        this.saldo       = 0;
        this.extrato     = new ArrayList<>();

        if (depositoInicial > 0) {
            depositar(depositoInicial);
        }
    }

    public abstract String getTipoConta();

    public boolean depositar(double valor) {
        if (valor <= 0) {
            System.out.println("[ERRO] Valor de depósito deve ser positivo.");
            return false;
        }
        saldo += valor;
        registrarExtrato("DEPOSITO", valor);
        return true;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("[ERRO] Valor de saque deve ser positivo.");
            return false;
        }
        if (valor > saldo) {
            System.out.println("[ERRO] Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", saldo));
            return false;
        }
        saldo -= valor;
        registrarExtrato("SAQUE", valor);
        return true;
    }

    protected void registrarExtrato(String tipo, double valor) {
        extrato.add(String.format("%-20s | R$ %10.2f | Saldo: R$ %.2f", tipo, valor, saldo));
    }

    public void exibirExtrato() {
        System.out.println("\n========================================");
        System.out.println("  EXTRATO - " + getTipoConta());
        System.out.println("  " + cliente);
        System.out.println("  Conta N: " + numeroConta);
        System.out.println("========================================");
        if (extrato.isEmpty()) {
            System.out.println("  Nenhuma movimentacao registrada.");
        } else {
            for (String linha : extrato) {
                System.out.println("  " + linha);
            }
        }
        System.out.println("----------------------------------------");
        System.out.printf("  SALDO ATUAL: R$ %.2f%n", saldo);
        System.out.println("========================================");
    }

    public double getSaldo()       { return saldo; }
    public String getNumeroConta() { return numeroConta; }
    public Cliente getCliente()    { return cliente; }
}
