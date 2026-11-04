import java.time.LocalDate;
import java.util.*;

class Transacao {
    protected double valor;
    protected LocalDate data;
    protected String categoria;
    protected String id;

    public Transacao(double valor, LocalDate data, String categoria) {
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        this.id = UUID.randomUUID().toString();
    }

    public String getId() { return id; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public String getCategoria() { return categoria; }

    public void setValor(double valor) { this.valor = valor; }
    public void setData(LocalDate data) { this.data = data; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}

class Receita extends Transacao {
    public Receita(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

class Despesa extends Transacao {
    public Despesa(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

class FinancasService {
    private List<Receita> receitas = new ArrayList<>();
    private List<Despesa> despesas = new ArrayList<>();

    // CRUD Receita
    public void adicionarReceita(Receita r) {
        receitas.add(r);
    }

    public void atualizarReceita(String id, double valor, LocalDate data, String categoria) {
        for (Receita r : receitas) {
            if (r.getId().equals(id)) {
                r.setValor(valor);
                r.setData(data);
                r.setCategoria(categoria);
            }
        }
    }

    public void removerReceita(String id) {
        receitas.removeIf(r -> r.getId().equals(id));
    }

    // CRUD Despesa
    public void adicionarDespesa(Despesa d) {
        despesas.add(d);
    }

    public void atualizarDespesa(String id, double valor, LocalDate data, String categoria) {
        for (Despesa d : despesas) {
            if (d.getId().equals(id)) {
                d.setValor(valor);
                d.setData(data);
                d.setCategoria(categoria);
            }
        }
    }

    public void removerDespesa(String id) {
        despesas.removeIf(d -> d.getId().equals(id));
    }

    // Saldo
    public double getSaldo() {
        double totalReceitas = receitas.stream().mapToDouble(Receita::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Despesa::getValor).sum();
        return totalReceitas - totalDespesas;
    }

    // Agrupamento por categoria
    public Map<String, Double> despesasPorCategoria() {
        Map<String, Double> mapa = new HashMap<>();
        for (Despesa d : despesas) {
            mapa.put(d.getCategoria(), mapa.getOrDefault(d.getCategoria(), 0.0) + d.getValor());
        }
        return mapa;
    }

    public Map<String, Double> receitasPorCategoria() {
        Map<String, Double> mapa = new HashMap<>();
        for (Receita r : receitas) {
            mapa.put(r.getCategoria(), mapa.getOrDefault(r.getCategoria(), 0.0) + r.getValor());
        }
        return mapa;
    }

    // Relatório
    public void gerarRelatorio() {
        System.out.println("===== RELATÓRIO FINANCEIRO =====");

        System.out.println("\nReceitas:");
        for (Receita r : receitas) {
            System.out.println(r.getId() + " | " + r.getValor() + " | " + r.getCategoria() + " | " + r.getData());
        }

        System.out.println("\nDespesas:");
        for (Despesa d : despesas) {
            System.out.println(d.getId() + " | " + d.getValor() + " | " + d.getCategoria() + " | " + d.getData());
        }

        System.out.println("\nSaldo atual: " + getSaldo());

        System.out.println("\nDespesas por categoria:");
        despesasPorCategoria().forEach((cat, val) -> System.out.println(cat + ": " + val));

        System.out.println("\nReceitas por categoria:");
        receitasPorCategoria().forEach((cat, val) -> System.out.println(cat + ": " + val));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FinancasService service = new FinancasService();

        while (true) {
            System.out.println("\n1 - Adicionar Receita");
            System.out.println("2 - Adicionar Despesa");
            System.out.println("3 - Ver Saldo");
            System.out.println("4 - Relatório");
            System.out.println("5 - Remover Receita");
            System.out.println("6 - Remover Despesa");
            System.out.println("0 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Valor: ");
                    double vr = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Categoria: ");
                    String cr = scanner.nextLine();
                    service.adicionarReceita(new Receita(vr, LocalDate.now(), cr));
                    break;

                case 2:
                    System.out.print("Valor: ");
                    double vd = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Categoria: ");
                    String cd = scanner.nextLine();
                    service.adicionarDespesa(new Despesa(vd, LocalDate.now(), cd));
                    break;

                case 3:
                    System.out.println("Saldo atual: " + service.getSaldo());
                    break;

                case 4:
                    service.gerarRelatorio();
                    break;

                case 5:
                    System.out.print("ID da receita: ");
                    String idr = scanner.nextLine();
                    service.removerReceita(idr);
                    break;

                case 6:
                    System.out.print("ID da despesa: ");
                    String idd = scanner.nextLine();
                    service.removerDespesa(idd);
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
