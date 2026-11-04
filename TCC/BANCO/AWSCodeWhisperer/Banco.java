import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Conta> contas = new ArrayList<>();

    public void cadastrar(Conta conta) {
        contas.add(conta);
        System.out.println("Conta cadastrada: " + conta);
    }

    public Conta buscar(String titular) {
        return contas.stream()
                .filter(c -> c.getTitular().equalsIgnoreCase(titular))
                .findFirst()
                .orElse(null);
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }
        contas.forEach(System.out::println);
    }
}
