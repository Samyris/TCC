

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    protected String numeroConta;
    protected Cliente cliente;
    protected double saldo;
    protected List<String> extrato;
    protected LocalDateTime dataCriacao;

    private static int contadorContas = 1000;

    public Conta(Cliente cliente, double saldoInicial) {
        this.numeroConta = String.valueOf(++contadorContas);
        this.cliente = cliente;
        this.saldo = saldoInicial;
        this.extrato = new ArrayList<>();
        this.dataCriacao = LocalDateTime.now();
        registrarTransacao("Conta criada com saldo inicial de R$ " + String.format("%.2f", saldoInicial));
    }

    public boolean depositar(double valor) {
        if (valor <= 0) {
            System.out.println("  ✗ Valor de depósito inválido.");
            return false;
        }
        saldo += valor;
        registrarTransacao("Depósito: + R$ " + String.format("%.2f", valor) + " | Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("  ✓ Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
        return true;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("  ✗ Valor de saque inválido.");
            return false;
        }
        if (valor > saldo) {
            System.out.println("  ✗ Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", saldo));
            return false;
        }
        saldo -= valor;
        registrarTransacao("Saque:    - R$ " + String.format("%.2f", valor) + " | Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("  ✓ Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
        return true;
    }

    protected void registrarTransacao(String descricao) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        extrato.add("[" + timestamp + "] " + descricao);
    }

    public void exibirExtrato() {
        System.out.println("\n  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║               EXTRATO BANCÁRIO                       ║");
        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.println("  ║ Titular : " + padRight(cliente.getNome(), 43) + "║");
        System.out.println("  ║ Conta   : " + padRight(numeroConta + " (" + getTipoConta() + ")", 43) + "║");
        System.out.println("  ║ Saldo   : R$ " + padRight(String.format("%.2f", saldo), 40) + "║");
        System.out.println("  ╠══════════════════════════════════════════════════════╣");
        System.out.println("  ║ Movimentações:                                       ║");
        if (extrato.isEmpty()) {
            System.out.println("  ║   Nenhuma movimentação registrada.                   ║");
        } else {
            for (String linha : extrato) {
                // Wrap long lines
                if (linha.length() > 52) {
                    System.out.println("  ║ " + linha.substring(0, 52) + " ║");
                    System.out.println("  ║   " + padRight(linha.substring(52), 51) + "║");
                } else {
                    System.out.println("  ║ " + padRight(linha, 52) + " ║");
                }
            }
        }
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
    }

    private String padRight(String text, int length) {
        if (text.length() >= length) return text.substring(0, length);
        return text + " ".repeat(length - text.length());
    }

    public abstract String getTipoConta();
    public abstract void exibirDetalhes();

    // Getters
    public String getNumeroConta() { return numeroConta; }
    public Cliente getCliente() { return cliente; }
    public double getSaldo() { return saldo; }
    public List<String> getExtrato() { return extrato; }
}
