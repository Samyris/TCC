
import java.time.LocalDate;

public class Receita extends Transacao {

    public Receita(int id, double valor, LocalDate data, Categoria categoria) {
        super(id, valor, data, categoria);
    }

    @Override
    public String toString() {
        return "Receita{" +
                "id=" + id +
                ", valor=" + valor +
                ", data=" + data +
                ", categoria=" + categoria +
                '}';
    }
}