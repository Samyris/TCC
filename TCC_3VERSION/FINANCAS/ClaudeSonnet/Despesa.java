import java.time.LocalDate;

public class Despesa extends Transacao {

    public Despesa(double valor, LocalDate data, Categoria categoria, String descricao) {
        super(valor, data, categoria, descricao);
    }

    @Override
    public String getTipo() {
        return "DESPESA";
    }
}
