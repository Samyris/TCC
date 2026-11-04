import java.util.*;

public class ArmazemRepository {
    private Map<Integer, Armazem> armazens = new HashMap<>();
    private int sequence = 1;

    public Armazem salvar(String nome, String localizacao) {
        Armazem a = new Armazem(sequence++, nome, localizacao);
        armazens.put(a.getId(), a);
        return a;
    }

    public Collection<Armazem> listar() {
        return armazens.values();
    }

    public Armazem buscar(int id) {
        return armazens.get(id);
    }

    public void deletar(int id) {
        armazens.remove(id);
    }
}