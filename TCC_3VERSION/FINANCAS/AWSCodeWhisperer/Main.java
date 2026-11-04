import java.time.LocalDate;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static FinancasService service = new FinancasService();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== FINANÇAS PESSOAIS =====");
            System.out.println("1. Registrar Receita");
            System.out.println("2. Registrar Despesa");
            System.out.println("3. Atualizar Transação");
            System.out.println("4. Excluir Transação");
            System.out.println("5. Ver Saldo Atual");
            System.out.println("6. Despesas por Categoria");
            System.out.println("7. Receitas por Categoria");
            System.out.println("8. Gerar Relatório");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> registrar("RECEITA");
                case 2 -> registrar("DESPESA");
                case 3 -> atualizar();
                case 4 -> excluir();
                case 5 -> System.out.printf("Saldo atual: R$ %.2f%n", service.calcularSaldo());
                case 6 -> exibirPorCategoria("DESPESA");
                case 7 -> exibirPorCategoria("RECEITA");
                case 8 -> service.gerarRelatorio();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    static void registrar(String tipo) {
        System.out.print("Descrição: ");
        String desc = sc.nextLine();
        System.out.print("Valor: ");
        double valor = sc.nextDouble();
        System.out.print("Data (AAAA-MM-DD): ");
        LocalDate data = LocalDate.parse(sc.next());
        Categoria cat = selecionarCategoria();
        Transacao t = service.adicionar(valor, data, cat, tipo, desc);
        System.out.println(tipo + " registrada: " + t);
    }

    static void atualizar() {
        System.out.print("ID da transação: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nova descrição: ");
        String desc = sc.nextLine();
        System.out.print("Novo valor: ");
        double valor = sc.nextDouble();
        System.out.print("Nova data (AAAA-MM-DD): ");
        LocalDate data = LocalDate.parse(sc.next());
        Categoria cat = selecionarCategoria();
        System.out.println(service.atualizar(id, valor, data, cat, desc) ? "Atualizado!" : "ID não encontrado.");
    }

    static void excluir() {
        System.out.print("ID da transação: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.println(service.excluir(id) ? "Excluído!" : "ID não encontrado.");
    }

    static void exibirPorCategoria(String tipo) {
        service.agruparPorCategoria(tipo).forEach((cat, lista) -> {
            double total = lista.stream().mapToDouble(Transacao::getValor).sum();
            System.out.printf("%n[%s] Total: R$ %.2f%n", cat, total);
            lista.forEach(System.out::println);
        });
    }

    static Categoria selecionarCategoria() {
        Categoria[] cats = Categoria.values();
        System.out.println("Categorias:");
        for (int i = 0; i < cats.length; i++)
            System.out.printf("%d. %s%n", i + 1, cats[i]);
        System.out.print("Escolha: ");
        int idx = sc.nextInt(); sc.nextLine();
        return cats[idx - 1];
    }
}
