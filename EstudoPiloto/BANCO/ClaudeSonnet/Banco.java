import java.util.ArrayList;
import java.util.List;

public class Banco {

    private String nomeBanco;
    private List<Conta> contas;
    private int proximoNumero;

    public Banco(String nomeBanco) {
        this.nomeBanco     = nomeBanco;
        this.contas        = new ArrayList<>();
        this.proximoNumero = 1000;
    }

    // ------------------------------------------------------------------
    // Cadastro
    // ------------------------------------------------------------------

    public ContaCorrente cadastrarContaCorrente(String nome, String cpf, double depositoInicial) {
        if (cpfJaCadastrado(cpf)) {
            System.out.println("[ERRO] CPF " + cpf + " ja possui uma conta neste banco.");
            return null;
        }
        Cliente cliente = new Cliente(nome, cpf);
        String numero   = gerarNumeroConta();
        ContaCorrente cc = new ContaCorrente(numero, cliente, depositoInicial);
        contas.add(cc);
        System.out.println("[OK] Conta Corrente criada com sucesso!");
        System.out.println("     Numero da conta : " + numero);
        System.out.printf( "     Deposito inicial: R$ %.2f%n", depositoInicial);
        return cc;
    }

    public ContaPoupanca cadastrarContaPoupanca(String nome, String cpf,
                                                double depositoInicial, double taxaMensal) {
        if (cpfJaCadastrado(cpf)) {
            System.out.println("[ERRO] CPF " + cpf + " ja possui uma conta neste banco.");
            return null;
        }
        Cliente cliente = new Cliente(nome, cpf);
        String numero   = gerarNumeroConta();
        ContaPoupanca cp = new ContaPoupanca(numero, cliente, depositoInicial, taxaMensal);
        contas.add(cp);
        System.out.println("[OK] Conta Poupanca criada com sucesso!");
        System.out.println("     Numero da conta : " + numero);
        System.out.printf( "     Deposito inicial: R$ %.2f%n", depositoInicial);
        System.out.printf( "     Taxa mensal      : %.4f%%%n", taxaMensal * 100);
        return cp;
    }

    // ------------------------------------------------------------------
    // Busca
    // ------------------------------------------------------------------

    public Conta buscarPorNumero(String numero) {
        for (Conta c : contas) {
            if (c.getNumeroConta().equals(numero)) return c;
        }
        System.out.println("[ERRO] Conta " + numero + " nao encontrada.");
        return null;
    }

    public Conta buscarPorCpf(String cpf) {
        for (Conta c : contas) {
            if (c.getCliente().getCpf().equals(cpf)) return c;
        }
        System.out.println("[ERRO] Nenhuma conta encontrada para o CPF " + cpf + ".");
        return null;
    }

    // ------------------------------------------------------------------
    // Listagem
    // ------------------------------------------------------------------

    public void listarContas() {
        System.out.println("\n========================================");
        System.out.println("  CLIENTES - " + nomeBanco);
        System.out.println("========================================");
        if (contas.isEmpty()) {
            System.out.println("  Nenhuma conta cadastrada.");
        } else {
            for (Conta c : contas) {
                System.out.printf("  [%s] %-20s | Conta: %s | Saldo: R$ %.2f%n",
                        c.getTipoConta().substring(0, 2),
                        c.getCliente().getNome(),
                        c.getNumeroConta(),
                        c.getSaldo());
            }
        }
        System.out.println("========================================");
    }

    // ------------------------------------------------------------------
    // Auxiliares
    // ------------------------------------------------------------------

    private String gerarNumeroConta() {
        return String.valueOf(proximoNumero++);
    }

    private boolean cpfJaCadastrado(String cpf) {
        for (Conta c : contas) {
            if (c.getCliente().getCpf().equals(cpf)) return true;
        }
        return false;
    }

    public String getNomeBanco() { return nomeBanco; }
}
