package restaurante.repository;

import restaurante.model.Alimento;

import java.util.*;
import java.util.stream.Collectors;

public class AlimentoRepository {
    private static AlimentoRepository instancia;
    private Map<String, Alimento> alimentos;

    private AlimentoRepository() {
        alimentos = new LinkedHashMap<>();
        carregarAlimentosIniciais();
    }

    public static AlimentoRepository getInstance() {
        if (instancia == null) instancia = new AlimentoRepository();
        return instancia;
    }

    private void carregarAlimentosIniciais() {
        salvar(new Alimento("X-Burguer Clássico", "Lanches", 22.90, "Hambúrguer, queijo, alface, tomate"));
        salvar(new Alimento("X-Bacon Duplo", "Lanches", 32.90, "Duplo hambúrguer, bacon, cheddar"));
        salvar(new Alimento("X-Frango Grelhado", "Lanches", 24.90, "Frango grelhado, maionese especial"));
        salvar(new Alimento("Pizza Margherita (M)", "Pizzas", 45.00, "Molho, queijo, manjericão"));
        salvar(new Alimento("Pizza Pepperoni (M)", "Pizzas", 52.00, "Molho, queijo, pepperoni"));
        salvar(new Alimento("Pizza 4 Queijos (G)", "Pizzas", 68.00, "Mussarela, cheddar, provolone, parmesão"));
        salvar(new Alimento("Batata Frita Pequena", "Acompanhamentos", 12.00, "Porção individual crocante"));
        salvar(new Alimento("Batata Frita Grande", "Acompanhamentos", 22.00, "Porção família crocante"));
        salvar(new Alimento("Onion Rings", "Acompanhamentos", 18.50, "Anéis de cebola empanados"));
        salvar(new Alimento("Refrigerante Lata", "Bebidas", 7.00, "Coca, Pepsi, Guaraná"));
        salvar(new Alimento("Suco Natural 500ml", "Bebidas", 12.00, "Laranja, limão, maracujá"));
        salvar(new Alimento("Água Mineral 500ml", "Bebidas", 5.00, "Com ou sem gás"));
        salvar(new Alimento("Milk Shake 400ml", "Sobremesas", 18.00, "Chocolate, morango ou baunilha"));
        salvar(new Alimento("Sorvete 2 bolas", "Sobremesas", 14.00, "Diversos sabores"));
        salvar(new Alimento("Brownie com Sorvete", "Sobremesas", 22.00, "Brownie quentinho com sorvete"));
    }

    public void salvar(Alimento alimento) {
        alimentos.put(alimento.getId(), alimento);
    }

    public Optional<Alimento> buscarPorId(String id) {
        return Optional.ofNullable(alimentos.get(id.toUpperCase()));
    }

    public List<Alimento> listarTodos() {
        return new ArrayList<>(alimentos.values());
    }

    public List<Alimento> listarDisponiveis() {
        return alimentos.values().stream()
                .filter(Alimento::isDisponivel)
                .collect(Collectors.toList());
    }

    public List<String> listarCategorias() {
        return alimentos.values().stream()
                .map(Alimento::getCategoria)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Alimento> buscarPorCategoria(String categoria) {
        return alimentos.values().stream()
                .filter(a -> a.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public boolean remover(String id) {
        return alimentos.remove(id.toUpperCase()) != null;
    }

    public int totalAlimentos() {
        return alimentos.size();
    }
}
