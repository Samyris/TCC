import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class GerenciadorFinanceiro {
    private List<Receita> receitas;
    private List<Despesa> despesas;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;
    
    public GerenciadorFinanceiro() {
        this.receitas = new ArrayList<>();
        this.despesas = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }
    
    // Registrar receita
    public void registrarReceita() {
        System.out.println("\n--- REGISTRAR RECEITA ---");
        double valor = lerValor();
        LocalDate data = lerData();
        String categoria = lerCategoria();
        
        Receita receita = new Receita(valor, data, categoria);
        receitas.add(receita);
        System.out.println("✅ Receita registrada com sucesso! ID: " + receita.getId());
    }
    
    // Registrar despesa
    public void registrarDespesa() {
        System.out.println("\n--- REGISTRAR DESPESA ---");
        double valor = lerValor();
        LocalDate data = lerData();
        String categoria = lerCategoria();
        
        Despesa despesa = new Despesa(valor, data, categoria);
        despesas.add(despesa);
        System.out.println("✅ Despesa registrada com sucesso! ID: " + despesa.getId());
    }
    
    // Atualizar receita
    public void atualizarReceita() {
        System.out.println("\n--- ATUALIZAR RECEITA ---");
        listarReceitas();
        
        System.out.print("Digite o ID da receita que deseja atualizar: ");
        int id = lerInt();
        
        Receita receita = buscarReceitaPorId(id);
        if (receita == null) {
            System.out.println("❌ Receita não encontrada!");
            return;
        }
        
        System.out.println("Receita atual: " + receita);
        System.out.println("\nO que deseja atualizar?");
        System.out.println("1. Valor");
        System.out.println("2. Data");
        System.out.println("3. Categoria");
        System.out.println("4. Todos");
        System.out.print("Opção: ");
        
        int opcao = lerInt();
        
        switch (opcao) {
            case 1:
                receita.setValor(lerValor());
                break;
            case 2:
                receita.setData(lerData());
                break;
            case 3:
                receita.setCategoria(lerCategoria());
                break;
            case 4:
                receita.setValor(lerValor());
                receita.setData(lerData());
                receita.setCategoria(lerCategoria());
                break;
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }
        
        System.out.println("✅ Receita atualizada com sucesso!");
    }
    
    // Atualizar despesa
    public void atualizarDespesa() {
        System.out.println("\n--- ATUALIZAR DESPESA ---");
        listarDespesas();
        
        System.out.print("Digite o ID da despesa que deseja atualizar: ");
        int id = lerInt();
        
        Despesa despesa = buscarDespesaPorId(id);
        if (despesa == null) {
            System.out.println("❌ Despesa não encontrada!");
            return;
        }
        
        System.out.println("Despesa atual: " + despesa);
        System.out.println("\nO que deseja atualizar?");
        System.out.println("1. Valor");
        System.out.println("2. Data");
        System.out.println("3. Categoria");
        System.out.println("4. Todos");
        System.out.print("Opção: ");
        
        int opcao = lerInt();
        
        switch (opcao) {
            case 1:
                despesa.setValor(lerValor());
                break;
            case 2:
                despesa.setData(lerData());
                break;
            case 3:
                despesa.setCategoria(lerCategoria());
                break;
            case 4:
                despesa.setValor(lerValor());
                despesa.setData(lerData());
                despesa.setCategoria(lerCategoria());
                break;
            default:
                System.out.println("❌ Opção inválida!");
                return;
        }
        
        System.out.println("✅ Despesa atualizada com sucesso!");
    }
    
    // Excluir receita
    public void excluirReceita() {
        System.out.println("\n--- EXCLUIR RECEITA ---");
        listarReceitas();
        
        System.out.print("Digite o ID da receita que deseja excluir: ");
        int id = lerInt();
        
        Receita receita = buscarReceitaPorId(id);
        if (receita == null) {
            System.out.println("❌ Receita não encontrada!");
            return;
        }
        
        System.out.print("Tem certeza que deseja excluir? (S/N): ");
        String confirmacao = scanner.nextLine().toUpperCase();
        
        if (confirmacao.equals("S")) {
            receitas.remove(receita);
            System.out.println("✅ Receita excluída com sucesso!");
        } else {
            System.out.println("❌ Exclusão cancelada!");
        }
    }
    
    // Excluir despesa
    public void excluirDespesa() {
        System.out.println("\n--- EXCLUIR DESPESA ---");
        listarDespesas();
        
        System.out.print("Digite o ID da despesa que deseja excluir: ");
        int id = lerInt();
        
        Despesa despesa = buscarDespesaPorId(id);
        if (despesa == null) {
            System.out.println("❌ Despesa não encontrada!");
            return;
        }
        
        System.out.print("Tem certeza que deseja excluir? (S/N): ");
        String confirmacao = scanner.nextLine().toUpperCase();
        
        if (confirmacao.equals("S")) {
            despesas.remove(despesa);
            System.out.println("✅ Despesa excluída com sucesso!");
        } else {
            System.out.println("❌ Exclusão cancelada!");
        }
    }
    
    // Visualizar saldo atual
    public void visualizarSaldo() {
        System.out.println("\n--- SALDO ATUAL ---");
        double totalReceitas = calcularTotalReceitas();
        double totalDespesas = calcularTotalDespesas();
        double saldo = totalReceitas - totalDespesas;
        
        System.out.printf("Total de Receitas: R$ %.2f\n", totalReceitas);
        System.out.printf("Total de Despesas: R$ %.2f\n", totalDespesas);
        System.out.printf("Saldo Atual: R$ %.2f\n", saldo);
        
        if (saldo > 0) {
            System.out.println("💰 Situação: SUPERÁVIT");
        } else if (saldo < 0) {
            System.out.println("⚠️ Situação: DÉFICIT");
        } else {
            System.out.println("📊 Situação: NEUTRO");
        }
    }
    
    // Visualizar despesas por categoria
    public void visualizarDespesasPorCategoria() {
        System.out.println("\n--- DESPESAS POR CATEGORIA ---");
        
        Map<String, Double> despesasPorCategoria = despesas.stream()
                .collect(Collectors.groupingBy(
                        Despesa::getCategoria,
                        Collectors.summingDouble(Despesa::getValor)
                ));
        
        if (despesasPorCategoria.isEmpty()) {
            System.out.println("Nenhuma despesa registrada.");
            return;
        }
        
        despesasPorCategoria.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> 
                    System.out.printf("%s: R$ %.2f\n", entry.getKey(), entry.getValue())
                );
        
        System.out.printf("\nTotal de Despesas: R$ %.2f\n", calcularTotalDespesas());
    }
    
    // Visualizar receitas por categoria
    public void visualizarReceitasPorCategoria() {
        System.out.println("\n--- RECEITAS POR CATEGORIA ---");
        
        Map<String, Double> receitasPorCategoria = receitas.stream()
                .collect(Collectors.groupingBy(
                        Receita::getCategoria,
                        Collectors.summingDouble(Receita::getValor)
                ));
        
        if (receitasPorCategoria.isEmpty()) {
            System.out.println("Nenhuma receita registrada.");
            return;
        }
        
        receitasPorCategoria.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> 
                    System.out.printf("%s: R$ %.2f\n", entry.getKey(), entry.getValue())
                );
        
        System.out.printf("\nTotal de Receitas: R$ %.2f\n", calcularTotalReceitas());
    }
    
    // Gerar relatório financeiro completo
    public void gerarRelatorioFinanceiro() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("RELATÓRIO FINANCEIRO COMPLETO");
        System.out.println("=".repeat(60));
        System.out.println("Data do relatório: " + LocalDate.now().format(dateFormatter));
        System.out.println("-".repeat(60));
        
        System.out.println("\n📈 RECEITAS:");
        if (receitas.isEmpty()) {
            System.out.println("  Nenhuma receita registrada.");
        } else {
            receitas.forEach(r -> System.out.println("  " + r));
        }
        
        System.out.println("\n📉 DESPESAS:");
        if (despesas.isEmpty()) {
            System.out.println("  Nenhuma despesa registrada.");
        } else {
            despesas.forEach(d -> System.out.println("  " + d));
        }
        
        System.out.println("\n" + "-".repeat(60));
        System.out.println("📊 RESUMO FINANCEIRO:");
        System.out.println("-".repeat(60));
        
        double totalReceitas = calcularTotalReceitas();
        double totalDespesas = calcularTotalDespesas();
        double saldo = totalReceitas - totalDespesas;
        
        System.out.printf("Total de Receitas:    R$ %,10.2f\n", totalReceitas);
        System.out.printf("Total de Despesas:    R$ %,10.2f\n", totalDespesas);
        System.out.printf("Saldo:                R$ %,10.2f\n", saldo);
        System.out.println("-".repeat(60));
        
        // Estatísticas adicionais
        System.out.println("\n📊 ESTATÍSTICAS ADICIONAIS:");
        System.out.printf("Média de Receitas:    R$ %,10.2f\n", 
                receitas.isEmpty() ? 0 : totalReceitas / receitas.size());
        System.out.printf("Média de Despesas:    R$ %,10.2f\n", 
                despesas.isEmpty() ? 0 : totalDespesas / despesas.size());
        System.out.printf("Maior Receita:        R$ %,10.2f\n", 
                receitas.isEmpty() ? 0 : receitas.stream().mapToDouble(Receita::getValor).max().getAsDouble());
        System.out.printf("Maior Despesa:        R$ %,10.2f\n", 
                despesas.isEmpty() ? 0 : despesas.stream().mapToDouble(Despesa::getValor).max().getAsDouble());
        
        System.out.println("\n" + "=".repeat(60));
    }
    
    // Métodos auxiliares
    private double lerValor() {
        while (true) {
            try {
                System.out.print("Valor (R$): ");
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor <= 0) {
                    System.out.println("❌ O valor deve ser positivo!");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("❌ Valor inválido! Digite um número válido.");
            }
        }
    }
    
    private LocalDate lerData() {
        while (true) {
            try {
                System.out.print("Data (dd/MM/yyyy): ");
                String dataStr = scanner.nextLine();
                return LocalDate.parse(dataStr, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Data inválida! Use o formato dd/MM/yyyy");
            }
        }
    }
    
    private String lerCategoria() {
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine().trim();
        if (categoria.isEmpty()) {
            return "Outros";
        }
        return categoria;
    }
    
    private int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("❌ Número inválido! Digite novamente: ");
            }
        }
    }
    
    private void listarReceitas() {
        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada.");
        } else {
            System.out.println("\nReceitas cadastradas:");
            receitas.forEach(System.out::println);
        }
    }
    
    private void listarDespesas() {
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada.");
        } else {
            System.out.println("\nDespesas cadastradas:");
            despesas.forEach(System.out::println);
        }
    }
    
    private Receita buscarReceitaPorId(int id) {
        return receitas.stream().filter(r -> r.getId() == id).findFirst().orElse(null);
    }
    
    private Despesa buscarDespesaPorId(int id) {
        return despesas.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }
    
    private double calcularTotalReceitas() {
        return receitas.stream().mapToDouble(Receita::getValor).sum();
    }
    
    private double calcularTotalDespesas() {
        return despesas.stream().mapToDouble(Despesa::getValor).sum();
    }
}