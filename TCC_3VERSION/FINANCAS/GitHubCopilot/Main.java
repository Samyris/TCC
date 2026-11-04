import java.util.*;
import java.time.LocalDate;

// Classe base
abstract class Transacao {
    private double valor;
    private LocalDate data;
    private String categoria;

    public Transacao(double valor, LocalDate data, String categoria) {
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Valor: " + valor + ", Data: " + data + ", Categoria: " + categoria;
    }
}

// Receita
class Receita extends Transacao {
    public Receita(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Despesa
class Despesa extends Transacao {
    public Despesa(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Gerenciador financeiro
class FinanceManager {
    private List<Receita> receitas = new ArrayList<>();
    private List<Despesa> despesas = new ArrayList<>();

    // Adicionar
    public void adicionarReceita(Receita r) { receitas.add(r); }
    public void adicionarDespesa(Despesa d) { despesas.add(d); }

    // Atualizar
    public void atualizarReceita(int index, Receita r) { receitas.set(index, r); }
    public void atualizarDespesa(int index, Despesa d) { despesas.set(index, d); }

    // Excluir
    public void excluirReceita(int index) { receitas.remove(index); }
    public void excluirDespesa(int index) { despesas.remove(index); }

    // Saldo atual
    public double calcularSaldo() {
        double totalReceitas = receitas.stream().mapToDouble(Receita::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Despesa::getValor).sum();
        return totalReceitas - totalDespesas;
    }

    // Visualizar por categoria
    public void visualizarReceitasPorCategoria(String categoria) {
        receitas.stream()
                .filter(r -> r.getCategoria().equalsIgnoreCase(categoria))
                .forEach(System.out::println);
    }

    public void visualizarDespesasPorCategoria(String categoria) {
        despesas.stream()
                .filter(d -> d.getCategoria().equalsIgnoreCase(categoria))
                .forEach(System.out::println);
    }

    // Relatório completo
    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO FINANCEIRO ===");
        System.out.println("Receitas:");
        receitas.forEach(System.out::println);
        System.out.println("Despesas:");
        despesas.forEach(System.out::println);
        System.out.println("Saldo atual: " + calcularSaldo());
    }
}

// Programa principal
public class Main {
    public static void main(String[] args) {
        FinanceManager fm = new FinanceManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Adicionar Receita");
            System.out.println("2. Adicionar Despesa");
            System.out.println("3. Atualizar Receita");
            System.out.println("4. Atualizar Despesa");
            System.out.println("5. Excluir Receita");
            System.out.println("6. Excluir Despesa");
            System.out.println("7. Ver Saldo Atual");
            System.out.println("8. Ver Receitas por Categoria");
            System.out.println("9. Ver Despesas por Categoria");
            System.out.println("10. Gerar Relatório");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Valor: ");
                    double vr = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Data (AAAA-MM-DD): ");
                    LocalDate dr = LocalDate.parse(sc.nextLine());
                    System.out.print("Categoria: ");
                    String cr = sc.nextLine();
                    fm.adicionarReceita(new Receita(vr, dr, cr));
                    break;
                case 2:
                    System.out.print("Valor: ");
                    double vd = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Data (AAAA-MM-DD): ");
                    LocalDate dd = LocalDate.parse(sc.nextLine());
                    System.out.print("Categoria: ");
                    String cd = sc.nextLine();
                    fm.adicionarDespesa(new Despesa(vd, dd, cd));
                    break;
                case 7:
                    System.out.println("Saldo atual: " + fm.calcularSaldo());
                    break;
                case 8:
                    System.out.print("Categoria: ");
                    fm.visualizarReceitasPorCategoria(sc.nextLine());
                    break;
                case 9:
                    System.out.print("Categoria: ");
                    fm.visualizarDespesasPorCategoria(sc.nextLine());
                    break;
                case 10:
                    fm.gerarRelatorio();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
