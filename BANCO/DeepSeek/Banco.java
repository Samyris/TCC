import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Banco {
    private Map<String, Conta> contas;
    private Scanner scanner;
    private int proximoNumeroConta;
    
    public Banco() {
        contas = new HashMap<>();
        scanner = new Scanner(System.in);
        proximoNumeroConta = 1000;
    }
    
    public void executar() {
        int opcao;
        do {
            mostrarMenu();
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
                    configurarTaxaJuros();
                    break;
                case 9:
                    listarContas();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void mostrarMenu() {
        System.out.println("\n=== SISTEMA BANCÁRIO ===");
        System.out.println("1. Cadastrar novo cliente");
        System.out.println("2. Depositar");
        System.out.println("3. Sacar");
        System.out.println("4. Transferir (apenas Conta Corrente)");
        System.out.println("5. Consultar saldo");
        System.out.println("6. Simular rendimento (Conta Poupança)");
        System.out.println("7. Aplicar rendimento mensal (Conta Poupança)");
        System.out.println("8. Configurar taxa de juros (Conta Poupança)");
        System.out.println("9. Listar todas as contas");
        System.out.println("0. Sair");
    }
    
    private void cadastrarCliente() {
        System.out.println("\n=== CADASTRO DE CLIENTE ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.println("\nTipo de conta:");
        System.out.println("1. Conta Corrente");
        System.out.println("2. Conta Poupança");
        int tipo = lerInteiro("Escolha: ");
        
        Cliente cliente = new Cliente(nome, cpf, email);
        String numeroConta = String.valueOf(proximoNumeroConta++);
        
        Conta conta;
        if (tipo == 1) {
            conta = new ContaCorrente(numeroConta, cliente);
            System.out.println("Conta Corrente criada com sucesso!");
        } else if (tipo == 2) {
            conta = new ContaPoupanca(numeroConta, cliente);
            System.out.println("Conta Poupança criada com sucesso!");
        } else {
            System.out.println("Tipo inválido!");
            return;
        }
        
        contas.put(numeroConta, conta);
        System.out.printf("Número da conta: %s%n", numeroConta);
    }
    
    private void realizarDeposito() {
        String numeroConta = lerString("Número da conta: ");
        Conta conta = contas.get(numeroConta);
        
        if (conta != null) {
            double valor = lerDouble("Valor para depósito: R$ ");
            conta.depositar(valor);
        } else {
            System.out.println("Conta não encontrada!");
        }
    }
    
    private void realizarSaque() {
        String numeroConta = lerString("Número da conta: ");
        Conta conta = contas.get(numeroConta);
        
        if (conta != null) {
            double valor = lerDouble("Valor para saque: R$ ");
            conta.sacar(valor);
        } else {
            System.out.println("Conta não encontrada!");
        }
    }
    
    private void realizarTransferencia() {
        String numeroContaOrigem = lerString("Número da conta origem: ");
        Conta contaOrigem = contas.get(numeroContaOrigem);
        
        if (contaOrigem == null) {
            System.out.println("Conta origem não encontrada!");
            return;
        }
        
        if (!(contaOrigem instanceof ContaCorrente)) {
            System.out.println("Apenas contas correntes podem realizar transferências!");
            return;
        }
        
        String numeroContaDestino = lerString("Número da conta destino: ");
        Conta contaDestino = contas.get(numeroContaDestino);
        
        if (contaDestino == null) {
            System.out.println("Conta destino não encontrada!");
            return;
        }
        
        double valor = lerDouble("Valor para transferência: R$ ");
        ((ContaCorrente) contaOrigem).transferir(contaDestino, valor);
    }
    
    private void consultarSaldo() {
        String numeroConta = lerString("Número da conta: ");
        Conta conta = contas.get(numeroConta);
        
        if (conta != null) {
            System.out.println("\n=== DADOS DA CONTA ===");
            System.out.println(conta.getCliente());
            System.out.println("Tipo: " + conta.getTipoConta());
            System.out.println("Número: " + conta.getNumeroConta());
            conta.consultarSaldo();
        } else {
            System.out.println("Conta não encontrada!");
        }
    }
    
    private void simularRendimentoPoupanca() {
        String numeroConta = lerString("Número da conta poupança: ");
        Conta conta = contas.get(numeroConta);
        
        if (conta != null && conta instanceof ContaPoupanca) {
            int meses = lerInteiro("Número de meses para simulação: ");
            ((ContaPoupanca) conta).simularRendimentoMensal(meses);
        } else {
            System.out.println("Conta poupança não encontrada!");
        }
    }
    
    private void aplicarRendimentoMensal() {
        String numeroConta = lerString("Número da conta poupança: ");
        Conta conta = contas.get(numeroConta);
        
        if (conta != null && conta instanceof ContaPoupanca) {
            ((ContaPoupanca) conta).aplicarRendimentoMensal();
        } else {
            System.out.println("Conta poupança não encontrada!");
        }
    }
    
    private void configurarTaxaJuros() {
        System.out.printf("Taxa atual: %.2f%% ao mês%n", ContaPoupanca.getTaxaJurosMensal() * 100);
        double novaTaxa = lerDouble("Nova taxa de juros mensal (ex: 0.005 = 0.5%): ");
        ContaPoupanca.setTaxaJurosMensal(novaTaxa);
    }
    
    private void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada!");
            return;
        }
        
        System.out.println("\n=== LISTA DE CONTAS ===");
        for (Conta conta : contas.values()) {
            System.out.printf("Conta: %s | Tipo: %s | Cliente: %s | Saldo: R$ %.2f%n",
                            conta.getNumeroConta(), conta.getTipoConta(),
                            conta.getCliente().getNome(), conta.getSaldo());
        }
    }
    
    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
    
    private double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
    
    private String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
    
    public static void main(String[] args) {
        Banco banco = new Banco();
        banco.executar();
    }
}