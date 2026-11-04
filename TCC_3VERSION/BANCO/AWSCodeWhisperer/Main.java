import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Conta> contas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== BANCO ===");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Transferir (Conta Corrente)");
            System.out.println("5. Consultar saldo");
            System.out.println("6. Aplicar rendimento mensal (Poupança)");
            System.out.println("7. Simular rendimento (Poupança)");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> depositar();
                case 3 -> sacar();
                case 4 -> transferir();
                case 5 -> consultarSaldo();
                case 6 -> aplicarRendimento();
                case 7 -> simularRendimento();
            }
        } while (opcao != 0);
    }

    static void cadastrar() {
        System.out.print("Nome do titular: ");
        String nome = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();
        System.out.print("Tipo (1-Corrente / 2-Poupança): ");
        int tipo = sc.nextInt();
        sc.nextLine();

        if (tipo == 1) {
            contas.add(new ContaCorrente(nome, saldo));
            System.out.println("Conta Corrente criada para " + nome);
        } else {
            System.out.print("Taxa de juros mensal (ex: 0.005 para 0,5%): ");
            double taxa = sc.nextDouble();
            sc.nextLine();
            contas.add(new ContaPoupanca(nome, saldo, taxa));
            System.out.println("Conta Poupança criada para " + nome);
        }
    }

    static Conta buscarConta(String nome) {
        return contas.stream().filter(c -> c.getTitular().equalsIgnoreCase(nome)).findFirst().orElse(null);
    }

    static void depositar() {
        System.out.print("Titular: ");
        Conta c = buscarConta(sc.nextLine());
        if (c == null) { System.out.println("Conta não encontrada."); return; }
        System.out.print("Valor: ");
        c.depositar(sc.nextDouble()); sc.nextLine();
        System.out.printf("Depósito realizado. Saldo: R$ %.2f%n", c.getSaldo());
    }

    static void sacar() {
        System.out.print("Titular: ");
        Conta c = buscarConta(sc.nextLine());
        if (c == null) { System.out.println("Conta não encontrada."); return; }
        System.out.print("Valor: ");
        boolean ok = c.sacar(sc.nextDouble()); sc.nextLine();
        System.out.println(ok ? String.format("Saque realizado. Saldo: R$ %.2f", c.getSaldo()) : "Saldo insuficiente.");
    }

    static void transferir() {
        System.out.print("Titular de origem: ");
        Conta origem = buscarConta(sc.nextLine());
        System.out.print("Titular de destino: ");
        Conta destino = buscarConta(sc.nextLine());

        if (!(origem instanceof ContaCorrente) || !(destino instanceof ContaCorrente)) {
            System.out.println("Transferência disponível apenas entre Contas Correntes.");
            return;
        }
        System.out.print("Valor: ");
        double valor = sc.nextDouble(); sc.nextLine();
        boolean ok = ((ContaCorrente) origem).transferir((ContaCorrente) destino, valor);
        System.out.println(ok ? "Transferência realizada." : "Saldo insuficiente.");
    }

    static void consultarSaldo() {
        System.out.print("Titular: ");
        Conta c = buscarConta(sc.nextLine());
        if (c == null) { System.out.println("Conta não encontrada."); return; }
        System.out.printf("Titular: %s | Tipo: %s | Saldo: R$ %.2f%n", c.getTitular(), c.getTipo(), c.getSaldo());
    }

    static void aplicarRendimento() {
        System.out.print("Titular: ");
        Conta c = buscarConta(sc.nextLine());
        if (!(c instanceof ContaPoupanca)) { System.out.println("Conta Poupança não encontrada."); return; }
        ((ContaPoupanca) c).aplicarRendimentoMensal();
        System.out.printf("Rendimento aplicado. Novo saldo: R$ %.2f%n", c.getSaldo());
    }

    static void simularRendimento() {
        System.out.print("Titular: ");
        Conta c = buscarConta(sc.nextLine());
        if (!(c instanceof ContaPoupanca)) { System.out.println("Conta Poupança não encontrada."); return; }
        ContaPoupanca cp = (ContaPoupanca) c;
        System.out.printf("Saldo atual: R$ %.2f | Taxa mensal: %.4f%%%n", cp.getSaldo(), cp.getTaxaJurosMensal() * 100);
        System.out.printf("Após 1 mês:  R$ %.2f%n", cp.simularRendimento(1));
        System.out.printf("Após 12 meses (1 ano): R$ %.2f%n", cp.simularRendimento(12));
    }
}
