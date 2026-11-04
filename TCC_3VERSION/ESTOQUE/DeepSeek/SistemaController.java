import java.util.Scanner;

public class SistemaController {
    private ArmazemService armazemService;
    private EstoqueService estoqueService;
    private Scanner scanner;
    
    public SistemaController() {
        this.armazemService = new ArmazemService();
        this.estoqueService = new EstoqueService(armazemService);
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar() {
        while (true) {
            exibirMenuPrincipal();
            int opcao = lerInteiro("Escolha uma opção: ");
            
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
                    System.out.println("Saindo do sistema...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void exibirMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE CONTROLE DE ESTOQUE ===");
        System.out.println("1. Gerenciar Armazéns");
        System.out.println("2. Gerenciar Produtos");
        System.out.println("3. Movimentações de Estoque");
        System.out.println("4. Sair");
    }
    
    private void menuArmazens() {
        while (true) {
            System.out.println("\n--- GERENCIAR ARMAZÉNS ---");
            System.out.println("1. Criar Armazém");
            System.out.println("2. Visualizar Armazéns");
            System.out.println("3. Atualizar Armazém");
            System.out.println("4. Excluir Armazém");
            System.out.println("5. Voltar");
            
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarArmazem();
                    break;
                case 2:
                    armazemService.exibirArmazens();
                    break;
                case 3:
                    atualizarArmazem();
                    break;
                case 4:
                    excluirArmazem();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void menuProdutos() {
        armazemService.exibirArmazens();
        if (armazemService.listarArmazens().isEmpty()) return;
        
        int idArmazem = lerInteiro("Digite o ID do armazém: ");
        
        while (true) {
            System.out.println("\n--- GERENCIAR PRODUTOS ---");
            System.out.println("1. Registrar Produto");
            System.out.println("2. Atualizar Produto");
            System.out.println("3. Excluir Produto");
            System.out.println("4. Visualizar Produtos");
            System.out.println("5. Voltar");
            
            int opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    registrarProduto(idArmazem);
                    break;
                case 2:
                    atualizarProduto(idArmazem);
                    break;
                case 3:
                    excluirProduto(idArmazem);
                    break;
                case 4:
                    estoqueService.exibirProdutosPorArmazem(idArmazem);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void menuMovimentacoes() {
        while (true) {
            System.out.println("\n--- MOVIMENTAÇÕES DE ESTOQUE ---");
            System.out.println("1. Entrada de Produtos");
            System.out.println("2. Saída de Produtos");
            System.out.println("3. Transferência de Produtos");
            System.out.println("4. Visualizar Histórico");
            System.out.println("5. Voltar");
            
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
                case 4:
                    estoqueService.exibirMovimentacoes();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void criarArmazem() {
        System.out.println("\n--- CRIAR NOVO ARMAZÉM ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Localização: ");
        String localizacao = scanner.nextLine();
        
        Armazem armazem = armazemService.criarArmazem(nome, localizacao);
        System.out.println("Armazém criado com sucesso! ID: " + armazem.getId());
    }
    
    private void atualizarArmazem() {
        armazemService.exibirArmazens();
        int id = lerInteiro("Digite o ID do armazém a ser atualizado: ");
        
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Nova localização: ");
        String localizacao = scanner.nextLine();
        
        if (armazemService.atualizarArmazem(id, nome, localizacao)) {
            System.out.println("Armazém atualizado com sucesso!");
        } else {
            System.out.println("Armazém não encontrado!");
        }
    }
    
    private void excluirArmazem() {
        armazemService.exibirArmazens();
        int id = lerInteiro("Digite o ID do armazém a ser excluído: ");
        
        if (armazemService.excluirArmazem(id)) {
            System.out.println("Armazém excluído com sucesso!");
        } else {
            System.out.println("Armazém não encontrado!");
        }
    }
    
    private void registrarProduto(int idArmazem) {
        System.out.println("\n--- REGISTRAR PRODUTO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        double preco = lerDouble("Preço: ");
        int quantidade = lerInteiro("Quantidade inicial: ");
        
        estoqueService.registrarProduto(idArmazem, nome, descricao, preco, quantidade);
        System.out.println("Produto registrado com sucesso!");
    }
    
    private void atualizarProduto(int idArmazem) {
        estoqueService.exibirProdutosPorArmazem(idArmazem);
        int idProduto = lerInteiro("Digite o ID do produto: ");
        
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Nova descrição: ");
        String descricao = scanner.nextLine();
        double preco = lerDouble("Novo preço: ");
        
        if (estoqueService.atualizarProduto(idArmazem, idProduto, nome, descricao, preco)) {
            System.out.println("Produto atualizado com sucesso!");
        }
    }
    
    private void excluirProduto(int idArmazem) {
        estoqueService.exibirProdutosPorArmazem(idArmazem);
        int idProduto = lerInteiro("Digite o ID do produto a ser excluído: ");
        
        if (estoqueService.excluirProduto(idArmazem, idProduto)) {
            System.out.println("Produto excluído com sucesso!");
        }
    }
    
    private void entradaProduto() {
        armazemService.exibirArmazens();
        int idArmazem = lerInteiro("ID do armazém: ");
        estoqueService.exibirProdutosPorArmazem(idArmazem);
        
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade a adicionar: ");
        
        if (estoqueService.entradaProduto(idArmazem, idProduto, quantidade)) {
            System.out.println("Entrada registrada com sucesso!");
        }
    }
    
    private void saidaProduto() {
        armazemService.exibirArmazens();
        int idArmazem = lerInteiro("ID do armazém: ");
        estoqueService.exibirProdutosPorArmazem(idArmazem);
        
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade a remover: ");
        
        if (estoqueService.saidaProduto(idArmazem, idProduto, quantidade)) {
            System.out.println("Saída registrada com sucesso!");
        }
    }
    
    private void transferenciaProduto() {
        System.out.println("\n--- ARMAZÉM DE ORIGEM ---");
        armazemService.exibirArmazens();
        int idOrigem = lerInteiro("ID do armazém de origem: ");
        estoqueService.exibirProdutosPorArmazem(idOrigem);
        
        int idProduto = lerInteiro("ID do produto: ");
        int quantidade = lerInteiro("Quantidade a transferir: ");
        
        System.out.println("\n--- ARMAZÉM DE DESTINO ---");
        armazemService.exibirArmazens();
        int idDestino = lerInteiro("ID do armazém de destino: ");
        
        if (estoqueService.transferirProduto(idOrigem, idDestino, idProduto, quantidade)) {
            System.out.println("Transferência realizada com sucesso!");
        }
    }
    
    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Valor inválido! " + mensagem);
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
    
    private double lerDouble(String mensagem) {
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