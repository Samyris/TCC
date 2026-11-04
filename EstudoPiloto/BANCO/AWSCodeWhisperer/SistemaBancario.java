import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Conta {
    protected String titular;
    protected double saldo;

    public Conta(String titular) {
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        if (valor <= 0) { System.out.println("Valor inválido."); return; }
        saldo += valor;
        System.out.printf("Depósito de R$%.2f realizado. Saldo: R$%.2f%n", valor, saldo);
    }

    public boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) { System.out.println("Saldo insuficiente ou valor inválido."); return false; }
        saldo -= valor;
        System.out.printf("Saque de R$%.2f realizado. Saldo: R$%.2f%n", valor, saldo);
        return true;
    }

    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public abstract void exibirDados();
}

class ContaCorrente extends Conta {
    public ContaCorrente(String titular) { super(titular); }

    public void transferir(double valor, Conta destino) {
        if (sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência para " + destino.getTitular() + " concluída.");
        }
    }

    @Override
    public void exibirDados() {
        System.out.printf("[CORRENTE] Titular: %s | Saldo: R$%.2f%n", titular, saldo);
    }
}

class ContaPoupanca extends Conta {
    private final double taxaMensal;

    public ContaPoupanca(String titular, double taxaMensal) {
        super(titular);
        this.taxaMensal = taxaMensal;
    }

    public void simularRendimentos() {
        double rendimentoMensal = saldo * taxaMensal;
        double saldoAnual = saldo * Math.pow(1 + taxaMensal, 12);
        double rendimentoAnual = saldoAnual - saldo;
        System.out.printf("--- Simulação (taxa: %.2f%% a.m.) ---%n", taxaMensal * 100);
        System.out.printf("Rendimento em 1 mês : R$%.2f%n", rendimentoMensal);
        System.out.printf("Rendimento em 1 ano : R$%.2f%n", rendimentoAnual);
        System.out.printf("Saldo após 1 ano    : R$%.2f%n", saldoAnual);
    }

    @Override
    public void exibirDados() {
        System.out.printf("[POUPANÇA] Titular: %s | Saldo: R$%.2f | Taxa: %.2f%% a.m.%n", titular, saldo, taxaMensal * 100);
    }
}

public class SistemaBancario {

    private static Conta buscarConta(List<Conta> contas, Scanner sc) {
        for (int i = 0; i < contas.size(); i++)
            System.out.printf("[%d] %s (%s)%n", i, contas.get(i).getTitular(),
                    contas.get(i) instanceof ContaCorrente ? "Corrente" : "Poupança");
        System.out.print("ID da conta: ");
        int id = sc.nextInt();
        if (id < 0 || id >= contas.size()) { System.out.println("ID inválido."); return null; }
        return contas.get(id);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Conta> contas = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n===== SISTEMA BANCÁRIO =====");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Consultar saldo");
            System.out.println("3. Depositar");
            System.out.println("4. Sacar");
            System.out.println("5. Transferir (Corrente)");
            System.out.println("6. Simular rendimentos (Poupança)");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome do titular: ");
                    String nome = sc.nextLine();
                    System.out.print("Tipo (1-Corrente / 2-Poupança): ");
                    int tipo = sc.nextInt();
                    if (tipo == 1) {
                        contas.add(new ContaCorrente(nome));
                        System.out.println("Conta Corrente criada.");
                    } else if (tipo == 2) {
                        System.out.print("Taxa de juros mensal (ex: 0.005 para 0.5%): ");
                        double taxa = sc.nextDouble();
                        contas.add(new ContaPoupanca(nome, taxa));
                        System.out.println("Conta Poupança criada.");
                    } else {
                        System.out.println("Tipo inválido.");
                    }
                }
                case 2 -> {
                    if (contas.isEmpty()) { System.out.println("Nenhuma conta cadastrada."); break; }
                    contas.forEach(Conta::exibirDados);
                }
                case 3 -> {
                    if (contas.isEmpty()) { System.out.println("Nenhuma conta cadastrada."); break; }
                    Conta c = buscarConta(contas, sc);
                    if (c == null) break;
                    System.out.print("Valor: ");
                    c.depositar(sc.nextDouble());
                }
                case 4 -> {
                    if (contas.isEmpty()) { System.out.println("Nenhuma conta cadastrada."); break; }
                    Conta c = buscarConta(contas, sc);
                    if (c == null) break;
                    System.out.print("Valor: ");
                    c.sacar(sc.nextDouble());
                }
                case 5 -> {
                    if (contas.isEmpty()) { System.out.println("Nenhuma conta cadastrada."); break; }
                    System.out.println("Conta de ORIGEM:");
                    Conta origem = buscarConta(contas, sc);
                    if (!(origem instanceof ContaCorrente cc)) { System.out.println("Conta de origem deve ser Corrente."); break; }
                    System.out.println("Conta de DESTINO:");
                    Conta destino = buscarConta(contas, sc);
                    if (destino == null) break;
                    System.out.print("Valor: ");
                    cc.transferir(sc.nextDouble(), destino);
                }
                case 6 -> {
                    if (contas.isEmpty()) { System.out.println("Nenhuma conta cadastrada."); break; }
                    Conta c = buscarConta(contas, sc);
                    if (!(c instanceof ContaPoupanca cp)) { System.out.println("Conta selecionada não é Poupança."); break; }
                    cp.simularRendimentos();
                }
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}
