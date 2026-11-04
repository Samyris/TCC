import java.util.*;

public class AlimentoRepository {
    private Map<Integer, Alimento> alimentos;
    private int proximoId;
    
    public AlimentoRepository() {
        this.alimentos = new HashMap<>();
        this.proximoId = 1;
        inicializarCardapio();
    }
    
    private void inicializarCardapio() {
        adicionarAlimento(new Alimento(proximoId++, "X-Burger", 25.90, "Sanduíches"));
        adicionarAlimento(new Alimento(proximoId++, "X-Salada", 28.90, "Sanduíches"));
        adicionarAlimento(new Alimento(proximoId++, "Pizza Margherita", 45.90, "Pizzas"));
        adicionarAlimento(new Alimento(proximoId++, "Pizza Calabresa", 49.90, "Pizzas"));
        adicionarAlimento(new Alimento(proximoId++, "Coca-Cola 2L", 12.90, "Bebidas"));
        adicionarAlimento(new Alimento(proximoId++, "Suco Natural", 8.90, "Bebidas"));
        adicionarAlimento(new Alimento(proximoId++, "Lasanha à Bolonhesa", 32.90, "Massas"));
        adicionarAlimento(new Alimento(proximoId++, "Salada Caesar", 22.90, "Saladas"));
    }
    
    public void adicionarAlimento(Alimento alimento) {
        alimentos.put(alimento.getId(), alimento);
    }
    
    public Alimento buscarPorId(int id) {
        return alimentos.get(id);
    }
    
    public List<Alimento> listarTodos() {
        return new ArrayList<>(alimentos.values());
    }
    
    public void removerAlimento(int id) {
        alimentos.remove(id);
    }
    
    public void atualizarAlimento(Alimento alimento) {
        alimentos.put(alimento.getId(), alimento);
    }
}