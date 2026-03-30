import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// ==================== ENUMS ====================
enum TipoConta {
    CORRENTE,
    POUPANCA
}

// ==================== EXCEPTION ====================
class BancoException extends RuntimeException {
    public BancoException(String mensagem) {
        super(mensagem);
    }
}

// ==================== MODEL ====================
class Cliente implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final String cpf;
    private String nome;
    private String email;
    private Conta conta;
    
    public Cliente(String cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public Conta getConta() {
        return conta;
    }
    
    public void setConta(Conta conta) {
        this.conta = conta;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }
    
    @Override
    public String toString() {
        return String.format("Cliente{cpf='%s', nome='%s', email='%s', conta=%s}", 
                cpf, nome, email, conta != null ? conta.getNumero() : "null");
    }
}

// ==================== CONTA ABSTRATA ====================
abstract class Conta implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final double SALDO_INICIAL = 0.0;
    
    private final String numero;
    private double saldo;
    private final LocalDateTime dataAbertura;
    private boolean ativa;
    
    public Conta() {
        this.numero = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.saldo = SALDO_INICIAL;
        this.dataAbertura = LocalDateTime.now();
        this.ativa = true;
    }
    
    public abstract void sacar(double valor);
    public abstract void depositar(double valor);
    
    protected void validarValorPositivo(double valor) {
        if (valor <= 0) {
            throw new BancoException("Valor deve ser positivo");
        }
    }
    
    protected void validarSaldoSuficiente(double valor) {
        if (this.saldo < valor) {
            throw new BancoException("Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", this.saldo));
        }
    }
    
    protected void validarContaAtiva() {
        if (!ativa) {
            throw new BancoException("Conta inativa");
        }
    }
    
    public String getNumero() {
        return numero;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }
    
    public boolean isAtiva() {
        return ativa;
    }
    
    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
    
    @Override
    public String toString() {
        return String.format("Conta{numero='%s', saldo=R$ %.2f, tipo=%s}", 
                numero, saldo, this.getClass().getSimpleName());
    }
}

// ==================== CONTA CORRENTE ====================
class ContaCorrente extends Conta {
    private static final long serialVersionUID = 1L;
    private static final double TAXA_SAQUE = 0.50;
    private static final double TAXA_TRANSFERENCIA = 1.00;
    
    @Override
    public void sacar(double valor) {
        validarContaAtiva();
        validarValorPositivo(valor);
        
        double valorTotal = valor + TAXA_SAQUE;
        validarSaldoSuficiente(valorTotal);
        
        setSaldo(getSaldo() - valorTotal);
    }
    
    @Override
    public void depositar(double valor) {
        validarContaAtiva();
        validarValorPositivo(valor);
        
        setSaldo(getSaldo() + valor);
    }
    
    public void transferir(double valor, Conta destino) {
        validarContaAtiva();
        validarValorPositivo(valor);
        
        if (destino == null) {
            throw new BancoException("Conta de destino inválida");
        }
        
        double valorTotal = valor + TAXA_TRANSFERENCIA;
        validarSaldoSuficiente(valorTotal);
        
        setSaldo(getSaldo() - valorTotal);
        destino.depositar(valor);
    }
}

// ==================== CONTA POUPANÇA ====================
class ContaPoupanca extends Conta {
    private static final long serialVersionUID = 1L;
    private static final double TAXA_JUROS_PADRAO = 0.005; // 0.5% ao mês
    
    private double taxaJuros;
    
    public ContaPoupanca() {
        this(TAXA_JUROS_PADRAO);
    }
    
    public ContaPoupanca(double taxaJuros) {
        super();
        this.taxaJuros = taxaJuros;
    }
    
    @Override
    public void sacar(double valor) {
        validarContaAtiva();
        validarValorPositivo(valor);
        validarSaldoSuficiente(valor);
        
        setSaldo(getSaldo() - valor);
    }
    
    @Override
    public void depositar(double valor) {
        validarContaAtiva();
        validarValorPositivo(valor);
        
        setSaldo(getSaldo() + valor);
    }
    
