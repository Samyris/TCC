import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        GerenciadorFinanceiro sistema = new GerenciadorFinanceiro();

        // 1. Registrando Receitas
        Transacao salario = new Transacao(new BigDecimal("5000.00"), LocalDate.now(), "Salário", "Salário Mensal", TipoTransacao.RECEITA);
        Transacao freela = new Transacao(new BigDecimal("1500.00"), LocalDate.now().minusDays(2), "Freelance", "Desenvolvimento de API", TipoTransacao.RECEITA);
        sistema.registrarTransacao(salario);
        sistema.registrarTransacao(freela);

        // 2. Registrando Despesas
        Transacao aluguel = new Transacao(new BigDecimal("1200.00"), LocalDate.now(), "Moradia", "Aluguel do apartamento", TipoTransacao.DESPESA);
        Transacao mercado = new Transacao(new BigDecimal("600.00"), LocalDate.now(), "Alimentação", "Compras do mês", TipoTransacao.DESPESA);
        Transacao energia = new Transacao(new BigDecimal("150.00"), LocalDate.now(), "Contas", "Conta de Luz", TipoTransacao.DESPESA);
        sistema.registrarTransacao(aluguel);
        sistema.registrarTransacao(mercado);
        Transacao transacaoParaExcluir = sistema.registrarTransacao(energia);

        // 3. Atualizando uma transação (Ex: Mercado ficou mais caro)
        sistema.atualizarTransacao(mercado.getId(), new BigDecimal("750.00").doubleValue(), null, null, "Compras do mês + Extras");

        // 4. Excluindo uma transação (Ex: Dividiu a conta de energia e não vai registrar agora)
        sistema.excluirTransacao(transacaoParaExcluir.getId());

        // 5, 6, 7 e 8. Gerando o relatório completo (que já inclui saldo e categorias)
        sistema.gerarRelatorio();
    }
}