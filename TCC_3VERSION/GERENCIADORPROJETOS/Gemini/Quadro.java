import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

class Quadro {
    String nome;
    String descricao;
    List<Lista> listas = new ArrayList<>();

    public Quadro(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }
}