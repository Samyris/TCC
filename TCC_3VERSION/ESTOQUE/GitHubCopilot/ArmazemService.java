import java.util.ArrayList;
import java.util.List;

public class ArmazemService {
    private List<Armazem> armazens = new ArrayList<>();
    private int contadorId = 1;

    public Armazem criarArmazem(String nome, String localizacao) {
        Armazem a = new Armazem(contadorId++, nome, localizacao);
        armazens.add(a);
        return a;
    }

    public List<Armazem> listarArmazens() {
        return armazens;
    }

    public Armazem atualizarArmazem(int id, String nome, String localizacao) {
        for (Armazem a : armazens) {
            if (a.getId() == id) {
                a.setNome(nome);
                a.setLocalizacao(localizacao);
                return a;
            }
        }
        return null;
    }

    public boolean excluirArmazem(int id) {
        return armazens.removeIf(a -> a.getId() == id);
    }
}
