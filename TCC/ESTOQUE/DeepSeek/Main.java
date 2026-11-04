import java.util.Scanner;

public class Main {
    private static SistemaEstoque sistema;
    private static Scanner scanner;
    private static final String ARQUIVO_DADOS = "estoque.dat";
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        // Tentar carregar dados salvos
        try {
            sistema = SistemaEstoque.carregarDados(ARQUIVO_DADOS);
            System.out.println("Dados carregados com sucesso!");
        } catch (Exception e) {
            sistema = new SistemaEstoque();
            System.out.println("Novo sistema de estoque inicializado!");
        }
        
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    menuArmazens();
                    break;
                case 2:
                    menuProdutos();
                    break;
                case 3:
                    menuMovimentacoes();
                    break;
                case 4:
                    exibirRelatorios();
                    break;
                case 0:
                    salvarESair();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE CONTROLE DE ESTOQUE ===");
        System.out.println("1. Gerenciar Armazéns");
        System.out.println("2. Gerenciar Produtos");
        System.out.println("3. Movimentações");
        System.out.println("4. Relatórios");
        System.out.println("0. Sair");
    }
    
    private static void menuArmazens() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR ARMAZÉNS ===");
            System.out.println("1. Criar Armazém");
            System.out.println("2. Visualizar Armazéns");
            System.out.println("3. Atualizar Armazém");
            System.out.println("4. Excluir Armazém");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarArmazem();
                    break;
                case 2:
                    sistema.listarArmazens();
                    break;
                case 3:
                    atualizarArmazem();
                    break;
                case 4:
                    excluirArmazem();
                    break;
            }
        } while (opcao != 0);
    }
    
    private static void menuProdutos() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR PRODUTOS ===");
            System.out.println("1. Registrar Produto");
            System.out.println("2. Visualizar Produtos");
            System.out.println("3. Atualizar Produto");
            System.out.println("4. Excluir Produto");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    registrarProduto();
                    break;
                case 2:
                    sistema.listarProdutos();
                    break;
                case 3:
                    atualizarProduto();
                    break;
                case 4:
                    excluirProduto();
                    break;
            }
        } while (opcao != 0);
    }
    
    private static void menuMovimentacoes() {
        int opcao;
        do {
            System.out.println("\n=== MOVIMENTAÇÕES ===");
            System.out.println("1. Entrada de Produtos");
            System.out.println("2. Saída de Produtos");
            System.out.println("3. Transferência de Produtos");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha uma opção: ");
            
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
            }
        } while (opcao != 0);
    }
    
    private static void exibirRelatorios() {
        System.out.println("\n=== RELATÓRIOS ===");
        sistema.listarArmazens();
        
        int id = lerInteiro("\nDigite o ID do armazém para ver detalhes (0 para cancelar): ");
        if (id != 0) {
            Armazem armazem = sistema.buscarArmazem(id);
            if (armazem != null) {
                armazem.exibirProdutos();
                armazem.exibirHistorico();
            } else {
                System.out.println("Armazém não encontrado!");
            }
        }
    }
    
    private static void criarArmazem() {
        System.out.println("\n--- Criar Novo Armazém ---");
        String nome = lerString("Nome do armazém: ");
        String localizacao = lerString("Localização: ");
        sistema.criarArmazem(nome, localizacao);
    }
    
    private static void atualizarArmazem() {
        System.out.println("\n--- Atualizar Armazém ---");
        sistema.listarArmazens();
        int id = lerInteiro("ID do armazém para atualizar: ");
        String novoNome = lerString("Novo nome: ");
        String novaLocalizacao = lerString("Nova localização: ");
        sistema.atualizarArmazem(id, novoNome, novaLocalizacao);
    }
    
    private static void excluirArmazem() {
        System.out.println("\n--- Excluir Armazém ---");
        sistema.listarArmazens();
        int id = lerInteiro("ID do armazém para excluir: ");
        sistema.excluirArmazem(id);
    }
    
    private static void registrarProduto() {
        System.out.println("\n--- Registrar Produto ---");
        String nome = lerString("Nome do produto: ");
        String descricao = lerString("Descrição: ");
        double preco = lerDouble("Preço: ");
        int quantidade = lerInteiro("Quantidade inicial: ");
        sistema.registrarProduto(nome, descricao, preco, quantidade);
    }
    
    private static void atualizarProduto() {
        System.out.println("\n--- Atualizar Produto ---");
        sistema.listarProdutos();
        int id = lerInteiro("ID do produto para atualizar: ");
        String novoNome = lerString("Novo nome: ");
        String novaDescricao = lerString("Nova descrição: ");
        double novoPreco = lerDouble("Novo preço: ");
        sistema.atualizarProduto(id, novoNome, novaDescricao, novoPreco);
    }
    
    private static void excluirProduto() {
        System.out.println("\n--- Excluir Produto ---");
        sistema.listarProdutos();
        int id = lerInteiro("ID do produto para excluir: ");
        sistema.excluirProduto(id);
    }
    
    private static void entradaProduto() {
        System.out.println("\n--- Entrada de Produtos ---");
        sistema.listarArmazens();
        int idArmazem = lerInteiro("ID do armazém: ");
        sistema.listarProdutos();
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade: ");
        sistema.entradaProduto(idArmazem, idProduto, quantidade);
    }
    
    private static void saidaProduto() {
        System.out.println("\n--- Saída de Produtos ---");
        sistema.listarArmazens();
        int idArmazem = lerInteiro("ID do armazém: ");
        sistema.listarProdutos();
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade: ");
        sistema.saidaProduto(idArmazem, idProduto, quantidade);
    }
    
    private static void transferenciaProduto() {
        System.out.println("\n--- Transferência de Produtos ---");
        sistema.listarArmazens();
        int idOrigem = lerInteiro("ID do armazém de origem: ");
        int idDestino = lerInteiro("ID do armazém de destino: ");
        sistema.listarProdutos();
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade: ");
        sistema.transferirProduto(idOrigem, idDestino, idProduto, quantidade);
    }
    
    private static void salvarESair() {
        try {
            sistema.salvarDados(ARQUIVO_DADOS);
            System.out.println("Dados salvos. Saindo...");
        } catch (Exception e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    // Métodos auxiliares para entrada de dados
    private static String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
    
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
    
    private static double lerDouble(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}