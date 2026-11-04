import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc     = new Scanner(System.in);
    private static final Banco   banco  = new Banco("Banco Java");

    // ------------------------------------------------------------------
    // Ponto de entrada
    // ------------------------------------------------------------------

    public static void main(String[] args) {
        exibirBoas_vindas();
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1 -> menuCadastro();
                case 2 -> menuOperacoes();
                case 3 -> menuPoupanca();
                case 4 -> banco.listarContas();
                case 0 -> System.out.println("\n  Encerrando o sistema. Ate logo!\n");
                default -> System.out.println("[AVISO] Opcao invalida.");
            }
        } while (opcao != 0);
    }

    // ------------------------------------------------------------------
    // Menus
    // ------------------------------------------------------------------

    private static void exibirBoas_vindas() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        BEM-VINDO AO BANCO JAVA       ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n+--------------------------------------+");
        System.out.println("|          MENU PRINCIPAL              |");
        System.out.println("+--------------------------------------+");
        System.out.println("| 1. Cadastrar cliente                 |");
        System.out.println("| 2. Operacoes bancarias               |");
        System.out.println("| 3. Poupanca (rendimentos/simulacao)  |");
        System.out.println("| 4. Listar todos os clientes          |");
        System.out.println("| 0. Sair                              |");
        System.out.println("+--------------------------------------+");
    }

    // ------ 1. Cadastro ------

    private static void menuCadastro() {
        System.out.println("\n--- CADASTRO DE CLIENTE ---");
        System.out.println("1. Conta Corrente");
        System.out.println("2. Conta Poupanca");
        int tipo = lerInt("Tipo de conta: ");

        if (tipo != 1 && tipo != 2) {
            System.out.println("[AVISO] Opcao invalida.");
            return;
        }

        String nome = lerString("Nome do cliente: ");
        String cpf  = lerString("CPF (somente numeros): ");
        double dep  = lerDouble("Deposito inicial (0 para nenhum): ");

        if (tipo == 1) {
            banco.cadastrarContaCorrente(nome, cpf, dep);
        } else {
            double taxa = lerDouble("Taxa de juros mensal (ex.: 0.005 para 0.5%%): ");
            banco.cadastrarContaPoupanca(nome, cpf, dep, taxa);
        }
    }

    // ------ 2. Operacoes ------

    private static void menuOperacoes() {
        System.out.println("\n--- OPERACOES BANCARIAS ---");
        System.out.println("Informe o numero da conta ou CPF do cliente.");
        System.out.println("1. Buscar por numero de conta");
        System.out.println("2. Buscar por CPF");
        int modo = lerInt("Modo de busca: ");

        Conta conta = null;
        if (modo == 1) {
            String num = lerString("Numero da conta: ");
            conta = banco.buscarPorNumero(num);
        } else if (modo == 2) {
            String cpf = lerString("CPF: ");
            conta = banco.buscarPorCpf(cpf);
        } else {
            System.out.println("[AVISO] Opcao invalida.");
            return;
        }

        if (conta == null) return;

        System.out.println("\nConta encontrada: [" + conta.getTipoConta() + "] "
                + conta.getCliente().getNome() + " | N: " + conta.getNumeroConta());

        System.out.println("\n1. Depositar");
        System.out.println("2. Sacar");
        System.out.println("3. Consultar saldo");
        System.out.println("4. Ver extrato");
        if (conta instanceof ContaCorrente) {
            System.out.println("5. Transferir para outra conta");
        }

        int op = lerInt("Operacao: ");

        switch (op) {
            case 1 -> {
                double val = lerDouble("Valor do deposito: R$ ");
                if (conta.depositar(val))
                    System.out.printf("[OK] Deposito realizado. Saldo atual: R$ %.2f%n", conta.getSaldo());
            }
            case 2 -> {
                double val = lerDouble("Valor do saque: R$ ");
                if (conta.sacar(val))
                    System.out.printf("[OK] Saque realizado. Saldo atual: R$ %.2f%n", conta.getSaldo());
            }
            case 3 -> System.out.printf("%n  Saldo atual de %s: R$ %.2f%n",
                    conta.getCliente().getNome(), conta.getSaldo());
            case 4 -> conta.exibirExtrato();
            case 5 -> {
                if (!(conta instanceof ContaCorrente cc)) {
                    System.out.println("[ERRO] Apenas Conta Corrente pode realizar transferencias.");
                    return;
                }
                String destNum = lerString("Numero da conta destino: ");
                Conta destino  = banco.buscarPorNumero(destNum);
                if (destino == null) return;
                double val = lerDouble("Valor da transferencia: R$ ");
                cc.transferir(destino, val);
            }
            default -> System.out.println("[AVISO] Opcao invalida.");
        }
    }

    // ------ 3. Poupanca ------

    private static void menuPoupanca() {
        System.out.println("\n--- MENU POUPANCA ---");
        String num   = lerString("Numero da conta poupanca: ");
        Conta  conta = banco.buscarPorNumero(num);

        if (conta == null) return;

        if (!(conta instanceof ContaPoupanca cp)) {
            System.out.println("[ERRO] A conta informada nao e uma Conta Poupanca.");
            return;
        }

        System.out.println("\n1. Aplicar rendimento do mes");
        System.out.println("2. Simular rendimento mensal (N meses)");
        System.out.println("3. Simular rendimento anual (12 meses)");
        System.out.println("4. Alterar taxa de juros mensal");
        System.out.printf( "   [Taxa atual: %.4f%% a.m.]%n", cp.getTaxaJurosMensal() * 100);

        int op = lerInt("Operacao: ");

        switch (op) {
            case 1 -> cp.aplicarRendimentoMensal();
            case 2 -> {
                int meses = lerInt("Quantos meses simular? ");
                cp.simularRendimento(meses);
            }
            case 3 -> cp.simularRendimento(12);
            case 4 -> {
                double taxa = lerDouble("Nova taxa mensal (ex.: 0.005 para 0.5%%): ");
                cp.setTaxaJurosMensal(taxa);
            }
            default -> System.out.println("[AVISO] Opcao invalida.");
        }
    }

    // ------------------------------------------------------------------
    // Helpers de leitura segura
    // ------------------------------------------------------------------

    private static int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = sc.nextInt();
                sc.nextLine();
                return v;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("[ERRO] Informe um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = sc.nextDouble();
                sc.nextLine();
                return v;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("[ERRO] Informe um valor numerico valido (use ponto como separador decimal).");
            }
        }
    }

    private static String lerString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
