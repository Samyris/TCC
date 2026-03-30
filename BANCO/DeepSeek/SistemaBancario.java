
import java.util.Scanner;

// Classe principal com o menu interativo
public class SistemaBancario {
    private static Scanner scanner = new Scanner(System.in);
    private static Banco banco = new Banco();
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    realizarDeposito();
                    break;
                case 3:
                    realizarSaque();
                    break;
                case 4:
                    realizarTransferencia();
                    break;
                case 5:
                    consultarSaldo();
                    break;
                case 6:
                    simularRendimentoPoupanca();
                    break;
                case 7:
                    aplicarRendimentoMensal();
                    break;
                case 8:
                    banco.exibirTodasContas();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n=== Sistema Bancário ===");
        System.out.println("1 - Cadastrar novo cliente");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Transferir");
        System.out.println("5 - Consultar saldo");
        System.out.println("6 - Simular rendimento (Conta Poupança)");
        System.out.println("7 - Aplicar rendimento mensal (Conta Poupança)");
        System.out.println("8 - Listar todas as contas");
        System.out.println("0 - Sair");
    }
    
    private static void cadastrarCliente() {
        System.out.println("\n=== Cadastro de Novo Cliente ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        
        Cliente cliente = new Cliente(nome, cpf, endereco);
        
        System.out.println("\nTipo de conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        int tipo = lerInteiro("Escolha: ");
        
        String tipoConta = "";
        double taxaJuros = 0;
        
        if (tipo == 1) {
            tipoConta = "corrente";
        } else if (tipo == 2) {
            tipoConta = "poupanca";
            taxaJuros = lerDouble("Taxa de juros mensal (%): ");
        } else {
            System.out.println("Opção inválida!");
            return;
        }
        
        banco.cadastrarCliente(cliente, tipoConta, taxaJuros);
    }
    
    private static void realizarDeposito() {
        System.out.println("\n=== Depósito ===");
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);
        
        if (conta != null) {
            double valor = lerDouble("Valor do depósito: R$ ");
            conta.depositar(valor);
        } else {
            System.out.println("Conta não encontrada!");
        }
    }
    
    private static void realizarSaque() {
        System.out.println("\n=== Saque ===");
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);
        
        if (conta != null) {
            double valor = lerDouble("Valor do saque: R$ ");
            conta.sacar(valor);
        } else {
            System.out.println("Conta não encontrada!");
        }
    }
    
    private static void realizarTransferencia() {
        System.out.println("\n=== Transferência ===");
        int numeroOrigem = lerInteiro("Número da conta de origem: ");
        Conta contaOrigem = banco.buscarConta(numeroOrigem);
        
        if (contaOrigem == null) {
            System.out.println("Conta de origem não encontrada!");
            return;
        }
        
        if (!(contaOrigem instanceof ContaCorrente)) {
            System.out.println("Apenas contas corrente podem realizar transferências!");
            return;
        }
        
        int numeroDestino = lerInteiro("Número da conta de destino: ");
        Conta contaDestino = banco.buscarConta(numeroDestino);
        
        if (contaDestino == null) {
            System.out.println("Conta de destino não encontrada!");
            return;
        }
        
        double valor = lerDouble("Valor da transferência: R$ ");
        ((ContaCorrente) contaOrigem).transferir(contaDestino, valor);
    }
    
    private static void consultarSaldo() {
        System.out.println("\n=== Consulta de Saldo ===");
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);
        
        if (conta != null) {
            System.out.println("\nCliente: " + conta.getCliente().getNome());
            System.out.println("Saldo atual: R$ " + String.format("%.2f", conta.getSaldo()));
            conta.exibirTipoConta();
        } else {
            System.out.println("Conta não encontrada!");
        }
    }
    
    private static void simularRendimentoPoupanca() {
        System.out.println("\n=== Simulação de Rendimento ===");
        int numero = lerInteiro("Número da conta poupança: ");
        Conta conta = banco.buscarConta(numero);
        
        if (conta instanceof ContaPoupanca) {
            ContaPoupanca poupanca = (ContaPoupanca) conta;
            System.out.println("\n1 - Simular rendimento mensal");
            System.out.println("2 - Simular rendimento anual");
            int opcao = lerInteiro("Escolha: ");
            
            if (opcao == 1) {
                poupanca.simularRendimentoMensal();
            } else if (opcao == 2) {
                poupanca.simularRendimentoAnual();
            } else {
                System.out.println("Opção inválida!");
            }
        } else {
            System.out.println("Conta não encontrada ou não é uma conta poupança!");
        }
    }
    
    private static void aplicarRendimentoMensal() {
        System.out.println("\n=== Aplicar Rendimento Mensal ===");
        int numero = lerInteiro("Número da conta poupança: ");
        Conta conta = banco.buscarConta(numero);
        
        if (conta instanceof ContaPoupanca) {
            ContaPoupanca poupanca = (ContaPoupanca) conta;
            poupanca.aplicarRendimentoMensal();
        } else {
            System.out.println("Conta não encontrada ou não é uma conta poupança!");
        }
    }
    
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        int valor = scanner.nextInt();
        scanner.nextLine(); // Consumir a quebra de linha
        return valor;
    }
    
    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Consumir a quebra de linha
        return valor;
    }
}