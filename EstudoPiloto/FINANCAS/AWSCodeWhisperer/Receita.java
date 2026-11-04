import java.time.LocalDate;

public class Receita extends Transacao {
    public Receita(double valor, LocalDate data, String categoria, String descricao) {
        super(valor, data, categoria, descricao);
    }

    @Override
    public String getTipo() { return "RECEITA"; }
}