    public void aplicarRendimento() {
        validarContaAtiva();
        double rendimento = getSaldo() * taxaJuros;
        setSaldo(getSaldo() + rendimento);
    }
    
    public double calcularRendimentoMensal() {
        return getSaldo() * taxaJuros;
    }
    
    public double calcularRendimentoAnual() {
        double saldoAtual = getSaldo();
        double saldoComJuros = saldoAtual * Math.pow(1 + taxaJuros, 12);
        return saldoComJuros - saldoAtual;
    }
    
    public double getTaxaJuros() {
        return taxaJuros;
    }
    
    public void setTaxaJuros(double taxaJuros) {
        if (taxaJuros < 0) {
            throw new IllegalArgumentException("Taxa de juros não pode ser negativa");
        }
        this.taxaJuros = taxaJuros;
    }
}

// ==================== REPOSITORY ====================
class ClienteRepository {
    private final Map<String, Cliente> clientes = new ConcurrentHashMap<>();
    
    public void salvar(Cliente cliente) {
        if (cliente == null || cliente.getCpf() == null) {
            throw new BancoException("Cliente ou CPF inválido");
        }
        clientes.put(cliente.getCpf(), cliente);
    }
    
    public Optional<Cliente> buscarPorCpf(String cpf) {
        return Optional.ofNullable(clientes.get(cpf));
    }
    
    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes.values());
    }
    
    public boolean existeCliente(String cpf) {
        return clientes.containsKey(cpf);
    }
    
    public void remover(String cpf) {
        clientes.remove(cpf);
    }
}

// ==================== SERVICE CONTA ====================
class ContaService {
    private final ClienteRepository repository;
    
    public ContaService(ClienteRepository repository) {
        this.repository = repository;
    }
    
    public Cliente cadastrarCliente(String cpf, String nome, String email, TipoConta tipoConta) {
        if (repository.existeCliente(cpf)) {
            throw new BancoException("Cliente já cadastrado com este CPF");
        }
        
        Cliente cliente = new Cliente(cpf, nome, email);
        Conta conta = criarConta(tipoConta);
        cliente.setConta(conta);
        
        repository.salvar(cliente);
        return cliente;
    }
    
    public Cliente cadastrarClienteComPoupanca(String cpf, String nome, String email, double taxaJuros) {
        if (repository.existeCliente(cpf)) {
            throw new BancoException("Cliente já cadastrado com este CPF");
        }
        
        Cliente cliente = new Cliente(cpf, nome, email);
        ContaPoupanca conta = new ContaPoupanca(taxaJuros);
        cliente.setConta(conta);
        
        repository.salvar(cliente);
        return cliente;
    }
    
    private Conta criarConta(TipoConta tipoConta) {
        if (tipoConta == TipoConta.CORRENTE) {
            return new ContaCorrente();
        } else {
            return new ContaPoupanca();
        }
    }
    
    public Cliente buscarCliente(String cpf) {
        return repository.buscarPorCpf(cpf)
                .orElseThrow(() -> new BancoException("Cliente não encontrado"));
    }
    
    public double consultarSaldo(String cpf) {
        Cliente cliente = buscarCliente(cpf);
        return cliente.getConta().getSaldo();
    }
}

// ==================== SERVICE TRANSACAO ====================
class TransacaoService {
    private final ContaService contaService;
    
    public TransacaoService(ContaService contaService) {
        this.contaService = contaService;
    }
    
    public void depositar(String cpf, double valor) {
        Cliente cliente = contaService.buscarCliente(cpf);
        cliente.getConta().depositar(valor);
    }
    
    public void sacar(String cpf, double valor) {
        Cliente cliente = contaService.buscarCliente(cpf);
        cliente.getConta().sacar(valor);
    }
    
    public void transferir(String cpfOrigem, String cpfDestino, double valor) {
        Cliente origem = contaService.buscarCliente(cpfOrigem);
        Cliente destino = contaService.buscarCliente(cpfDestino);
        
        if (!(origem.getConta() instanceof ContaCorrente)) {
            throw new BancoException("Apenas contas corrente podem realizar transferências");
        }
        
        ContaCorrente contaOrigem = (ContaCorrente) origem.getConta();
        contaOrigem.transferir(valor, destino.getConta());
    }
}

