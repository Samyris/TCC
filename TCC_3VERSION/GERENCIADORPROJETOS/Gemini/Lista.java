import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

class Lista {
    String nome;
    List<Cartao> cartoes = new ArrayList<>();

    public Lista(String nome) {
        this.nome = nome;
    }
}