import java.util.*;

public class BankService {
    private Map<String, Conta> contas;  // número da conta -> conta
    private Map<String, List<Conta>> clienteContas; // CPF -> lista de contas

    public BankService() {
        this.contas = new LinkedHashMap<>();
        this.clienteContas = new LinkedHashMap<>();
    }

    public ContaCorrente cadastrarContaCorrente(Cliente cliente, double saldoInicial, double limiteEspecial) {
        ContaCorrente conta = new ContaCorrente(cliente, saldoInicial, limiteEspecial);
        contas.put(conta.getNumeroConta(), conta);
        clienteContas.computeIfAbsent(cliente.getCpf(), k -> new ArrayList<>()).add(conta);
        return conta;
    }

    public ContaPoupanca cadastrarContaPoupanca(Cliente cliente, double saldoInicial, double taxaMensal) {
        ContaPoupanca conta = new ContaPoupanca(cliente, saldoInicial, taxaMensal);
        contas.put(conta.getNumeroConta(), conta);
        clienteContas.computeIfAbsent(cliente.getCpf(), k -> new ArrayList<>()).add(conta);
        return conta;
    }

    public Conta buscarConta(String numeroConta) {
        return contas.get(numeroConta);
    }

    public List<Conta> buscarContasPorCpf(String cpf) {
        return clienteContas.getOrDefault(cpf, new ArrayList<>());
    }

    public Map<String, Conta> getTodasContas() {
        return contas;
    }

    public boolean cpfJaCadastrado(String cpf) {
        return clienteContas.containsKey(cpf);
    }
}
