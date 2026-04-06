

import java.util.List;
import java.util.Scanner;

public class BankingUI {
    private BankService bankService;
    private Scanner scanner;

    public BankingUI(BankService bankService) {
        this.bankService = bankService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        exibirBanner();
        carregarDadosDemostracao();

        boolean rodando = true;
        while (rodando) {
            exibirMenuPrincipal();
            int opcao = lerInteiro("  Opção: ");

            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> menuOperacoes();
                case 3 -> consultarSaldo();
                case 4 -> menuSimulacao();
                case 5 -> listarContas();
                case 0 -> {
                    System.out.println("\n  Obrigado por usar o BancoJava. Até logo!");
                    rodando = false;
                }
                default -> System.out.println("\n  ✗ Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }

    private void exibirBanner() {
        System.out.println();
        System.out.println("  ██████╗  █████╗ ███╗   ██╗ ██████╗ ██████╗      ██╗ █████╗ ██╗   ██╗ █████╗");
        System.out.println("  ██╔══██╗██╔══██╗████╗  ██║██╔════╝██╔═══██╗     ██║██╔══██╗██║   ██║██╔══██╗");
        System.out.println("  ██████╔╝███████║██╔██╗ ██║██║     ██║   ██║     ██║███████║██║   ██║███████║");
        System.out.println("  ██╔══██╗██╔══██║██║╚██╗██║██║     ██║   ██║██   ██║██╔══██║╚██╗ ██╔╝██╔══██║");
        System.out.println("  ██████╔╝██║  ██║██║ ╚████║╚██████╗╚██████╔╝╚█████╔╝██║  ██║ ╚████╔╝ ██║  ██║");
        System.out.println("  ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝ ╚═════╝ ╚═════╝  ╚════╝ ╚═╝  ╚═╝  ╚═══╝  ╚═╝  ╚═╝");
        System.out.println("                          Sistema Bancário em Java");
        System.out.println("  ─────────────────────────────────────────────────────────────────────────────");
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n  ╔═══════════════════════════════╗");
        System.out.println("  ║        MENU PRINCIPAL         ║");
        System.out.println("  ╠═══════════════════════════════╣");
        System.out.println("  ║  1. Cadastrar novo cliente    ║");
        System.out.println("  ║  2. Operações bancárias       ║");
        System.out.println("  ║  3. Consultar saldo           ║");
        System.out.println("  ║  4. Simular rendimento        ║");
        System.out.println("  ║  5. Listar todas as contas    ║");
        System.out.println("  ║  0. Sair                      ║");
        System.out.println("  ╚═══════════════════════════════╝");
    }

    // ─── CADASTRO ──────────────────────────────────────────────────────────────

    private void cadastrarCliente() {
        System.out.println("\n  ─── CADASTRO DE NOVO CLIENTE ─────────────────────────");

        System.out.print("  Nome completo : ");
        String nome = scanner.nextLine().trim();

        System.out.print("  CPF (xxx.xxx.xxx-xx): ");
        String cpf = scanner.nextLine().trim();

        if (bankService.cpfJaCadastrado(cpf)) {
            System.out.println("  ⚠ CPF já cadastrado no sistema. Abrindo nova conta para o cliente...");
        }

        System.out.print("  E-mail        : ");
        String email = scanner.nextLine().trim();

        System.out.print("  Telefone      : ");
        String telefone = scanner.nextLine().trim();

        Cliente cliente = new Cliente(nome, cpf, email, telefone);

        System.out.println("\n  Tipo de conta:");
        System.out.println("  1. Conta Corrente");
        System.out.println("  2. Conta Poupança");
        int tipoConta = lerInteiro("  Escolha: ");

        double saldoInicial = lerDouble("  Depósito inicial (R$): ");

        if (tipoConta == 1) {
            double limite = lerDouble("  Limite de cheque especial (R$): ");
            ContaCorrente conta = bankService.cadastrarContaCorrente(cliente, saldoInicial, limite);
            System.out.println("\n  ✓ Conta Corrente criada com sucesso!");
            conta.exibirDetalhes();

        } else if (tipoConta == 2) {
            System.out.println("\n  Taxa de juros mensais sugeridas:");
            System.out.println("  • Poupança tradicional: 0.5% ao mês");
            System.out.println("  • CDB básico:           0.6% ao mês");
            System.out.println("  • Poupança premium:     0.8% ao mês");
            double taxa = lerDouble("  Taxa mensal em % (ex: 0.5 para 0.5%): ") / 100.0;
            ContaPoupanca conta = bankService.cadastrarContaPoupanca(cliente, saldoInicial, taxa);
            System.out.println("\n  ✓ Conta Poupança criada com sucesso!");
            conta.exibirDetalhes();

        } else {
            System.out.println("  ✗ Tipo de conta inválido. Cadastro cancelado.");
        }
    }

    // ─── OPERAÇÕES ─────────────────────────────────────────────────────────────

    private void menuOperacoes() {
        System.out.println("\n  ─── OPERAÇÕES BANCÁRIAS ──────────────────────────────");
        System.out.print("  Número da conta: ");
        String numeroConta = scanner.nextLine().trim();

        Conta conta = bankService.buscarConta(numeroConta);
        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }

        conta.exibirDetalhes();

        System.out.println("\n  Operações disponíveis:");
        System.out.println("  1. Depositar");
        System.out.println("  2. Sacar");

        if (conta instanceof ContaCorrente cc) {
            System.out.println("  3. Transferir");
            System.out.println("  4. Ver extrato");
        } else if (conta instanceof ContaPoupanca cp) {
            System.out.println("  3. Aplicar rendimento mensal");
            System.out.println("  4. Ver extrato");
        }
        System.out.println("  0. Voltar");

        int opcao = lerInteiro("  Opção: ");

        switch (opcao) {
            case 1 -> {
                double valor = lerDouble("  Valor para depósito (R$): ");
                conta.depositar(valor);
            }
            case 2 -> {
                double valor = lerDouble("  Valor para saque (R$): ");
                conta.sacar(valor);
            }
            case 3 -> {
                if (conta instanceof ContaCorrente cc) {
                    System.out.print("  Número da conta destino: ");
                    String destino = scanner.nextLine().trim();
                    Conta contaDestino = bankService.buscarConta(destino);
                    if (contaDestino == null) {
                        System.out.println("  ✗ Conta destino não encontrada.");
                    } else {
                        double valor = lerDouble("  Valor para transferência (R$): ");
                        cc.transferir(contaDestino, valor);
                    }
                } else if (conta instanceof ContaPoupanca cp) {
                    cp.aplicarRendimentoMensal();
                }
            }
            case 4 -> conta.exibirExtrato();
            case 0 -> {}
            default -> System.out.println("  ✗ Opção inválida.");
        }
    }

    // ─── CONSULTA DE SALDO ─────────────────────────────────────────────────────

    private void consultarSaldo() {
        System.out.println("\n  ─── CONSULTA DE SALDO ────────────────────────────────");
        System.out.println("  1. Por número de conta");
        System.out.println("  2. Por CPF (todas as contas)");
        int opcao = lerInteiro("  Opção: ");

        if (opcao == 1) {
            System.out.print("  Número da conta: ");
            String numeroConta = scanner.nextLine().trim();
            Conta conta = bankService.buscarConta(numeroConta);
            if (conta == null) {
                System.out.println("  ✗ Conta não encontrada.");
            } else {
                conta.exibirDetalhes();
            }

        } else if (opcao == 2) {
            System.out.print("  CPF do cliente: ");
            String cpf = scanner.nextLine().trim();
            List<Conta> contas = bankService.buscarContasPorCpf(cpf);
            if (contas.isEmpty()) {
                System.out.println("  ✗ Nenhuma conta encontrada para este CPF.");
            } else {
                System.out.printf("%n  Cliente: %s — %d conta(s) encontrada(s):%n",
                        contas.get(0).getCliente().getNome(), contas.size());
                for (Conta c : contas) {
                    c.exibirDetalhes();
                }
            }
        }
    }

    // ─── SIMULAÇÃO ─────────────────────────────────────────────────────────────

    private void menuSimulacao() {
        System.out.println("\n  ─── SIMULAÇÃO DE RENDIMENTO ──────────────────────────");
        System.out.print("  Número da conta poupança: ");
        String numeroConta = scanner.nextLine().trim();

        Conta conta = bankService.buscarConta(numeroConta);
        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }
        if (!(conta instanceof ContaPoupanca cp)) {
            System.out.println("  ✗ Esta operação é exclusiva para Conta Poupança.");
            return;
        }

        System.out.println("\n  Tipo de simulação:");
        System.out.println("  1. Simular por número de meses");
        System.out.println("  2. Simular rendimento anual (5 anos)");
        int opcao = lerInteiro("  Opção: ");

        if (opcao == 1) {
            int meses = lerInteiro("  Quantos meses simular? ");
            cp.simularRendimento(meses);
        } else if (opcao == 2) {
            cp.simularRendimentoAnual();
        } else {
            System.out.println("  ✗ Opção inválida.");
        }
    }

    // ─── LISTAR CONTAS ─────────────────────────────────────────────────────────

    private void listarContas() {
        var todasContas = bankService.getTodasContas();
        if (todasContas.isEmpty()) {
            System.out.println("\n  Nenhuma conta cadastrada.");
            return;
        }

        System.out.println("\n  ─── CONTAS CADASTRADAS ───────────────────────────────");
        System.out.printf("  %-8s %-20s %-16s %-15s %-12s%n",
                "Conta", "Titular", "CPF", "Tipo", "Saldo");
        System.out.println("  " + "─".repeat(75));

        for (Conta c : todasContas.values()) {
            System.out.printf("  %-8s %-20s %-16s %-15s R$ %-10s%n",
                    c.getNumeroConta(),
                    truncar(c.getCliente().getNome(), 19),
                    c.getCliente().getCpf(),
                    c.getTipoConta(),
                    String.format("%.2f", c.getSaldo()));
        }
        System.out.println("  " + "─".repeat(75));
        System.out.printf("  Total de contas: %d%n", todasContas.size());
    }

    // ─── DADOS DE DEMONSTRAÇÃO ─────────────────────────────────────────────────

    private void carregarDadosDemostracao() {
        System.out.println("\n  Carregando dados de demonstração...");

        Cliente joao = new Cliente("João Silva", "123.456.789-00", "joao@email.com", "(31) 99999-0001");
        Cliente maria = new Cliente("Maria Oliveira", "987.654.321-00", "maria@email.com", "(31) 99999-0002");
        Cliente pedro = new Cliente("Pedro Santos", "111.222.333-44", "pedro@email.com", "(31) 99999-0003");

        bankService.cadastrarContaCorrente(joao, 2500.00, 500.00);
        bankService.cadastrarContaPoupanca(maria, 10000.00, 0.005);
        bankService.cadastrarContaCorrente(pedro, 1500.00, 1000.00);
        bankService.cadastrarContaPoupanca(pedro, 5000.00, 0.006);

        System.out.println("  ✓ Dados carregados! 4 contas criadas para demonstração.");
        System.out.println("  ✓ Use a opção '5' para listar todas as contas.");
    }

    // ─── HELPERS ───────────────────────────────────────────────────────────────

    private int lerInteiro(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Por favor, insira um número inteiro válido.");
            }
        }
    }

    private double lerDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Por favor, insira um valor numérico válido (ex: 1500.00).");
            }
        }
    }

    private String truncar(String texto, int maxLen) {
        if (texto == null) return "";
        return texto.length() > maxLen ? texto.substring(0, maxLen - 1) + "…" : texto;
    }
}
