import java.util.HashMap;
import java.util.Map;

abstract class Conta {
    protected String cliente;
    protected double saldo;

    public Conta(String cliente) {
        this.cliente = cliente;
        this.saldo = 0.0;
    }

    public String getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public abstract void depositar(double valor);

    public abstract void sacar(double valor);
}

class ContaCorrente extends Conta {
    public ContaCorrente(String cliente) {
        super(cliente);
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    public void transferir(Conta destino, double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            destino.depositar(valor);
        } else {
            System.out.println("Saldo insuficiente para transferência!");
        }
    }
}

class ContaPoupanca extends Conta {
    private double taxaJuros; // em porcentagem, ex: 0.5 = 0,5%

    public ContaPoupanca(String cliente, double taxaJuros) {
        super(cliente);
        this.taxaJuros = taxaJuros;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    public double simularRendimentoMensal() {
        return saldo * (taxaJuros / 100);
    }

    public double simularRendimentoAnual() {
        return saldo * Math.pow(1 + (taxaJuros / 100), 12) - saldo;
    }
}

public class SistemaBancario {
    private Map<String, Conta> contas = new HashMap<>();

    public void cadastrarConta(String cliente, String tipo, double taxaJuros) {
        if (tipo.equalsIgnoreCase("corrente")) {
            contas.put(cliente, new ContaCorrente(cliente));
        } else if (tipo.equalsIgnoreCase("poupanca")) {
            contas.put(cliente, new ContaPoupanca(cliente, taxaJuros));
        } else {
            System.out.println("Tipo de conta inválido!");
        }
    }

    public Conta getConta(String cliente) {
        return contas.get(cliente);
    }

    public static void main(String[] args) {
        SistemaBancario banco = new SistemaBancario();

        banco.cadastrarConta("Alice", "corrente", 0);
        banco.cadastrarConta("Bob", "poupanca", 0.5);

        ContaCorrente contaAlice = (ContaCorrente) banco.getConta("Alice");
        ContaPoupanca contaBob = (ContaPoupanca) banco.getConta("Bob");

        contaAlice.depositar(1000);
        contaAlice.transferir(contaBob, 200);

        contaBob.depositar(500);

        System.out.println("Saldo Alice: " + contaAlice.getSaldo());
        System.out.println("Saldo Bob: " + contaBob.getSaldo());

        System.out.println("Rendimento mensal Bob: " + contaBob.simularRendimentoMensal());
        System.out.println("Rendimento anual Bob: " + contaBob.simularRendimentoAnual());
    }
}
