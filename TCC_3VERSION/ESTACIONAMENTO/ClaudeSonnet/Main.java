import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static Estacionamento estacionamento;

    public static void main(String[] args) {
        limparTela();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║        SISTEMA DE GERENCIAMENTO DE               ║");
        System.out.println("║              ESTACIONAMENTO  v1.0                ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        // Configuração inicial
        System.out.print("  Nome do estacionamento: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) nome = "Estacionamento Central";

        int vagas = lerInteiro("  Número inicial de vagas: ", 1, 9999);
        estacionamento = new Estacionamento(nome, vagas);
        System.out.printf("%n  ✔  \"%s\" iniciado com %d vagas!%n", nome, vagas);

        pausar();
        menuPrincipal();
    }

    // ──────────────────────────────────────────────
    //  Menu principal
    // ──────────────────────────────────────────────

    private static void menuPrincipal() {
        int opcao;
        do {
            limparTela();
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.printf( "║  %-48s║%n", " " + estacionamento.getNome());
            System.out.println("╠══════════════════════════════════════════════════╣");
            estacionamento.exibirResumo();
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.println("║  [1]  Estacionar veículo                         ║");
            System.out.println("║  [2]  Remover veículo                            ║");
            System.out.println("║  [3]  Verificar vagas disponíveis                ║");
            System.out.println("║  [4]  Cadastrar / alterar número de vagas        ║");
            System.out.println("║  [5]  Listar todas as vagas                      ║");
            System.out.println("║  [6]  Listar veículos estacionados               ║");
            System.out.println("║  [7]  Buscar veículo por placa                   ║");
            System.out.println("║  [0]  Sair                                       ║");
            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.print("  Opção: ");

            opcao = lerOpcao();
            System.out.println();

            switch (opcao) {
                case 1 -> menuEstacionar();
                case 2 -> menuRemover();
                case 3 -> menuVerificarVagas();
                case 4 -> menuCadastrarVagas();
                case 5 -> menuListarVagas();
                case 6 -> menuListarVeiculos();
                case 7 -> menuBuscarPlaca();
                case 0 -> System.out.println("  Encerrando o sistema. Até logo!");
                default -> System.out.println("  ✘  Opção inválida.");
            }

            if (opcao != 0) pausar();

        } while (opcao != 0);
    }

    // ──────────────────────────────────────────────
    //  Ações
    // ──────────────────────────────────────────────

    private static void menuEstacionar() {
        cabecalho("ESTACIONAR VEÍCULO");

        if (estacionamento.getVagasDisponiveis() == 0) {
            System.out.println("  ✘  Estacionamento lotado! Nenhuma vaga disponível.");
            return;
        }

        System.out.print("  Placa do veículo : ");
        String placa = sc.nextLine().trim();
        if (placa.isEmpty()) { System.out.println("  ✘  Placa não pode ser vazia."); return; }

        System.out.print("  Modelo           : ");
        String modelo = sc.nextLine().trim();
        if (modelo.isEmpty()) modelo = "Não informado";

        System.out.print("  Proprietário     : ");
        String proprietario = sc.nextLine().trim();
        if (proprietario.isEmpty()) proprietario = "Não informado";

        Veiculo v = new Veiculo(placa, modelo, proprietario);
        System.out.println();
        estacionamento.estacionar(v);
    }

    private static void menuRemover() {
        cabecalho("REMOVER VEÍCULO");

        if (estacionamento.getVagasOcupadas() == 0) {
            System.out.println("  ℹ  Nenhum veículo estacionado.");
            return;
        }

        System.out.print("  Placa do veículo a remover: ");
        String placa = sc.nextLine().trim();
        if (placa.isEmpty()) { System.out.println("  ✘  Placa não pode ser vazia."); return; }

        System.out.println();
        estacionamento.remover(placa);
    }

    private static void menuVerificarVagas() {
        cabecalho("SITUAÇÃO DAS VAGAS");
        estacionamento.exibirResumo();
        System.out.println();

        int livres = estacionamento.getVagasDisponiveis();
        if (livres == 0) {
            System.out.println("  ⚠  Estacionamento LOTADO!");
        } else {
            System.out.printf("  ✔  %d vaga(s) disponível(is) no momento.%n", livres);
        }
    }

    private static void menuCadastrarVagas() {
        cabecalho("CADASTRAR / ALTERAR VAGAS");
        System.out.printf("  Quantidade atual de vagas: %d%n", estacionamento.getTotalVagas());
        System.out.printf("  Vagas ocupadas           : %d%n", estacionamento.getVagasOcupadas());
        System.out.println();
        System.out.println("  ATENÇÃO: vagas ocupadas não serão removidas.");
        System.out.println();

        int novoTotal = lerInteiro("  Nova quantidade total de vagas: ", 1, 9999);
        System.out.println();
        estacionamento.configurarVagas(novoTotal);
    }

    private static void menuListarVagas() {
        cabecalho("TODAS AS VAGAS");
        estacionamento.listarVagas();
        estacionamento.exibirResumo();
    }

    private static void menuListarVeiculos() {
        cabecalho("VEÍCULOS ESTACIONADOS");
        estacionamento.listarVeiculos();
    }

    private static void menuBuscarPlaca() {
        cabecalho("BUSCAR POR PLACA");
        System.out.print("  Placa: ");
        String placa = sc.nextLine().trim();
        System.out.println();
        if (placa.isEmpty()) { System.out.println("  ✘  Placa não pode ser vazia."); return; }
        estacionamento.buscarPorPlaca(placa);
    }

    // ──────────────────────────────────────────────
    //  Utilitários de I/O
    // ──────────────────────────────────────────────

    private static void cabecalho(String titulo) {
        System.out.println("──────────────────────────────────────────────────");
        System.out.printf("  %s%n", titulo);
        System.out.println("──────────────────────────────────────────────────");
    }

    private static int lerOpcao() {
        try {
            String linha = sc.nextLine().trim();
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static int lerInteiro(String mensagem, int min, int max) {
        int valor;
        while (true) {
            System.out.print(mensagem);
            try {
                valor = Integer.parseInt(sc.nextLine().trim());
                if (valor >= min && valor <= max) return valor;
                System.out.printf("  ✘  Digite um número entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ✘  Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static void pausar() {
        System.out.println();
        System.out.print("  Pressione ENTER para continuar...");
        sc.nextLine();
    }

    private static void limparTela() {
        // Funciona em terminais ANSI (Linux/macOS/Windows Terminal)
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
