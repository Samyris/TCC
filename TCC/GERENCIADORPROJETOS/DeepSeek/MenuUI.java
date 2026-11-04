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
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    gerenciarQuadros();
                    break;
                case 2:
                    selecionarQuadroEAcao();
                    break;
                case 0:
                    System.out.println("👋 Saindo... Até logo!");
                    break;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📊 GERENCIADOR DE PROJETOS - KANBAN");
        System.out.println("=".repeat(50));
        System.out.println("1. 📁 Gerenciar Quadros");
        System.out.println("2. 🎯 Trabalhar em um Quadro");
        System.out.println("0. 🚪 Sair");
        System.out.println("=".repeat(50));
    }
    
    private void gerenciarQuadros() {
        int opcao;
        do {
            System.out.println("\n📁 GERENCIAR QUADROS");
            System.out.println("1. Criar novo quadro");
            System.out.println("2. Listar todos os quadros");
            System.out.println("3. Atualizar quadro");
            System.out.println("4. Excluir quadro");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha: ");
            
            switch (opcao) {
                case 1:
                    criarQuadro();
                    break;
                case 2:
                    service.exibirQuadros();
                    break;
                case 3:
                    atualizarQuadro();
                    break;
                case 4:
                    excluirQuadro();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void criarQuadro() {
        System.out.println("\n📝 CRIAR NOVO QUADRO");
        String nome = lerString("Nome do quadro: ");
        String descricao = lerString("Descrição: ");
        service.criarQuadro(nome, descricao);
    }
    
    private void atualizarQuadro() {
        service.exibirQuadros();
        int indice = lerInteiro("Número do quadro para atualizar: ") - 1;
        
        Quadro quadro = service.getQuadro(indice);
        if (quadro != null) {
            System.out.println("\n🔄 ATUALIZAR QUADRO");
            System.out.printf("Nome atual: %s\n", quadro.getNome());
            String novoNome = lerString("Novo nome (Enter para manter): ");
            if (novoNome.isEmpty()) novoNome = quadro.getNome();
            
            System.out.printf("Descrição atual: %s\n", quadro.getDescricao());
            String novaDescricao = lerString("Nova descrição (Enter para manter): ");
            if (novaDescricao.isEmpty()) novaDescricao = quadro.getDescricao();
            
            service.atualizarQuadro(indice, novoNome, novaDescricao);
        } else {
            System.out.println("❌ Quadro não encontrado!");
        }
    }
    
    private void excluirQuadro() {
        service.exibirQuadros();
        int indice = lerInteiro("Número do quadro para excluir: ") - 1;
        
        String confirmacao = lerString("Tem certeza? (S/N): ");
        if (confirmacao.equalsIgnoreCase("S")) {
            service.excluirQuadro(indice);
        } else {
            System.out.println("❌ Operação cancelada.");
        }
    }
    
    private void selecionarQuadroEAcao() {
        service.exibirQuadros();
        if (service.listarQuadros().isEmpty()) {
            System.out.println("❌ Nenhum quadro disponível. Crie um quadro primeiro!");
            return;
        }
        
        int indiceQuadro = lerInteiro("Selecione o número do quadro: ") - 1;
        Quadro quadro = service.getQuadro(indiceQuadro);
        
        if (quadro != null) {
            menuQuadro(indiceQuadro);
        } else {
            System.out.println("❌ Quadro não encontrado!");
        }
    }
    
    private void menuQuadro(int indiceQuadro) {
        int opcao;
        do {
            service.exibirQuadroCompleto(indiceQuadro);
            System.out.println("\n🎯 MENU DO QUADRO");
            System.out.println("1. 📋 Gerenciar Listas");
            System.out.println("2. 🃏 Gerenciar Cartões");
            System.out.println("3. 🔄 Mover Cartão entre Listas");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha: ");
            
            switch (opcao) {
                case 1:
                    gerenciarListas(indiceQuadro);
                    break;
                case 2:
                    gerenciarCartoes(indiceQuadro);
                    break;
                case 3:
                    moverCartao(indiceQuadro);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void gerenciarListas(int indiceQuadro) {
        int opcao;
        do {
            System.out.println("\n📋 GERENCIAR LISTAS");
            System.out.println("1. Criar nova lista");
            System.out.println("2. Atualizar lista");
            System.out.println("3. Excluir lista");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha: ");
            
            switch (opcao) {
                case 1:
                    criarLista(indiceQuadro);
                    break;
                case 2:
                    atualizarLista(indiceQuadro);
                    break;
                case 3:
                    excluirLista(indiceQuadro);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    private void criarLista(int indiceQuadro) {
        System.out.println("\n📝 CRIAR NOVA LISTA");
        String nome = lerString("Nome da lista: ");
        String descricao = lerString("Descrição: ");
        service.criarLista(indiceQuadro, nome, descricao);
    }
    
    private void atualizarLista(int indiceQuadro) {
        Quadro quadro = service.getQuadro(indiceQuadro);
        if (quadro != null) {
            quadro.exibirListas();
            int indiceLista = lerInteiro("Número da lista para atualizar: ") - 1;
            
            Lista lista = quadro.getLista(indiceLista);
            if (lista != null) {
                System.out.printf("Nome atual: %s\n", lista.getNome());
                String novoNome = lerString("Novo nome (Enter para manter): ");
                if (novoNome.isEmpty()) novoNome = lista.getNome();
                
                System.out.printf("Descrição atual: %s\n", lista.getDescricao());
                String novaDescricao = lerString("Nova descrição (Enter para manter): ");
                if (novaDescricao.isEmpty()) novaDescricao = lista.getDescricao();
                
                service.atualizarLista(indiceQuadro, indiceLista, novoNome, novaDescricao);
            }
        }
    }
    
    private void excluirLista(int indiceQuadro) {
        Quadro quadro = service.getQuadro(indiceQuadro);
        if (quadro != null) {
            quadro.exibirListas();
            int indiceLista = lerInteiro("Número da lista para excluir: ") - 1;
            
            String confirmacao = lerString("Tem certeza? (S/N): ");
            if (confirmacao.equalsIgnoreCase("S")) {
                service.excluirLista(indiceQuadro, indiceLista);
            }
        }
    }
    
    private void gerenciarCartoes(int indiceQuadro) {
        Quadro quadro = service.getQuadro(indiceQuadro);
        if (quadro == null || quadro.getListas().isEmpty()) {
            System.out.println("❌ Nenhuma lista disponível neste quadro!");
            return;
        }
        
        System.out.println("\n📋 LISTAS DISPONÍVEIS:");
        quadro.exibirListas();
        int indiceLista = lerInteiro("Selecione a lista: ") - 1;
        
        if (quadro.getLista(indiceLista) == null) {
            System.out.println("❌ Lista não encontrada!");
            return;
        }
        
        int opcao;
        do {
            System.out.println("\n🃏 GERENCIAR CARTÕES");
            System.out.println("1. Criar novo cartão");
            System.out.println("2. Listar todos os cartões");
            System.out.println("3. Ver detalhes de um cartão");
            System.out.println("4. Atualizar cartão");
            System.out.println("5. Excluir cartão");
            System.out.println("0. Voltar");
            
            opcao = lerInteiro("Escolha: ");
            
            switch (opcao) {
                case 1:
                    criarCartao(indiceQuadro, indiceLista);
                    break;
                case 2:
                    listarCartoes(quadro.getLista(indiceLista));
                    break;
                case 3:
                    verDetalhesCartao(quadro.getLista(indiceLista));
                    break;
                case 4:
                    atualizarCartao(indiceQuadro, indiceLista);
                    break;
                case 5:
                    excluirCartao(indiceQuadro, indiceLista);
                    break;
            }
        } while (opcao != 0);
    }
    
    private void criarCartao(int indiceQuadro, int indiceLista) {
        System.out.println("\n📝 CRIAR NOVO CARTÃO");
        String titulo = lerString("Título: ");
        String descricao = lerString("Descrição: ");
        LocalDate dataVencimento = lerData("Data de vencimento (DD/MM/AAAA): ");
        
        service.criarCartao(indiceQuadro, indiceLista, titulo, descricao, dataVencimento);
    }
    
    private void listarCartoes(Lista lista) {
        System.out.println("\n📋 CARTÕES DA LISTA:");
        lista.exibirCartoes();
    }
    
    private void verDetalhesCartao(Lista lista) {
        if (lista.getCartoes().isEmpty()) {
            System.out.println("📭 Nenhum cartão nesta lista");
            return;
        }
        
        listarCartoes(lista);
        int indice = lerInteiro("Número do cartão para ver detalhes: ") - 1;
        lista.exibirCartaoDetalhado(indice);
    }
    
    private void atualizarCartao(int indiceQuadro, int indiceLista) {
        Quadro quadro = service.getQuadro(indiceQuadro);
        Lista lista = quadro.getLista(indiceLista);
        
        if (lista.getCartoes().isEmpty()) {
            System.out.println("📭 Nenhum cartão para atualizar");
            return;
        }
        
        listarCartoes(lista);
        int indiceCartao = lerInteiro("Número do cartão para atualizar: ") - 1;
        
        Cartao cartao = lista.getCartao(indiceCartao);
        if (cartao != null) {
            System.out.printf("Título atual: %s\n", cartao.getTitulo());
            var novoTitulo = lerString("Novo título (Enter para manter): ");
            if (novoTitulo.isEmpty()) novoTitulo = cartao.getTitulo();
            
            System.out.printf("Descrição atual: %s\n", cartao.getDescricao());
            String novaDescricao = lerString("Nova descrição (Enter para manter): ");
            if (novaDescricao.isEmpty()) novaDescricao = cartao.getDescricao();
            
            System.out.printf("Data de vencimento atual: %s\n", cartao.getDataVencimento().format(dateFormatter));
            String dataStr = lerString("Nova data (DD/MM/AAAA) (Enter para manter): ");
            LocalDate novaData = cartao.getDataVencimento();
            if (!dataStr.isEmpty()) {
                novaData = LocalDate.parse(dataStr, dateFormatter);
            }
            
            service.atualizarCartao(indiceQuadro, indiceLista, indiceCartao, novoTitulo, novaDescricao, novaData);
        }
    }
    
    private void excluirCartao(int indiceQuadro, int indiceLista) {
        Quadro quadro = service.getQuadro(indiceQuadro);
        Lista lista = quadro.getLista(indiceLista);
        
        if (lista.getCartoes().isEmpty()) {
            System.out.println("📭 Nenhum cartão para excluir");
            return;
        }
        
        listarCartoes(lista);
        int indiceCartao = lerInteiro("Número do cartão para excluir: ") - 1;
        
        String confirmacao = lerString("Tem certeza? (S/N): ");
        if (confirmacao.equalsIgnoreCase("S")) {
            service.excluirCartao(indiceQuadro, indiceLista, indiceCartao);
        }
    }
    
    private void moverCartao(int indiceQuadro) {
        Quadro quadro = service.getQuadro(indiceQuadro);
        if (quadro == null || quadro.getListas().size() < 2) {
            System.out.println("❌ É necessário ter pelo menos 2 listas para mover cartões!");
            return;
        }
        
        System.out.println("\n📋 LISTAS ORIGEM:");
        quadro.exibirListas();
        int indiceListaOrigem = lerInteiro("Selecione a lista de origem: ") - 1;
        
        Lista listaOrigem = quadro.getLista(indiceListaOrigem);
        if (listaOrigem == null || listaOrigem.getCartoes().isEmpty()) {
            System.out.println("❌ Lista de origem inválida ou sem cartões!");
            return;
        }
        
        System.out.println("\n🃏 CARTÕES DA LISTA ORIGEM:");
        listaOrigem.exibirCartoes();
        int indiceCartao = lerInteiro("Selecione o cartão para mover: ") - 1;
        
        System.out.println("\n📋 LISTAS DESTINO:");
        quadro.exibirListas();
        int indiceListaDestino = lerInteiro("Selecione a lista de destino: ") - 1;
        
        service.moverCartao(indiceQuadro, indiceListaOrigem, indiceCartao, indiceListaDestino);
    }
    
    // Métodos auxiliares
    private String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }
    
    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Digite um número válido!");
            }
        }
    }
    
    private LocalDate lerData(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                String dataStr = scanner.nextLine().trim();
                return LocalDate.parse(dataStr, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Data inválida! Use o formato DD/MM/AAAA");
            }
        }
    }
}