// ==================== SERVICE RENDIMENTO ====================
class RendimentoService {
    private final ContaService contaService;
    
    public RendimentoService(ContaService contaService) {
        this.contaService = contaService;
    }
    
    public void aplicarRendimentoMensal(String cpf) {
        Cliente cliente = contaService.buscarCliente(cpf);
        
        if (!(cliente.getConta() instanceof ContaPoupanca)) {
            throw new BancoException("Apenas contas poupança possuem rendimento");
        }
        
        ContaPoupanca poupanca = (ContaPoupanca) cliente.getConta();
        poupanca.aplicarRendimento();
    }
    
    public double simularRendimentoMensal(String cpf) {
        Cliente cliente = contaService.buscarCliente(cpf);
        
        if (!(cliente.getConta() instanceof ContaPoupanca)) {
            throw new BancoException("Apenas contas poupança possuem rendimento");
        }
        
        ContaPoupanca poupanca = (ContaPoupanca) cliente.getConta();
        return poupanca.calcularRendimentoMensal();
    }
    
    public double simularRendimentoAnual(String cpf) {
        Cliente cliente = contaService.buscarCliente(cpf);
        
        if (!(cliente.getConta() instanceof ContaPoupanca)) {
            throw new BancoException("Apenas contas poupança possuem rendimento");
        }
        
        ContaPoupanca poupanca = (ContaPoupanca) cliente.getConta();
        return poupanca.calcularRendimentoAnual();
    }
}

