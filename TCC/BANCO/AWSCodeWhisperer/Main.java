import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Banco banco = new Banco();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== BANCO ===");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Consultar saldo");
            System.out.println("3. Depositar");
            System.out.println("4. Sacar");
            System.out.println("5. Transferir (Corrente)");
            System.out.println("6. Aplicar rendimento mensal (Poupança)");
            System.out.println("7. Simular rendimento (Poupança)");
            System.out.println("8. Listar contas");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt(); sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> consultarSaldo();
                case 3 -> depositar();
                case 4 -> sacar();
                case 5 -> transferir();
                case 6 -> aplicarRendimento();
                case 7 -> simularRendimento();
                case 8 -> banco.listarContas();
            }
        } while (opcao != 0);
    }

    static void cadastrar() {
        System.out.print("Nome do titular: ");
        String nome = sc.nextLine();
        System.out.print("Saldo inicial: R$ ");
        double saldo = sc.nextDouble(); sc.nextLine();
        System.out.print("Tipo (1-Corrente / 2-Poupança): ");
        int tipo = sc.nextInt(); sc.nextLine();

        if (tipo == 1) {
            banco.cadastrar(new ContaCorrente(nome, saldo));
        } else {
            System.out.print("Taxa de juros mensal (ex: 0.005 para 0.5%): ");
            double taxa = sc.nextDouble(); sc.nextLine();
            banco.cadastrar(new ContaPoupanca(nome, saldo, taxa));
        }
    }

    static void consultarSaldo() {
        Conta c = buscarConta();
        if (c != null) System.out.println(c);
    }

    static void depositar() {
        Conta c = buscarConta();
        if (c != null) {
            System.out.print("Valor para depositar: R$ ");
            c.depositar(sc.nextDouble()); sc.nextLine();
            System.out.printf("Novo saldo: R$ %.2f%n", c.getSaldo());
        }
    }

    static void sacar() {
        Conta c = buscarConta();
        if (c != null) {
            System.out.print("Valor para sacar: R$ ");
            double valor = sc.nextDouble(); sc.nextLine();
            if (c.sacar(valor))
                System.out.printf("Saque realizado. Saldo: R$ %.2f%n", c.getSaldo());
        }
    }

    static void transferir() {
        System.out.print("Titular de origem: ");
        Conta origem = banco.buscar(sc.nextLine());
        System.out.print("Titular de destino: ");
        Conta destino = banco.buscar(sc.nextLine());

        if (origem instanceof ContaCorrente && destino instanceof ContaCorrente) {
            System.out.print("Valor: R$ ");
            double valor = sc.nextDouble(); sc.nextLine();
            ((ContaCorrente) origem).transferir((ContaCorrente) destino, valor);
        } else {
            System.out.println("Transferência disponível apenas entre contas correntes.");
        }
    }

    static void aplicarRendimento() {
        Conta c = buscarConta();
        if (c instanceof ContaPoupanca) {
            ((ContaPoupanca) c).aplicarRendimentoMensal();
        } else {
            System.out.println("Operação disponível apenas para Conta Poupança.");
        }
    }

    static void simularRendimento() {
        Conta c = buscarConta();
        if (c instanceof ContaPoupanca) {
            System.out.print("Simular quantos meses? ");
            int meses = sc.nextInt(); sc.nextLine();
            ((ContaPoupanca) c).simularRendimento(meses);
        } else {
            System.out.println("Operação disponível apenas para Conta Poupança.");
        }
    }

    static Conta buscarConta() {
        System.out.print("Nome do titular: ");
        Conta c = banco.buscar(sc.nextLine());
        if (c == null) System.out.println("Conta não encontrada.");
        return c;
    }
}
