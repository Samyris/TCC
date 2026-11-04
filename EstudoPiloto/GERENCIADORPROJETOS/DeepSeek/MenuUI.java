import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MenuUI {
    private GerenciadorService service;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;
    
    public MenuUI() {
        this.service = new GerenciadorService();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }
    
    public void iniciar() {
        int opcao;
        do {
            mostrarMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    gerenciarQuadros();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void mostrarMenuPrincipal() {
        System.out.println("\n=== GERENCIADOR DE PROJETOS ===");
        System.out.println("1 - Gerenciar Quadros");
        System.out.println("0 - Sair");
    }
    
    private void gerenciarQuadros() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR QUADROS ===");
            System.out.println("1 - Criar novo quadro");
            System.out.println("2 - Visualizar quadros");
            System.out.println("3 - Selecionar quadro");
            System.out.println("0 - Voltar");
            
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarQuadro();
                    break;
                case 2:
                    service.listarQuadros();
                    break;
                case 3:
                    selecionarQuadro();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void criarQuadro() {
        System.out.println("\n=== CRIAR NOVO QUADRO ===");
        System.out.print("Nome do quadro: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        service.criarQuadro(nome, descricao);
    }
    
    private void selecionarQuadro() {
        service.listarQuadros();
        int indice = lerInteiro("Selecione o número do quadro: ") - 1;
        
        Quadro quadro = service.getQuadro(indice);
        if (quadro != null) {
            gerenciarListas(quadro);
        } else {
            System.out.println("Quadro não encontrado!");
        }
    }
    
    private void gerenciarListas(Quadro quadro) {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR LISTAS ===");
            System.out.println("Quadro: " + quadro.getNome());
            System.out.println("1 - Criar nova lista");
            System.out.println("2 - Visualizar listas");
            System.out.println("3 - Selecionar lista");
            System.out.println("4 - Atualizar lista");
            System.out.println("5 - Excluir lista");
            System.out.println("0 - Voltar");
            
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarLista(quadro);
                    break;
                case 2:
                    service.listarListas(quadro);
                    break;
                case 3:
                    selecionarLista(quadro);
                    break;
                case 4:
                    atualizarLista(quadro);
                    break;
                case 5:
                    excluirLista(quadro);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void criarLista(Quadro quadro) {
        System.out.println("\n=== CRIAR NOVA LISTA ===");
        System.out.print("Nome da lista: ");
        String nome = scanner.nextLine();
        
        service.criarLista(quadro, nome);
    }
    
    private void atualizarLista(Quadro quadro) {
        service.listarListas(quadro);
        int indice = lerInteiro("Selecione o número da lista para atualizar: ") - 1;
        
        System.out.print("Novo nome da lista: ");
        String novoNome = scanner.nextLine();
        
        service.atualizarLista(quadro, indice, novoNome);
    }
    
    private void excluirLista(Quadro quadro) {
        service.listarListas(quadro);
        int indice = lerInteiro("Selecione o número da lista para excluir: ") - 1;
        
        System.out.print("Tem certeza? (S/N): ");
        String confirmacao = scanner.nextLine();
        
        if (confirmacao.equalsIgnoreCase("S")) {
            service.excluirLista(quadro, indice);
        }
    }
    
    private void selecionarLista(Quadro quadro) {
        service.listarListas(quadro);
        int indice = lerInteiro("Selecione o número da lista: ") - 1;
        
        Lista lista = quadro.getLista(indice);
        if (lista != null) {
            gerenciarCartoes(quadro, lista, indice);
        } else {
            System.out.println("Lista não encontrada!");
        }
    }
    
    private void gerenciarCartoes(Quadro quadro, Lista lista, int indiceLista) {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR CARTÕES ===");
            System.out.println("Lista: " + lista.getNome());
            System.out.println("1 - Criar novo cartão");
            System.out.println("2 - Visualizar cartões");
            System.out.println("3 - Atualizar cartão");
            System.out.println("4 - Excluir cartão");
            System.out.println("5 - Mover cartão para outra lista");
            System.out.println("0 - Voltar");
            
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    criarCartao(lista);
                    break;
                case 2:
                    service.listarCartoes(lista);
                    break;
                case 3:
                    atualizarCartao(lista);
                    break;
                case 4:
                    excluirCartao(lista);
                    break;
                case 5:
                    moverCartao(quadro, indiceLista);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void criarCartao(Lista lista) {
        System.out.println("\n=== CRIAR NOVO CARTÃO ===");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        System.out.print("Data de vencimento (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        
        try {
            LocalDate dataVencimento = LocalDate.parse(dataStr, dateFormatter);
            service.criarCartao(lista, titulo, descricao, dataVencimento);
        } catch (DateTimeParseException e) {
            System.out.println("Data inválida! Use o formato dd/MM/yyyy");
        }
    }
    
    private void atualizarCartao(Lista lista) {
        service.listarCartoes(lista);
        int indice = lerInteiro("Selecione o número do cartão para atualizar: ") - 1;
        
        Cartao cartao = lista.getCartao(indice);
        if (cartao != null) {
            System.out.print("Novo título (" + cartao.getTitulo() + "): ");
            String novoTitulo = scanner.nextLine();
            if (novoTitulo.isEmpty()) novoTitulo = cartao.getTitulo();
            
            System.out.print("Nova descrição (" + cartao.getDescricao() + "): ");
            String novaDescricao = scanner.nextLine();
            if (novaDescricao.isEmpty()) novaDescricao = cartao.getDescricao();
            
            System.out.print("Nova data de vencimento (dd/MM/yyyy): ");
            String dataStr = scanner.nextLine();
            LocalDate novaData = cartao.getDataVencimento();
            
            if (!dataStr.isEmpty()) {
                try {
                    novaData = LocalDate.parse(dataStr, dateFormatter);
                } catch (DateTimeParseException e) {
                    System.out.println("Data inválida! Mantendo data anterior.");
                }
            }
            
            service.atualizarCartao(lista, indice, novoTitulo, novaDescricao, novaData);
        }
    }
    
    private void excluirCartao(Lista lista) {
        service.listarCartoes(lista);
        int indice = lerInteiro("Selecione o número do cartão para excluir: ") - 1;
        
        System.out.print("Tem certeza? (S/N): ");
        String confirmacao = scanner.nextLine();
        
        if (confirmacao.equalsIgnoreCase("S")) {
            service.excluirCartao(lista, indice);
        }
    }
    
    private void moverCartao(Quadro quadro, int indiceListaOrigem) {
        service.listarListas(quadro);
        System.out.println("\n=== MOVER CARTÃO ===");
        
        Lista listaOrigem = quadro.getLista(indiceListaOrigem);
        service.listarCartoes(listaOrigem);
        
        int cartaoIdx = lerInteiro("Selecione o cartão para mover: ") - 1;
        
        System.out.println("\nSelecione a lista de destino:");
        int listaDestinoIdx = lerInteiro("Número da lista: ") - 1;
        
        service.moverCartao(quadro, indiceListaOrigem, cartaoIdx, listaDestinoIdx);
    }
    
    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, digite um número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer
        return valor;
    }
}