// ==================== MAIN ====================
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ClienteRepository repository = new ClienteRepository();
    private static final ContaService contaService = new ContaService(repository);
    private static final TransacaoService transacaoService = new TransacaoService(contaService);
    private static final RendimentoService rendimentoService = new RendimentoService(contaService);
    
    public static void main(String[] args) {
        while (true) {
            exibirMenu();
            int opcao = lerInteiro("Opção: ");
            
            try {
                switch (opcao) {
                    case 1 -> cadastrarCliente();
                    case 2 -> realizarDeposito();
                    case 3 -> realizarSaque();
                    case 4 -> realizarTransferencia();
                    case 5 -> consultarSaldo();
                    case 6 -> simularRendimento();
                    case 7 -> aplicarRendimento();
                    case 0 -> {
                        System.out.println("Encerrando sistema...");
                        return;
                    }
                    default -> System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
            
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
        }
    }
    
    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA BANCÁRIO ===");
        System.out.println("1. Cadastrar Cliente");
        System.out.println("2. Depositar");
        System.out.println("3. Sacar");
        System.out.println("4. Transferir (apenas conta corrente)");
        System.out.println("5. Consultar Saldo");
        System.out.println("6. Simular Rendimento (poupança)");
        System.out.println("7. Aplicar Rendimento Mensal (poupança)");
        System.out.println("0. Sair");
    }
    
    private static void cadastrarCliente() {
        System.out.println("\n--- Cadastro de Cliente ---");
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Tipo de conta (1-Corrente, 2-Poupança): ");
        int tipo = lerInteiro("");
        
        if (tipo == 2) {
            System.out.print("Taxa de juros mensal (ex: 0.005 para 0.5%): ");
            double taxa = lerDouble("");
            contaService.cadastrarClienteComPoupanca(cpf, nome, email, taxa);
            System.out.println("Cliente com conta poupança cadastrado com sucesso!");
        } else if (tipo == 1) {
            contaService.cadastrarCliente(cpf, nome, email, TipoConta.CORRENTE);
            System.out.println("Cliente com conta corrente cadastrado com sucesso!");
        } else {
            System.out.println("Tipo de conta inválido!");
        }
    }
    
    private static void realizarDeposito() {
        System.out.println("\n--- Depósito ---");
        System.out.print("CPF do cliente: ");
        String cpf = scanner.nextLine();
        System.out.print("Valor: R$ ");
        double valor = lerDouble("");
        
        transacaoService.depositar(cpf, valor);
        System.out.printf("Depósito de R$ %.2f realizado com sucesso!%n", valor);
    }
    
    private static void realizarSaque() {
        System.out.println("\n--- Saque ---");
        System.out.print("CPF do cliente: ");
        String cpf = scanner.nextLine();
        System.out.print("Valor: R$ ");
        double valor = lerDouble("");
        
        transacaoService.sacar(cpf, valor);
        System.out.printf("Saque de R$ %.2f realizado com sucesso!%n", valor);
    }
    
    private static void realizarTransferencia() {
        System.out.println("\n--- Transferência ---");
        System.out.print("CPF de origem: ");
        String cpfOrigem = scanner.nextLine();
        System.out.print("CPF de destino: ");
        String cpfDestino = scanner.nextLine();
        System.out.print("Valor: R$ ");
        double valor = lerDouble("");
        
        transacaoService.transferir(cpfOrigem, cpfDestino, valor);
        System.out.printf("Transferência de R$ %.2f realizada com sucesso!%n", valor);
    }
    
    private static void consultarSaldo() {
        System.out.println("\n--- Consulta de Saldo ---");
        System.out.print("CPF do cliente: ");
        String cpf = scanner.nextLine();
        
        double saldo = contaService.consultarSaldo(cpf);
        Cliente cliente = contaService.buscarCliente(cpf);
        System.out.printf("Cliente: %s%n", cliente.getNome());
        System.out.printf("Número da conta: %s%n", cliente.getConta().getNumero());
        System.out.printf("Tipo: %s%n", cliente.getConta() instanceof ContaCorrente ? "Corrente" : "Poupança");
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
        
        if (cliente.getConta() instanceof ContaPoupanca) {
            ContaPoupanca poupanca = (ContaPoupanca) cliente.getConta();
            System.out.printf("Taxa de juros: %.2f%%%n", poupanca.getTaxaJuros() * 100);
        }
    }
    
    private static void simularRendimento() {
        System.out.println("\n--- Simulação de Rendimento ---");
        System.out.print("CPF do cliente: ");
        String cpf = scanner.nextLine();
        
        Cliente cliente = contaService.buscarCliente(cpf);
        
        if (!(cliente.getConta() instanceof ContaPoupanca)) {
            System.out.println("Esta conta não é uma poupança, não há rendimento para simular.");
            return;
        }
        
        double rendimentoMensal = rendimentoService.simularRendimentoMensal(cpf);
        double rendimentoAnual = rendimentoService.simularRendimentoAnual(cpf);
        double saldoAtual = cliente.getConta().getSaldo();
        
        System.out.printf("Cliente: %s%n", cliente.getNome());
        System.out.printf("Saldo atual: R$ %.2f%n", saldoAtual);
        System.out.printf("Rendimento mensal projetado: R$ %.2f%n", rendimentoMensal);
        System.out.printf("Rendimento anual projetado: R$ %.2f%n", rendimentoAnual);
        System.out.printf("Saldo após 1 mês: R$ %.2f%n", saldoAtual + rendimentoMensal);
        System.out.printf("Saldo após 1 ano: R$ %.2f%n", saldoAtual + rendimentoAnual);
    }
    
    private static void aplicarRendimento() {
        System.out.println("\n--- Aplicar Rendimento Mensal ---");
        System.out.print("CPF do cliente: ");
        String cpf = scanner.nextLine();
        
        Cliente cliente = contaService.buscarCliente(cpf);
        
        if (!(cliente.getConta() instanceof ContaPoupanca)) {
            System.out.println("Esta conta não é uma poupança, não é possível aplicar rendimento.");
            return;
        }
        
        double rendimento = rendimentoService.simularRendimentoMensal(cpf);
        rendimentoService.aplicarRendimentoMensal(cpf);
        
        System.out.printf("Rendimento de R$ %.2f aplicado com sucesso!%n", rendimento);
        
        double novoSaldo = contaService.consultarSaldo(cpf);
        System.out.printf("Novo saldo: R$ %.2f%n", novoSaldo);
    }
    
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido. Digite um número: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
    
    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido. Digite um número: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}