import java.time.LocalDate;

public class Despesa extends Transacao {

    public Despesa(int id, double valor, LocalDate data, Categoria categoria) {
        super(id, valor, data, categoria);
    }
}