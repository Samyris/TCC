
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuSistemaEstoque {
    private static SistemaEstoque sistema;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        sistema = new SistemaEstoqueImpl();
        scanner = new Scanner(System.in);
        
        System.out.println("=".repeat(80));
        System.out.println("🏭 SISTEMA DE CONTROLE DE ESTOQUE - MÚLTIPLOS ARMAZÉNS");
        System.out.println("=".repeat(80));
        
        while (true) {
            try {
                exibirMenuPrincipal();
                int opcao = lerInteiro("Escolha uma opção: ");
                
                switch (opcao) {
                    case 1:
                        menuArmazem();
                        break;
                    case 2:
                        menuProduto();
                        break;
                    case 3:
                        menuMovimentacao();
                        break;
                    case 4:
                        menuConsulta();
                        break;
                    case 0:
                        System.out.println("\n👋 Encerrando sistema...");
                        return;
                    default:
                        System.out.println("❌ Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("❌ Erro: " + e.getMessage());
            }
        }
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("MENU PRINCIPAL");
        System.out.println("=".repeat(80));
        System.out.println("1. Gerenciar Armazéns");
        System.out.println("2. Gerenciar Produtos");
        System.out.println("3. Movimentações de Estoque");
        System.out.println("4. Consultas e Relatórios");
        System.out.println("0. Sair");
    }
    
    private static void menuArmazem() {
        while (true) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("GERENCIAR ARMAZÉNS");
            System.out.println("=".repeat(80));
            System.out.println("1. Criar Armazém");
            System.out.println("2. Listar Armazéns");
            System.out.println("3. Atualizar Armazém");
            System.out.println("4. Excluir Armazém");
            System.out.println("0. Voltar");
            
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarArmazem();
                    break;
                case 2:
                    listarArmazens();
                    break;
                case 3:
                    atualizarArmazem();
                    break;
                case 4:
                    excluirArmazem();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
    }
    
    private static void menuProduto() {
        while (true) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("GERENCIAR PRODUTOS");
            System.out.println("=".repeat(80));
            System.out.println("1. Registrar Produto");
            System.out.println("2. Atualizar Produto");
            System.out.println("3. Excluir Produto");
            System.out.println("0. Voltar");
            
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    registrarProduto();
                    break;
                case 2:
                    atualizarProduto();
                    break;
                case 3:
                    excluirProduto();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
    }
    
    private static void menuMovimentacao() {
        while (true) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("MOVIMENTAÇÕES DE ESTOQUE");
            System.out.println("=".repeat(80));
            System.out.println("1. Entrada de Produtos");
            System.out.println("2. Saída de Produtos");
            System.out.println("3. Transferência entre Armazéns");
            System.out.println("0. Voltar");
            
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    entradaProduto();
                    break;
                case 2:
                    saidaProduto();
                    break;
                case 3:
                    transferenciaProduto();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
    }
    
    private static void menuConsulta() {
        while (true) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("CONSULTAS E RELATÓRIOS");
            System.out.println("=".repeat(80));
            System.out.println("1. Visualizar Estoque Completo");
            System.out.println("2. Visualizar Movimentações");
            System.out.println("3. Visualizar Produtos por Armazém");
            System.out.println("0. Voltar");
            
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    sistema.visualizarEstoque();
                    break;
                case 2:
                    sistema.visualizarMovimentacoes();
                    break;
                case 3:
                    visualizarProdutosPorArmazem();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        }
    }
    
    private static void criarArmazem() {
        System.out.println("\n📦 CRIAR NOVO ARMAZÉM");
        String nome = lerString("Nome do armazém: ");
        String localizacao = lerString("Localização: ");
        
        sistema.criarArmazem(nome, localizacao);
    }
    
    private static void listarArmazens() {
        System.out.println("\n📋 LISTA DE ARMAZÉNS");
        List<Armazem> armazens = sistema.listarArmazens();
        
        if (armazens.isEmpty()) {
            System.out.println("Nenhum armazém cadastrado.");
        } else {
            for (Armazem a : armazens) {
                System.out.println(a);
            }
        }
    }
    
    private static void atualizarArmazem() {
        listarArmazens();
        int id = lerInteiro("\nID do armazém para atualizar: ");
        String nome = lerString("Novo nome (deixe em branco para manter): ");
        String localizacao = lerString("Nova localização (deixe em branco para manter): ");
        
        sistema.atualizarArmazem(id, nome.isEmpty() ? null : nome, 
                                  localizacao.isEmpty() ? null : localizacao);
    }
    
    private static void excluirArmazem() {
        listarArmazens();
        int id = lerInteiro("\nID do armazém para excluir: ");
        
        System.out.print("Tem certeza? (S/N): ");
        String confirmacao = scanner.nextLine().toUpperCase();
        
        if (confirmacao.equals("S")) {
            sistema.excluirArmazem(id);
        } else {
            System.out.println("Operação cancelada.");
        }
    }
    
    private static void registrarProduto() {
        listarArmazens();
        int idArmazem = lerInteiro("\nID do armazém: ");
        String nome = lerString("Nome do produto: ");
        String descricao = lerString("Descrição: ");
        double preco = lerDouble("Preço: R$ ");
        int quantidade = lerInteiro("Quantidade inicial: ");
        
        sistema.registrarProduto(nome, descricao, preco, quantidade, idArmazem);
    }
    
    private static void atualizarProduto() {
        listarArmazens();
        int idArmazem = lerInteiro("\nID do armazém: ");
        sistema.visualizarProdutosPorArmazem(idArmazem);
        
        int idProduto = lerInteiro("ID do produto para atualizar: ");
        String nome = lerString("Novo nome (deixe em branco para manter): ");
        String descricao = lerString("Nova descrição (deixe em branco para manter): ");
        double preco = lerDouble("Novo preço (0 para manter): ");
        
        sistema.atualizarProduto(idProduto, nome.isEmpty() ? null : nome,
                                 descricao.isEmpty() ? null : descricao,
                                 preco, idArmazem);
    }
    
    private static void excluirProduto() {
        listarArmazens();
        int idArmazem = lerInteiro("\nID do armazém: ");
        sistema.visualizarProdutosPorArmazem(idArmazem);
        
        int idProduto = lerInteiro("ID do produto para excluir: ");
        
        System.out.print("Tem certeza? (S/N): ");
        String confirmacao = scanner.nextLine().toUpperCase();
        
        if (confirmacao.equals("S")) {
            sistema.excluirProduto(idProduto, idArmazem);
        } else {
            System.out.println("Operação cancelada.");
        }
    }
    
    private static void entradaProduto() {
        listarArmazens();
        int idArmazem = lerInteiro("\nID do armazém: ");
        sistema.visualizarProdutosPorArmazem(idArmazem);
        
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade: ");
        
        sistema.entradaProduto(idProduto, quantidade, idArmazem);
    }
    
    private static void saidaProduto() {
        listarArmazens();
        int idArmazem = lerInteiro("\nID do armazém: ");
        sistema.visualizarProdutosPorArmazem(idArmazem);
        
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade: ");
        
        sistema.saidaProduto(idProduto, quantidade, idArmazem);
    }
    
    private static void transferenciaProduto() {
        listarArmazens();
        int idOrigem = lerInteiro("\nID do armazém de ORIGEM: ");
        sistema.visualizarProdutosPorArmazem(idOrigem);
        
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade: ");
        
        listarArmazens();
        int idDestino = lerInteiro("ID do armazém de DESTINO: ");
        
        sistema.transferirProduto(idProduto, quantidade, idOrigem, idDestino);
    }
    
    private static void visualizarProdutosPorArmazem() {
        listarArmazens();
        int idArmazem = lerInteiro("\nID do armazém: ");
        sistema.visualizarProdutosPorArmazem(idArmazem);
    }
    
    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("❌ Por favor, digite um número válido.");
                scanner.nextLine();
            }
        }
    }
    
    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("❌ Por favor, digite um número válido.");
                scanner.nextLine();
            }
        }
    }
    
    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}