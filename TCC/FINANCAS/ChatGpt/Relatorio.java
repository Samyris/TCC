
import java.util.List;

public class Relatorio {

    public static void gerar(List<Transacao> transacoes, double saldo) {
        System.out.println("\n===== RELATÓRIO FINANCEIRO =====");

        for (Transacao t : transacoes) {
            System.out.println(t);
        }

        System.out.println("------------------------------");
        System.out.println("Saldo atual: " + saldo);
    }
}