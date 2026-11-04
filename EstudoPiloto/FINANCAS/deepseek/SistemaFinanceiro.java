import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class SistemaFinanceiro {
    private static List<Transacao> receitas = new ArrayList<>();
    private static List<Transacao> despesas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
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
                    atualizarReceita();
                    break;
                case 4:
                    atualizarDespesa();
                    break;
                case 5:
                    removerReceita();
                    break;
                case 6:
                    removerDespesa();
                    break;
                case 7:
                    verSaldo();
                    break;
                case 8:
                    despesasPorCategoria();
                    break;
                case 9:
                    receitasPorCategoria();
                    break;
                case 10:
                    gerarRelatorio();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
            System.out.println();
        } while (opcao != 0);
        
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("=== SISTEMA FINANCEIRO ===");
        System.out.println("1 - Registrar Receita");
        System.out.println("2 - Registrar Despesa");
        System.out.println("3 - Atualizar Receita");
        System.out.println("4 - Atualizar Despesa");
        System.out.println("5 - Remover Receita");
        System.out.println("6 - Remover Despesa");
        System.out.println("7 - Ver Saldo");
        System.out.println("8 - Despesas por Categoria");
        System.out.println("9 - Receitas por Categoria");
        System.out.println("10 - Relatório");
        System.out.println("0 - Sair");
    }

    private static void registrarReceita() {
        System.out.println("\n--- Registrar Receita ---");
        Transacao receita = lerDadosTransacao();
        receitas.add(receita);
        System.out.println("Receita registrada com sucesso!");
    }

    private static void registrarDespesa() {
        System.out.println("\n--- Registrar Despesa ---");
        Transacao despesa = lerDadosTransacao();
        despesas.add(despesa);
        System.out.println("Despesa registrada com sucesso!");
    }

    private static Transacao lerDadosTransacao() {
        double valor = lerDouble("Valor: ");
        LocalDate data = lerData("Data (dd/MM/yyyy): ");
        String categoria = lerString("Categoria: ");
        
        return new Transacao(valor, data, categoria);
    }

    private static void atualizarReceita() {
        System.out.println("\n--- Atualizar Receita ---");
        if (receitas.isEmpty()) {
            System.out.println("Não há receitas cadastradas.");
            return;
        }
        
        listarReceitas();
        int indice = lerInteiro("Digite o número da receita a atualizar: ") - 1;
        
        if (indice >= 0 && indice < receitas.size()) {
            Transacao receita = receitas.get(indice);
            System.out.println("Deixe em branco para manter o valor atual.");
            
            double novoValor = lerDoubleOptional("Novo valor (atual: " + receita.getValor() + "): ");
            if (novoValor > 0) {
                receita.setValor(novoValor);
            }
            
            LocalDate novaData = lerDataOptional("Nova data (atual: " + receita.getDataFormatada() + "): ");
            if (novaData != null) {
                receita.setData(novaData);
            }
            
            String novaCategoria = lerStringOptional("Nova categoria (atual: " + receita.getCategoria() + "): ");
            if (!novaCategoria.isEmpty()) {
                receita.setCategoria(novaCategoria);
            }
            
            System.out.println("Receita atualizada com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void atualizarDespesa() {
        System.out.println("\n--- Atualizar Despesa ---");
        if (despesas.isEmpty()) {
            System.out.println("Não há despesas cadastradas.");
            return;
        }
        
        listarDespesas();
        int indice = lerInteiro("Digite o número da despesa a atualizar: ") - 1;
        
        if (indice >= 0 && indice < despesas.size()) {
            Transacao despesa = despesas.get(indice);
            System.out.println("Deixe em branco para manter o valor atual.");
            
            double novoValor = lerDoubleOptional("Novo valor (atual: " + despesa.getValor() + "): ");
            if (novoValor > 0) {
                despesa.setValor(novoValor);
            }
            
            LocalDate novaData = lerDataOptional("Nova data (atual: " + despesa.getDataFormatada() + "): ");
            if (novaData != null) {
                despesa.setData(novaData);
            }
            
            String novaCategoria = lerStringOptional("Nova categoria (atual: " + despesa.getCategoria() + "): ");
            if (!novaCategoria.isEmpty()) {
                despesa.setCategoria(novaCategoria);
            }
            
            System.out.println("Despesa atualizada com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void removerReceita() {
        System.out.println("\n--- Remover Receita ---");
        if (receitas.isEmpty()) {
            System.out.println("Não há receitas cadastradas.");
            return;
        }
        
        listarReceitas();
        int indice = lerInteiro("Digite o número da receita a remover: ") - 1;
        
        if (indice >= 0 && indice < receitas.size()) {
            receitas.remove(indice);
            System.out.println("Receita removida com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void removerDespesa() {
        System.out.println("\n--- Remover Despesa ---");
        if (despesas.isEmpty()) {
            System.out.println("Não há despesas cadastradas.");
            return;
        }
        
        listarDespesas();
        int indice = lerInteiro("Digite o número da despesa a remover: ") - 1;
        
        if (indice >= 0 && indice < despesas.size()) {
            despesas.remove(indice);
            System.out.println("Despesa removida com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    private static void verSaldo() {
        System.out.println("\n--- Saldo Atual ---");
        double totalReceitas = calcularTotal(receitas);
        double totalDespesas = calcularTotal(despesas);
        double saldo = totalReceitas - totalDespesas;
        
        System.out.printf("Total de Receitas: R$ %.2f%n", totalReceitas);
        System.out.printf("Total de Despesas: R$ %.2f%n", totalDespesas);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }

    private static void despesasPorCategoria() {
        System.out.println("\n--- Despesas por Categoria ---");
        if (despesas.isEmpty()) {
            System.out.println("Não há despesas cadastradas.");
            return;
        }
        
        Map<String, Double> categorias = new HashMap<>();
        for (Transacao despesa : despesas) {
            String categoria = despesa.getCategoria();
            categorias.put(categoria, categorias.getOrDefault(categoria, 0.0) + despesa.getValor());
        }
        
        for (Map.Entry<String, Double> entry : categorias.entrySet()) {
            System.out.printf("%s: R$ %.2f%n", entry.getKey(), entry.getValue());
        }
    }

    private static void receitasPorCategoria() {
        System.out.println("\n--- Receitas por Categoria ---");
        if (receitas.isEmpty()) {
            System.out.println("Não há receitas cadastradas.");
            return;
        }
        
        Map<String, Double> categorias = new HashMap<>();
        for (Transacao receita : receitas) {
            String categoria = receita.getCategoria();
            categorias.put(categoria, categorias.getOrDefault(categoria, 0.0) + receita.getValor());
        }
        
        for (Map.Entry<String, Double> entry : categorias.entrySet()) {
            System.out.printf("%s: R$ %.2f%n", entry.getKey(), entry.getValue());
        }
    }

    private static void gerarRelatorio() {
        System.out.println("\n=== RELATÓRIO FINANCEIRO ===");
        
        System.out.println("\n--- RECEITAS ---");
        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada.");
        } else {
            listarReceitas();
            System.out.printf("Total de Receitas: R$ %.2f%n", calcularTotal(receitas));
        }
        
        System.out.println("\n--- DESPESAS ---");
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada.");
        } else {
            listarDespesas();
            System.out.printf("Total de Despesas: R$ %.2f%n", calcularTotal(despesas));
        }
        
        System.out.println("\n--- RESUMO ---");
        verSaldo();
    }

    private static void listarReceitas() {
        for (int i = 0; i < receitas.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, receitas.get(i));
        }
    }

    private static void listarDespesas() {
        for (int i = 0; i < despesas.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, despesas.get(i));
        }
    }

    private static double calcularTotal(List<Transacao> transacoes) {
        return transacoes.stream().mapToDouble(Transacao::getValor).sum();
    }

    // Métodos auxiliares para leitura de dados
    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um valor válido.");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return LocalDate.parse(scanner.nextLine(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private static double lerDoubleOptional(String mensagem) {
        System.out.print(mensagem);
        String entrada = scanner.nextLine();
        if (entrada.isEmpty()) {
            return -1;
        }
        try {
            return Double.parseDouble(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static LocalDate lerDataOptional(String mensagem) {
        System.out.print(mensagem);
        String entrada = scanner.nextLine();
        if (entrada.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(entrada, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static String lerStringOptional(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}

