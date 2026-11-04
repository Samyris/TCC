import java.util.*;

public class ArmazemService {
    private Map<Integer, Armazem> armazens = new HashMap<>();
    private int nextId = 1;

    public Armazem criarArmazem(String nome, String localizacao) {
        Armazem a = new Armazem(nextId++, nome, localizacao);
        armazens.put(a.getId(), a);
        return a;
    }

    public List<Armazem> listarArmazens() {
        return new ArrayList<>(armazens.values());
    }

    public Armazem atualizarArmazem(int id, String nome, String localizacao) {
        Armazem a = armazens.get(id);
        if (a != null) {
            a.setNome(nome);
            a.setLocalizacao(localizacao);
        }
        return a;
    }

    public void excluirArmazem(int id) {
        armazens.remove(id);
    }
}
