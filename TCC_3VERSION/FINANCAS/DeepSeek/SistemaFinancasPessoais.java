// Classe principal para executar o sistema
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class SistemaFinancasPessoais {
    private static Scanner scanner = new Scanner(System.in);
    private static GerenciadorFinancas gerenciador = new GerenciadorFinancas();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    registrarReceita();
                    break;
                case 2:
                    registrarDespesa();
                    break;
                case 3:
                    atualizarTransacao();
                    break;
                case 4:
                    excluirTransacao();
                    break;
                case 5:
                    visualizarSaldo();
                    break;
                case 6:
                    visualizarDespesasPorCategoria();
                    break;
                case 7:
                    visualizarReceitasPorCategoria();
                    break;
                case 8:
                    gerarRelatorioFinanceiro();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE FINANÇAS PESSOAIS ===");
        System.out.println("1. Registrar Receita");
        System.out.println("2. Registrar Despesa");
        System.out.println("3. Atualizar Transação");
        System.out.println("4. Excluir Transação");
        System.out.println("5. Visualizar Saldo");
        System.out.println("6. Visualizar Despesas por Categoria");
        System.out.println("7. Visualizar Receitas por Categoria");
        System.out.println("8. Gerar Relatório Financeiro");
        System.out.println("0. Sair");
    }

    private static void registrarReceita() {
        System.out.println("\n--- Registrar Receita ---");
        double valor = lerDouble("Valor: R$ ");
        LocalDate data = lerData("Data (dd/MM/yyyy): ");
        String categoria = lerString("Categoria: ");
        
        Receita receita = new Receita(valor, data, categoria);
        gerenciador.adicionarReceita(receita);
        System.out.println("Receita registrada com sucesso!");
    }

    private static void registrarDespesa() {
        System.out.println("\n--- Registrar Despesa ---");
        double valor = lerDouble("Valor: R$ ");
        LocalDate data = lerData("Data (dd/MM/yyyy): ");
        String categoria = lerString("Categoria: ");
        
        Despesa despesa = new Despesa(valor, data, categoria);
        gerenciador.adicionarDespesa(despesa);
        System.out.println("Despesa registrada com sucesso!");
    }

    private static void atualizarTransacao() {
        System.out.println("\n--- Atualizar Transação ---");
        System.out.println("1. Atualizar Receita");
        System.out.println("2. Atualizar Despesa");
        int tipo = lerInteiro("Escolha: ");
        
        if (tipo == 1) {
            atualizarReceita();
        } else if (tipo == 2) {
            atualizarDespesa();
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void atualizarReceita() {
        List<Receita> receitas = gerenciador.getReceitas();
        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada!");
            return;
        }
        
        exibirReceitas();
        int indice = lerInteiro("Número da receita a atualizar: ") - 1;
        
        if (indice >= 0 && indice < receitas.size()) {
            Receita receita = receitas.get(indice);
            System.out.println("Deixe em branco para manter o valor atual.");
            
            String novoValor = lerString("Novo valor (R$ " + receita.getValor() + "): ");
            if (!novoValor.isEmpty()) {
                receita.setValor(Double.parseDouble(novoValor));
            }
            
            String novaData = lerString("Nova data (" + receita.getData().format(formatter) + "): ");
            if (!novaData.isEmpty()) {
                receita.setData(LocalDate.parse(novaData, formatter));
            }
            
            String novaCategoria = lerString("Nova categoria (" + receita.getCategoria() + "): ");
            if (!novaCategoria.isEmpty()) {
                receita.setCategoria(novaCategoria);
            }
            
            System.out.println("Receita atualizada com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void atualizarDespesa() {
        List<Despesa> despesas = gerenciador.getDespesas();
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada!");
            return;
        }
        
        exibirDespesas();
        int indice = lerInteiro("Número da despesa a atualizar: ") - 1;
        
        if (indice >= 0 && indice < despesas.size()) {
            Despesa despesa = despesas.get(indice);
            System.out.println("Deixe em branco para manter o valor atual.");
            
            String novoValor = lerString("Novo valor (R$ " + despesa.getValor() + "): ");
            if (!novoValor.isEmpty()) {
                despesa.setValor(Double.parseDouble(novoValor));
            }
            
            String novaData = lerString("Nova data (" + despesa.getData().format(formatter) + "): ");
            if (!novaData.isEmpty()) {
                despesa.setData(LocalDate.parse(novaData, formatter));
            }
            
            String novaCategoria = lerString("Nova categoria (" + despesa.getCategoria() + "): ");
            if (!novaCategoria.isEmpty()) {
                despesa.setCategoria(novaCategoria);
            }
            
            System.out.println("Despesa atualizada com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void excluirTransacao() {
        System.out.println("\n--- Excluir Transação ---");
        System.out.println("1. Excluir Receita");
        System.out.println("2. Excluir Despesa");
        int tipo = lerInteiro("Escolha: ");
        
        if (tipo == 1) {
            excluirReceita();
        } else if (tipo == 2) {
            excluirDespesa();
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void excluirReceita() {
        List<Receita> receitas = gerenciador.getReceitas();
        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada!");
            return;
        }
        
        exibirReceitas();
        int indice = lerInteiro("Número da receita a excluir: ") - 1;
        
        if (indice >= 0 && indice < receitas.size()) {
            gerenciador.removerReceita(indice);
            System.out.println("Receita excluída com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void excluirDespesa() {
        List<Despesa> despesas = gerenciador.getDespesas();
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada!");
            return;
        }
        
        exibirDespesas();
        int indice = lerInteiro("Número da despesa a excluir: ") - 1;
        
        if (indice >= 0 && indice < despesas.size()) {
            gerenciador.removerDespesa(indice);
            System.out.println("Despesa excluída com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void visualizarSaldo() {
        double saldo = gerenciador.calcularSaldo();
        System.out.printf("\n--- SALDO ATUAL ---\n");
        System.out.printf("Saldo: R$ %.2f\n", saldo);
        
        if (saldo > 0) {
            System.out.println("Situação: Positiva! 🟢");
        } else if (saldo < 0) {
            System.out.println("Situação: Negativa! 🔴");
        } else {
            System.out.println("Situação: Neutra 🟡");
        }
    }

    private static void visualizarDespesasPorCategoria() {
        Map<String, Double> despesasPorCategoria = gerenciador.getDespesasPorCategoria();
        
        if (despesasPorCategoria.isEmpty()) {
            System.out.println("\nNenhuma despesa cadastrada!");
            return;
        }
        
        System.out.println("\n--- DESPESAS POR CATEGORIA ---");
        despesasPorCategoria.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .forEach(entry -> {
                System.out.printf("%-20s: R$ %.2f\n", entry.getKey(), entry.getValue());
            });
        
        double totalDespesas = despesasPorCategoria.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.printf("\nTotal de Despesas: R$ %.2f\n", totalDespesas);
    }

    private static void visualizarReceitasPorCategoria() {
        Map<String, Double> receitasPorCategoria = gerenciador.getReceitasPorCategoria();
        
        if (receitasPorCategoria.isEmpty()) {
            System.out.println("\nNenhuma receita cadastrada!");
            return;
        }
        
        System.out.println("\n--- RECEITAS POR CATEGORIA ---");
        receitasPorCategoria.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .forEach(entry -> {
                System.out.printf("%-20s: R$ %.2f\n", entry.getKey(), entry.getValue());
            });
        
        double totalReceitas = receitasPorCategoria.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.printf("\nTotal de Receitas: R$ %.2f\n", totalReceitas);
    }

    private static void gerarRelatorioFinanceiro() {
        System.out.println("\n=== RELATÓRIO FINANCEIRO COMPLETO ===");
        System.out.println("Data de geração: " + LocalDate.now().format(formatter));
        System.out.println("=".repeat(40));
        
        System.out.println("\n--- RECEITAS ---");
        List<Receita> receitas = gerenciador.getReceitas();
        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada.");
        } else {
            double totalReceitas = 0;
            for (int i = 0; i < receitas.size(); i++) {
                Receita r = receitas.get(i);
                System.out.printf("%d. %s - R$ %.2f - Categoria: %s\n", 
                    i + 1, r.getData().format(formatter), r.getValor(), r.getCategoria());
                totalReceitas += r.getValor();
            }
            System.out.printf("\nTOTAL DE RECEITAS: R$ %.2f\n", totalReceitas);
        }
        
        System.out.println("\n--- DESPESAS ---");
        List<Despesa> despesas = gerenciador.getDespesas();
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada.");
        } else {
            double totalDespesas = 0;
            for (int i = 0; i < despesas.size(); i++) {
                Despesa d = despesas.get(i);
                System.out.printf("%d. %s - R$ %.2f - Categoria: %s\n", 
                    i + 1, d.getData().format(formatter), d.getValor(), d.getCategoria());
                totalDespesas += d.getValor();
            }
            System.out.printf("\nTOTAL DE DESPESAS: R$ %.2f\n", totalDespesas);
        }
        
        System.out.println("\n--- RESUMO ---");
        double saldo = gerenciador.calcularSaldo();
        System.out.printf("Total Receitas: R$ %.2f\n", gerenciador.getTotalReceitas());
        System.out.printf("Total Despesas: R$ %.2f\n", gerenciador.getTotalDespesas());
        System.out.printf("Saldo Final: R$ %.2f\n", saldo);
        
        System.out.println("\n--- ANÁLISE ---");
        double percentualGastos = (gerenciador.getTotalDespesas() / gerenciador.getTotalReceitas()) * 100;
        if (gerenciador.getTotalReceitas() > 0) {
            System.out.printf("Percentual de gastos em relação à receita: %.1f%%\n", percentualGastos);
            
            if (percentualGastos <= 50) {
                System.out.println("✓ Situação financeira excelente! Você está gastando menos da metade do que ganha.");
            } else if (percentualGastos <= 70) {
                System.out.println("✓ Situação financeira boa. Continue controlando seus gastos.");
            } else if (percentualGastos <= 90) {
                System.out.println("⚠️ Atenção! Seus gastos estão altos em relação à sua renda.");
            } else {
                System.out.println("🔴 ALERTA! Você está gastando quase tudo ou mais do que ganha. Reveja seus gastos!");
            }
        }
        
        System.out.println("\n" + "=".repeat(40));
    }

    private static void exibirReceitas() {
        System.out.println("\n--- RECEITAS CADASTRADAS ---");
        List<Receita> receitas = gerenciador.getReceitas();
        for (int i = 0; i < receitas.size(); i++) {
            Receita r = receitas.get(i);
            System.out.printf("%d. Data: %s | Valor: R$ %.2f | Categoria: %s\n", 
                i + 1, r.getData().format(formatter), r.getValor(), r.getCategoria());
        }
    }

    private static void exibirDespesas() {
        System.out.println("\n--- DESPESAS CADASTRADAS ---");
        List<Despesa> despesas = gerenciador.getDespesas();
        for (int i = 0; i < despesas.size(); i++) {
            Despesa d = despesas.get(i);
            System.out.printf("%d. Data: %s | Valor: R$ %.2f | Categoria: %s\n", 
                i + 1, d.getData().format(formatter), d.getValor(), d.getCategoria());
        }
    }

    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido! Digite um número: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! Digite um número inteiro: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static LocalDate lerData(String mensagem) {
        System.out.print(mensagem);
        while (true) {
            try {
                return LocalDate.parse(scanner.nextLine(), formatter);
            } catch (Exception e) {
                System.out.print("Data inválida! Use o formato dd/MM/yyyy: ");
            }
        }
    }
}

// Classe abstrata Transacao
abstract class Transacao {
    protected double valor;
    protected LocalDate data;
    protected String categoria;
    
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
}

// Classe Receita
class Receita extends Transacao {
    public Receita(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Classe Despesa
class Despesa extends Transacao {
    public Despesa(double valor, LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
}

// Classe GerenciadorFinancas
class GerenciadorFinancas {
    private List<Receita> receitas;
    private List<Despesa> despesas;
    
    public GerenciadorFinancas() {
        this.receitas = new ArrayList<>();
        this.despesas = new ArrayList<>();
    }
    
    public void adicionarReceita(Receita receita) {
        receitas.add(receita);
    }
    
    public void adicionarDespesa(Despesa despesa) {
        despesas.add(despesa);
    }
    
    public void removerReceita(int indice) {
        receitas.remove(indice);
    }
    
    public void removerDespesa(int indice) {
        despesas.remove(indice);
    }
    
    public List<Receita> getReceitas() {
        return new ArrayList<>(receitas);
    }
    
    public List<Despesa> getDespesas() {
        return new ArrayList<>(despesas);
    }
    
    public double calcularSaldo() {
        double totalReceitas = receitas.stream().mapToDouble(Receita::getValor).sum();
        double totalDespesas = despesas.stream().mapToDouble(Despesa::getValor).sum();
        return totalReceitas - totalDespesas;
    }
    
    public double getTotalReceitas() {
        return receitas.stream().mapToDouble(Receita::getValor).sum();
    }
    
    public double getTotalDespesas() {
        return despesas.stream().mapToDouble(Despesa::getValor).sum();
    }
    
    public Map<String, Double> getDespesasPorCategoria() {
        return despesas.stream()
            .collect(Collectors.groupingBy(
                Despesa::getCategoria,
                Collectors.summingDouble(Despesa::getValor)
            ));
    }
    
    public Map<String, Double> getReceitasPorCategoria() {
        return receitas.stream()
            .collect(Collectors.groupingBy(
                Receita::getCategoria,
                Collectors.summingDouble(Receita::getValor)
            ));
    }
}