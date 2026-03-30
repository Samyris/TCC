import java.util.ArrayList;
import java.util.List;

public class GerenciadorProjetos {
    private List<Quadro> quadros = new ArrayList<>();

    // CRUD de Quadros
    public void criarQuadro(String nome, String desc) {
        quadros.add(new Quadro(nome, desc));
    }

    public List<Quadro> listarQuadros() { return quadros; }

    public Quadro buscarQuadro(String nome) {
        return quadros.stream()
                .filter(q -> q.getNome().equalsIgnoreCase(nome))
                .findFirst().orElse(null);
    }

    public void excluirQuadro(String nome) {
        quadros.removeIf(q -> q.getNome().equalsIgnoreCase(nome));
    }
}