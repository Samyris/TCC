import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

class Cartao {
    String titulo;
    String descricao;
    LocalDate dataVencimento;

    public Cartao(String titulo, String descricao, LocalDate dataVencimento) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public String toString() {
        return String.format("[%s] - %s (Vence: %s)", titulo, descricao, dataVencimento);
    }
}



