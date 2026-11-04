import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Cardapio {
    private List<Alimento> alimentos;

    public Cardapio() {
        this.alimentos = new ArrayList<>();
        carregarAlimentosIniciais();
    }

    private void carregarAlimentosIniciais() {
        alimentos.add(new Alimento("Frango Grelhado",     "Peito de frango grelhado com legumes",    32.90, "Prato Principal"));
        alimentos.add(new Alimento("Bife à Milanesa",     "Bife empanado com fritas e salada",       38.50, "Prato Principal"));
        alimentos.add(new Alimento("Macarrão Carbonara",  "Massa com molho cremoso e bacon",         29.90, "Massa"));
        alimentos.add(new Alimento("Pizza Margherita",    "Molho de tomate, mussarela e manjericão", 45.00, "Pizza"));
        alimentos.add(new Alimento("Pizza Calabresa",     "Molho, mussarela e calabresa",            47.00, "Pizza"));
        alimentos.add(new Alimento("Salada Caesar",       "Alface, croutons, parmesão e molho",      22.00, "Salada"));
        alimentos.add(new Alimento("Sopa de Legumes",     "Sopa cremosa com legumes da estação",     18.00, "Entrada"));
        alimentos.add(new Alimento("Bruschetta",          "Pão torrado com tomate e manjericão",     16.00, "Entrada"));
        alimentos.add(new Alimento("Refrigerante",        "Lata 350ml",                               7.00, "Bebida"));
        alimentos.add(new Alimento("Suco Natural",        "Suco de fruta fresca 400ml",              12.00, "Bebida"));
        alimentos.add(new Alimento("Água Mineral",        "Garrafa 500ml",                            5.00, "Bebida"));
        alimentos.add(new Alimento("Pudim de Leite",      "Pudim caseiro com calda",                 14.00, "Sobremesa"));
        alimentos.add(new Alimento("Brownie com Sorvete", "Brownie quente com sorvete de creme",     18.00, "Sobremesa"));
    }

    public void cadastrarAlimento(Alimento alimento) {
        alimentos.add(alimento);
    }

    public Optional<Alimento> buscarPorId(int id) {
        return alimentos.stream().filter(a -> a.getId() == id).findFirst();
    }

    public List<Alimento> listarTodos() {
        return new ArrayList<>(alimentos);
    }

    public List<Alimento> listarDisponiveis() {
        return alimentos.stream().filter(Alimento::isDisponivel).collect(Collectors.toList());
    }

    public List<String> listarCategorias() {
        return alimentos.stream()
                .map(Alimento::getCategoria)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Alimento> listarPorCategoria(String categoria) {
        return alimentos.stream()
                .filter(a -> a.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public void exibirCardapio() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                      📋  CARDÁPIO  📋");
        System.out.println("=".repeat(70));
        System.out.printf("  %-4s %-25s %-15s %9s  %s%n", "ID", "NOME", "CATEGORIA", "PREÇO", "STATUS");
        System.out.println("-".repeat(70));

        for (String categoria : listarCategorias()) {
            System.out.println("\n  [ " + categoria.toUpperCase() + " ]");
            listarPorCategoria(categoria).forEach(a -> System.out.println("  " + a));
        }

        System.out.println("=".repeat(70));
    }
}
