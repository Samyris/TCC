import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public ContaCorrente abrirContaCorrente(String titular, double depositoInicial, double limite) {
        ContaCorrente cc = new ContaCorrente(titular, depositoInicial, limite);
        contas.add(cc);
        System.out.printf("  [OK] Conta Corrente aberta com sucesso!%n");
        System.out.printf("  Titular: %s | Nº: %d | Saldo inicial: R$ %.2f | Limite: R$ %.2f%n",
                titular, cc.getNumeroConta(), depositoInicial, limite);
        return cc;
    }

    public ContaPoupanca abrirContaPoupanca(String titular, double depositoInicial, double taxaMensal) {
        ContaPoupanca cp = new ContaPoupanca(titular, depositoInicial, taxaMensal);
        contas.add(cp);
        System.out.printf("  [OK] Conta Poupança aberta com sucesso!%n");
        System.out.printf("  Titular: %s | Nº: %d | Saldo inicial: R$ %.2f | Taxa mensal: %.4f%%%n",
                titular, cp.getNumeroConta(), depositoInicial, taxaMensal * 100);
        return cp;
    }

    public Conta buscarPorNumero(int numero) {
        for (Conta c : contas) {
            if (c.getNumeroConta() == numero) return c;
        }
        return null;
    }

    public Conta buscarPorTitular(String nome) {
        for (Conta c : contas) {
            if (c.getTitular().equalsIgnoreCase(nome)) return c;
        }
        return null;
    }

    public void listarContas() {
        System.out.println("\n  ╔═══════════════════════════════════════════════════════════════╗");
        System.out.printf("  ║       BANCO %s — %d conta(s) cadastrada(s)%n", nome, contas.size());
        System.out.println("  ╠═══════════════════════════════════════════════════════════════╣");
        if (contas.isEmpty()) {
            System.out.println("  ║  Nenhuma conta cadastrada.                                    ║");
        } else {
            System.out.printf("  ║  %-6s │ %-20s │ %-18s │ %-9s ║%n",
                    "Conta", "Titular", "Tipo", "Saldo");
            System.out.println("  ╠═══════════════════════════════════════════════════════════════╣");
            for (Conta c : contas) {
                System.out.printf("  ║  #%-5d │ %-20s │ %-18s │ R$%7.2f ║%n",
                        c.getNumeroConta(), c.getTitular(), c.getTipoConta(), c.getSaldo());
            }
        }
        System.out.println("  ╚═══════════════════════════════════════════════════════════════╝");
    }

    public void aplicarRendimentoTodasPoupancas() {
        System.out.println("\n  >> Aplicando rendimento mensal em todas as poupanças...");
        boolean alguma = false;
        for (Conta c : contas) {
            if (c instanceof ContaPoupanca) {
                System.out.printf("  Conta #%d (%s): ", c.getNumeroConta(), c.getTitular());
                ((ContaPoupanca) c).aplicarRendimentoMensal();
                alguma = true;
            }
        }
        if (!alguma) System.out.println("  Nenhuma conta poupança encontrada.");
    }

    public String getNome() { return nome; }
    public List<Conta> getContas() { return contas; }
}
