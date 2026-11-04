import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Banco banco = new Banco("JavaBank");

    public static void main(String[] args) {
        cabecalho();
        int opcao = -1;
        while (opcao != 0) {
            menuPrincipal();
            opcao = lerInt("Escolha uma opcao");
            System.out.println();
            switch (opcao) {
                case 1 -> cadastrarConta();
                case 2 -> operacoesConta();
                case 3 -> consultarSaldo();
                case 4 -> listarContas();
                case 5 -> simularRendimento();
                case 6 -> banco.aplicarRendimentoTodasPoupancas();
                case 0 -> System.out.println("  Obrigado por usar o JavaBank. Ate logo!");
                default -> System.out.println("  [ERRO] Opcao invalida.");
            }
            if (opcao != 0) pausar();
        }
        scanner.close();
    }

    static void cabecalho() {
        System.out.println("=====================================================");
        System.out.println("                                                     ");
        System.out.println("               [*] JAVABANK [*]                     ");
        System.out.println("       Sistema Bancario - Multiplas Contas           ");
        System.out.println("                                                     ");
        System.out.println("=====================================================");
    }

    static void menuPrincipal() {
        System.out.println("\n+----------------------------------+");
        System.out.println("|        MENU PRINCIPAL            |");
        System.out.println("+----------------------------------+");
        System.out.println("| 1. Cadastrar nova conta          |");
        System.out.println("| 2. Operacoes na conta            |");
        System.out.println("| 3. Consultar saldo               |");
        System.out.println("| 4. Listar todas as contas        |");
        System.out.println("| 5. Simular rendimento poupanca   |");
        System.out.println("| 6. Aplicar rendimento (mensal)   |");
        System.out.println("| 0. Sair                          |");
        System.out.println("+----------------------------------+");
    }

    static void cadastrarConta() {
        System.out.println("  -- CADASTRAR CONTA --");
        System.out.println("  1. Conta Corrente");
        System.out.println("  2. Conta Poupanca");
        int tipo = lerInt("Tipo de conta");

        System.out.print("  Nome do titular: ");
        String titular = scanner.nextLine().trim();
        if (titular.isEmpty()) { System.out.println("  [ERRO] Nome invalido."); return; }

        double deposito = lerDouble("Deposito inicial (R$)");
        if (deposito < 0) { System.out.println("  [ERRO] Deposito nao pode ser negativo."); return; }

        if (tipo == 1) {
            double limite = lerDouble("Limite de credito (R$)");
            banco.abrirContaCorrente(titular, deposito, limite);
        } else if (tipo == 2) {
            System.out.println("  Taxa mensal sugerida: 0.5% (Poupanca BR) | 0.8% | 1.0%");
            double taxa = lerDouble("Taxa de juros mensal (%)") / 100.0;
            banco.abrirContaPoupanca(titular, deposito, taxa);
        } else {
            System.out.println("  [ERRO] Tipo invalido.");
        }
    }

    static void operacoesConta() {
        Conta conta = selecionarConta();
        if (conta == null) return;

        System.out.println("\n  -- OPERACOES --");
        if (conta instanceof ContaCorrente cc) {
            System.out.println("  1. Depositar");
            System.out.println("  2. Sacar");
            System.out.println("  3. Transferir");
            int op = lerInt("Operacao");
            switch (op) {
                case 1 -> cc.depositar(lerDouble("Valor (R$)"));
                case 2 -> cc.sacar(lerDouble("Valor (R$)"));
                case 3 -> {
                    Conta destino = selecionarContaDestino(cc.getNumeroConta());
                    if (destino != null) cc.transferir(lerDouble("Valor (R$)"), destino);
                }
                default -> System.out.println("  [ERRO] Opcao invalida.");
            }
        } else if (conta instanceof ContaPoupanca cp) {
            System.out.println("  1. Depositar");
            System.out.println("  2. Sacar");
            System.out.println("  [!] Poupanca NAO permite transferencias.");
            int op = lerInt("Operacao");
            switch (op) {
                case 1 -> cp.depositar(lerDouble("Valor (R$)"));
                case 2 -> cp.sacar(lerDouble("Valor (R$)"));
                default -> System.out.println("  [ERRO] Opcao invalida.");
            }
        }
    }

    static void consultarSaldo() {
        Conta conta = selecionarConta();
        if (conta != null) {
            System.out.println();
            conta.consultarSaldo();
        }
    }

    static void listarContas() {
        banco.listarContas();
    }

    static void simularRendimento() {
        System.out.println("  -- SIMULACAO DE RENDIMENTO POUPANCA --");
        System.out.println("  1. Usar conta poupanca existente");
        System.out.println("  2. Simulacao livre (sem conta)");
        int op = lerInt("Opcao");

        double taxa;
        double valorBase;

        if (op == 1) {
            Conta conta = selecionarConta();
            if (!(conta instanceof ContaPoupanca cp)) {
                System.out.println("  [ERRO] Conta selecionada nao e poupanca.");
                return;
            }
            taxa = cp.getTaxaJurosMensal();
            System.out.printf("  Taxa da conta: %.4f%% ao mes%n", taxa * 100);
            System.out.println("  1. Usar saldo atual da conta");
            System.out.println("  2. Informar valor personalizado");
            valorBase = (lerInt("Opcao") == 1) ? cp.getSaldo() : lerDouble("Valor base (R$)");
        } else {
            taxa = lerDouble("Taxa de juros mensal (%)") / 100.0;
            valorBase = lerDouble("Valor inicial (R$)");
        }

        System.out.println("  Periodo de simulacao:");
        System.out.println("  1. 12 meses (1 ano)");
        System.out.println("  2. 24 meses (2 anos)");
        System.out.println("  3. 60 meses (5 anos)");
        System.out.println("  4. Personalizado");
        int periodoOp = lerInt("Opcao");
        int meses = switch (periodoOp) {
            case 1 -> 12;
            case 2 -> 24;
            case 3 -> 60;
            default -> lerInt("Numero de meses");
        };

        ContaPoupanca temp = new ContaPoupanca("Simulacao", valorBase, taxa);
        temp.simularRendimento(valorBase, meses);
    }

    static Conta selecionarConta() {
        System.out.println("  Buscar por: 1. Numero da conta | 2. Nome do titular");
        int modo = lerInt("Modo");
        Conta conta = null;
        if (modo == 1) {
            int num = lerInt("Numero da conta");
            conta = banco.buscarPorNumero(num);
        } else {
            System.out.print("  Nome do titular: ");
            String nome = scanner.nextLine().trim();
            conta = banco.buscarPorTitular(nome);
        }
        if (conta == null) System.out.println("  [ERRO] Conta nao encontrada.");
        return conta;
    }

    static Conta selecionarContaDestino(int numeroOrigem) {
        System.out.println("  >> Selecione a conta de DESTINO:");
        int num = lerInt("Numero da conta destino");
        if (num == numeroOrigem) {
            System.out.println("  [ERRO] Nao e possivel transferir para a mesma conta.");
            return null;
        }
        Conta destino = banco.buscarPorNumero(num);
        if (destino == null) System.out.println("  [ERRO] Conta destino nao encontrada.");
        return destino;
    }

    static int lerInt(String prompt) {
        while (true) {
            System.out.print("  " + prompt + ": ");
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("  Digite um numero inteiro valido.");
            }
        }
    }

    static double lerDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt + ": ");
            String linha = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.println("  Digite um valor numerico valido (ex: 1500.00).");
            }
        }
    }

    static void pausar() {
        System.out.print("\n  Pressione ENTER para continuar...");
        scanner.nextLine();
    }
}
