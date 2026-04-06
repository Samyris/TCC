import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Sistema {

    // ─── Cores ANSI ──────────────────────────────────────────────────────────
    static final String RESET   = "\033[0m";
    static final String BOLD    = "\033[1m";
    static final String DIM     = "\033[2m";

    static final String PRETO   = "\033[30m";
    static final String BRANCO  = "\033[97m";
    static final String CINZA   = "\033[90m";

    static final String AZUL    = "\033[34m";
    static final String AZUL_B  = "\033[94m";
    static final String CIANO   = "\033[36m";
    static final String CIANO_B = "\033[96m";
    static final String VERDE   = "\033[32m";
    static final String VERDE_B = "\033[92m";
    static final String AMARELO = "\033[33m";
    static final String AMAR_B  = "\033[93m";
    static final String VERM    = "\033[31m";
    static final String VERM_B  = "\033[91m";
    static final String MAGENTA = "\033[35m";
    static final String MAG_B   = "\033[95m";

    static final String BG_AZUL  = "\033[44m";
    static final String BG_VERDE = "\033[42m";
    static final String BG_VERM  = "\033[41m";
    static final String BG_AMAR  = "\033[43m";
    static final String BG_CINZA = "\033[100m";

    // ─── Estado ──────────────────────────────────────────────────────────────
    private static Estacionamento estacionamento = new Estacionamento("Estacionamento Central");
    private static Scanner sc = new Scanner(System.in);
    private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        limparTela();
        exibirSplash();
        pausar();

        boolean rodando = true;
        while (rodando) {
            limparTela();
            exibirHeader();
            exibirStatusBar();
            exibirMenu();

            String opcao = lerEntrada("Opção");
            switch (opcao) {
                case "1" -> fluxoEstacionar();
                case "2" -> fluxoRemover();
                case "3" -> fluxoVerificarVagas();
                case "4" -> fluxoCadastrarVagas();
                case "5" -> fluxoListarVeiculos();
                case "6" -> fluxoBuscarVeiculo();
                case "0" -> {
                    limparTela();
                    exibirDespedida();
                    rodando = false;
                }
                default  -> mensagemErro("Opção inválida! Digite um número de 0 a 6.");
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  TELAS DE MENU
    // ═══════════════════════════════════════════════════════════════════════

    static void exibirSplash() {
        System.out.println();
        System.out.println(BOLD + CIANO_B);
        System.out.println("  ██████╗  █████╗ ██████╗ ██╗  ██╗");
        System.out.println("  ██╔══██╗██╔══██╗██╔══██╗██║ ██╔╝");
        System.out.println("  ██████╔╝███████║██████╔╝█████╔╝ ");
        System.out.println("  ██╔═══╝ ██╔══██║██╔══██╗██╔═██╗ ");
        System.out.println("  ██║     ██║  ██║██║  ██║██║  ██╗");
        System.out.println("  ╚═╝     ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝" + RESET);
        System.out.println(BOLD + BRANCO);
        System.out.println("  Sistema de Gerenciamento de Estacionamento");
        System.out.println("  Versão 1.0 — Terminal Edition" + RESET);
        System.out.println();
        System.out.println(CINZA + "  Pressione ENTER para continuar..." + RESET);
    }

    static void exibirHeader() {
        String titulo = " 🚗 " + estacionamento.getNome().toUpperCase() + " ";
        int largura = 62;
        int pad = (largura - titulo.length()) / 2;

        System.out.println(BOLD + CIANO_B + "╔" + "═".repeat(largura) + "╗" + RESET);
        System.out.println(BOLD + CIANO_B + "║" + " ".repeat(pad) + BRANCO + titulo + CIANO_B + " ".repeat(largura - pad - titulo.length()) + "║" + RESET);
        System.out.println(BOLD + CIANO_B + "╚" + "═".repeat(largura) + "╝" + RESET);
        System.out.println();
    }

    static void exibirStatusBar() {
        if (!estacionamento.estaConfigurado()) {
            System.out.println(BG_AMAR + PRETO + BOLD + "  ⚠  Estacionamento não configurado. Cadastre as vagas primeiro! (opção 4)  " + RESET);
            System.out.println();
            return;
        }

        int total   = estacionamento.getCapacidadeTotal();
        int livres  = estacionamento.getVagasDisponiveis();
        int ocupadas = estacionamento.getVagasOcupadas();
        double pct  = total > 0 ? (double) ocupadas / total * 100 : 0;

        // Barra de ocupação
        int barraLen = 40;
        int preenchido = (int) (pct / 100 * barraLen);

        String corStatus = pct < 70 ? VERDE_B : pct < 90 ? AMAR_B : VERM_B;
        String bgStatus  = pct < 70 ? BG_VERDE : pct < 90 ? BG_AMAR : BG_VERM;

        System.out.printf("  %sTOTAL%s %-4d  %sLIVRES%s %-4d  %sOCUPADAS%s %-4d  %sOCUPAÇÃO%s %.1f%%%n",
            BOLD + CINZA, RESET, total,
            BOLD + VERDE_B, RESET, livres,
            BOLD + VERM_B, RESET, ocupadas,
            BOLD + corStatus, RESET, pct);

        System.out.print("  [");
        System.out.print(bgStatus + PRETO);
        System.out.print("█".repeat(preenchido));
        System.out.print(RESET);
        System.out.print(CINZA + "░".repeat(barraLen - preenchido) + RESET);
        System.out.println("]");
        System.out.println();
    }

    static void exibirMenu() {
        System.out.println(BOLD + AZUL_B + "  ┌─ MENU PRINCIPAL ──────────────────────────────┐" + RESET);
        menuItem("1", "🚘", "Estacionar Veículo",          VERDE_B);
        menuItem("2", "🔓", "Remover Veículo",              VERM_B);
        menuItem("3", "📊", "Verificar Vagas Disponíveis",  CIANO_B);
        menuItem("4", "⚙ ", "Cadastrar / Redefinir Vagas",  AMAR_B);
        menuItem("5", "📋", "Listar Todos os Veículos",     AZUL_B);
        menuItem("6", "🔍", "Buscar Veículo por Placa",     MAG_B);
        System.out.println(BOLD + AZUL_B + "  │" + RESET);
        menuItem("0", "🚪", "Sair do Sistema",              CINZA);
        System.out.println(BOLD + AZUL_B + "  └────────────────────────────────────────────────┘" + RESET);
        System.out.println();
    }

    static void menuItem(String num, String icone, String label, String cor) {
        System.out.printf(BOLD + AZUL_B + "  │  " + RESET +
            cor + BOLD + "[%s]" + RESET + "  %s  %s%n",
            num, icone, label);
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  FLUXOS
    // ═══════════════════════════════════════════════════════════════════════

    static void fluxoEstacionar() {
        limparTela();
        cabecalhoFluxo("🚘  ESTACIONAR VEÍCULO", VERDE_B);

        if (!estacionamento.estaConfigurado()) {
            mensagemErro("Cadastre as vagas primeiro! (opção 4)");
            return;
        }
        if (estacionamento.getVagasDisponiveis() == 0) {
            mensagemErro("Estacionamento LOTADO! Nenhuma vaga disponível.");
            return;
        }

        System.out.println(CIANO + "  Preencha os dados do veículo:" + RESET);
        System.out.println();

        String placa = lerEntrada("  Placa (ex: ABC1234 ou ABC1D23)").toUpperCase();
        if (placa.isBlank()) { mensagemErro("Placa não pode ser vazia."); return; }

        String modelo = lerEntrada("  Modelo (ex: Fiat Uno)");
        if (modelo.isBlank()) { mensagemErro("Modelo não pode ser vazio."); return; }

        System.out.println();
        System.out.println(BOLD + "  Tipo do veículo:" + RESET);
        System.out.println(VERDE_B + "  [1]" + RESET + " Carro");
        System.out.println(AMAR_B  + "  [2]" + RESET + " Moto");
        System.out.println(AZUL_B  + "  [3]" + RESET + " Caminhão");
        System.out.println();

        String tipoOpc = lerEntrada("  Tipo");
        String tipo = switch (tipoOpc) {
            case "1" -> "CARRO";
            case "2" -> "MOTO";
            case "3" -> "CAMINHÃO";
            default  -> { mensagemErro("Tipo inválido."); yield null; }
        };
        if (tipo == null) return;

        String hora = LocalDateTime.now().format(fmt);

        try {
            Veiculo v = new Veiculo(placa, modelo, tipo, hora);
            int numVaga = estacionamento.estacionarVeiculo(v);

            System.out.println();
            System.out.println(BG_VERDE + PRETO + BOLD + "  ✅  Veículo estacionado com sucesso!  " + RESET);
            System.out.println();
            System.out.println(BOLD + "  ┌─ COMPROVANTE ──────────────────────────────────┐" + RESET);
            System.out.printf (BOLD + "  │  Vaga     : " + RESET + VERDE_B + BOLD + "%d%n" + RESET, numVaga);
            System.out.printf (BOLD + "  │  Placa    : " + RESET + "%s%n", placa);
            System.out.printf (BOLD + "  │  Modelo   : " + RESET + "%s%n", modelo);
            System.out.printf (BOLD + "  │  Tipo     : " + RESET + "%s%n", tipo);
            System.out.printf (BOLD + "  │  Entrada  : " + RESET + "%s%n", hora);
            System.out.println(BOLD + "  └────────────────────────────────────────────────┘" + RESET);
        } catch (Exception e) {
            mensagemErro(e.getMessage());
            return;
        }
        pausar();
    }

    static void fluxoRemover() {
        limparTela();
        cabecalhoFluxo("🔓  REMOVER VEÍCULO", VERM_B);

        if (!estacionamento.estaConfigurado()) {
            mensagemErro("Cadastre as vagas primeiro! (opção 4)"); return;
        }
        if (estacionamento.getVagasOcupadas() == 0) {
            mensagemErro("Nenhum veículo estacionado no momento."); return;
        }

        System.out.println(BOLD + "  Remover por:" + RESET);
        System.out.println(CIANO_B + "  [1]" + RESET + " Placa do veículo");
        System.out.println(AZUL_B  + "  [2]" + RESET + " Número da vaga");
        System.out.println();
        String modo = lerEntrada("  Opção");

        try {
            Vaga vagaLiberada = null;
            Veiculo vRemovido = null;

            if (modo.equals("1")) {
                String placa = lerEntrada("  Placa").toUpperCase();
                Vaga v = estacionamento.buscarPorPlaca(placa);
                if (v == null) { mensagemErro("Veículo não encontrado."); return; }
                vRemovido = v.getVeiculo();
                vagaLiberada = estacionamento.removerVeiculo(placa);
            } else if (modo.equals("2")) {
                int num = Integer.parseInt(lerEntrada("  Número da vaga"));
                Vaga v = null;
                for (Vaga vg : estacionamento.getVagas()) {
                    if (vg.getNumero() == num) { v = vg; break; }
                }
                if (v == null || !v.isOcupada()) { mensagemErro("Vaga vazia ou inexistente."); return; }
                vRemovido = v.getVeiculo();
                vagaLiberada = estacionamento.removerVeiculoPorVaga(num);
            } else {
                mensagemErro("Opção inválida."); return;
            }

            String horaSaida = LocalDateTime.now().format(fmt);
            System.out.println();
            System.out.println(BG_VERM + BRANCO + BOLD + "  🚗  Veículo removido com sucesso!  " + RESET);
            System.out.println();
            System.out.println(BOLD + "  ┌─ SAÍDA ────────────────────────────────────────┐" + RESET);
            System.out.printf (BOLD + "  │  Vaga     : " + RESET + VERM_B + BOLD + "%d%n" + RESET, vagaLiberada.getNumero());
            System.out.printf (BOLD + "  │  Placa    : " + RESET + "%s%n", vRemovido.getPlaca());
            System.out.printf (BOLD + "  │  Modelo   : " + RESET + "%s%n", vRemovido.getModelo());
            System.out.printf (BOLD + "  │  Entrada  : " + RESET + "%s%n", vRemovido.getHoraEntrada());
            System.out.printf (BOLD + "  │  Saída    : " + RESET + "%s%n", horaSaida);
            System.out.println(BOLD + "  └────────────────────────────────────────────────┘" + RESET);

        } catch (NumberFormatException e) {
            mensagemErro("Número inválido.");
        } catch (Exception e) {
            mensagemErro(e.getMessage());
        }
        pausar();
    }

    static void fluxoVerificarVagas() {
        limparTela();
        cabecalhoFluxo("📊  SITUAÇÃO DAS VAGAS", CIANO_B);

        if (!estacionamento.estaConfigurado()) {
            mensagemErro("Cadastre as vagas primeiro! (opção 4)"); return;
        }

        int total    = estacionamento.getCapacidadeTotal();
        int livres   = estacionamento.getVagasDisponiveis();
        int ocupadas = estacionamento.getVagasOcupadas();
        double pct   = (double) ocupadas / total * 100;

        // Grade de vagas
        List<Vaga> vagas = estacionamento.getVagas();
        System.out.println(BOLD + "  Grade de vagas  " + VERDE_B + "█ LIVRE  " + VERM_B + "█ OCUPADA" + RESET);
        System.out.println();
        System.out.print("  ");
        for (int i = 0; i < vagas.size(); i++) {
            Vaga v = vagas.get(i);
            if (v.isOcupada()) {
                System.out.printf(VERM_B + BOLD + "[%3d]" + RESET, v.getNumero());
            } else {
                System.out.printf(VERDE_B + "[%3d]" + RESET, v.getNumero());
            }
            if ((i + 1) % 10 == 0) System.out.print("\n  ");
        }
        System.out.println("\n");

        System.out.println(BOLD + "  ┌─ RESUMO ───────────────────────────────────────┐" + RESET);
        System.out.printf (BOLD + "  │  Total de vagas : " + RESET + "%d%n", total);
        System.out.printf (BOLD + "  │  Vagas livres   : " + RESET + VERDE_B + BOLD + "%d%n" + RESET, livres);
        System.out.printf (BOLD + "  │  Vagas ocupadas : " + RESET + VERM_B  + BOLD + "%d%n" + RESET, ocupadas);
        System.out.printf (BOLD + "  │  Ocupação       : " + RESET + "%.1f%%%n", pct);
        System.out.println(BOLD + "  └────────────────────────────────────────────────┘" + RESET);
        pausar();
    }

    static void fluxoCadastrarVagas() {
        limparTela();
        cabecalhoFluxo("⚙   CADASTRAR / REDEFINIR VAGAS", AMAR_B);

        if (estacionamento.estaConfigurado()) {
            System.out.println(AMAR_B + "  ⚠  Configuração atual: " + BOLD + estacionamento.getCapacidadeTotal() + " vagas" + RESET);
            System.out.println(CINZA  + "  Veículos já estacionados serão preservados." + RESET);
            System.out.println();
        }

        try {
            int qtd = Integer.parseInt(lerEntrada("  Nova quantidade de vagas"));
            estacionamento.configurarVagas(qtd);
            System.out.println();
            System.out.println(BG_VERDE + PRETO + BOLD + "  ✅  Vagas configuradas com sucesso!  " + RESET);
            System.out.printf("%n  " + VERDE_B + BOLD + "%d vagas" + RESET + " disponíveis no " + BOLD + "%s%n" + RESET,
                qtd, estacionamento.getNome());
        } catch (NumberFormatException e) {
            mensagemErro("Digite um número inteiro válido.");
        } catch (Exception e) {
            mensagemErro(e.getMessage());
        }
        pausar();
    }

    static void fluxoListarVeiculos() {
        limparTela();
        cabecalhoFluxo("📋  VEÍCULOS ESTACIONADOS", AZUL_B);

        if (!estacionamento.estaConfigurado()) {
            mensagemErro("Cadastre as vagas primeiro! (opção 4)"); return;
        }

        List<Vaga> vagas = estacionamento.getVagas();
        boolean algum = false;

        System.out.printf(BOLD + "  %-6s  %-10s  %-20s  %-10s  %s%n" + RESET,
            "VAGA", "PLACA", "MODELO", "TIPO", "ENTRADA");
        System.out.println("  " + "─".repeat(66));

        for (Vaga v : vagas) {
            if (v.isOcupada()) {
                Veiculo ve = v.getVeiculo();
                String corTipo = switch (ve.getTipo()) {
                    case "MOTO" -> AMAR_B;
                    case "CAMINHÃO" -> AZUL_B;
                    default -> VERDE_B;
                };
                System.out.printf("  " + CIANO_B + BOLD + "%-6d" + RESET + "  %-10s  %-20s  " + corTipo + "%-10s" + RESET + "  %s%n",
                    v.getNumero(), ve.getPlaca(), ve.getModelo(), ve.getTipo(), ve.getHoraEntrada());
                algum = true;
            }
        }

        if (!algum) {
            System.out.println(CINZA + "\n  Nenhum veículo estacionado no momento." + RESET);
        } else {
            System.out.println("  " + "─".repeat(66));
            System.out.printf(BOLD + "  Total: %d veículo(s)%n" + RESET, estacionamento.getVagasOcupadas());
        }
        pausar();
    }

    static void fluxoBuscarVeiculo() {
        limparTela();
        cabecalhoFluxo("🔍  BUSCAR VEÍCULO", MAG_B);

        if (!estacionamento.estaConfigurado()) {
            mensagemErro("Cadastre as vagas primeiro! (opção 4)"); return;
        }

        String placa = lerEntrada("  Placa do veículo").toUpperCase();
        Vaga vaga = estacionamento.buscarPorPlaca(placa);

        if (vaga == null) {
            System.out.println();
            System.out.println(BG_AMAR + PRETO + BOLD + "  ⚠  Veículo com placa " + placa + " não encontrado.  " + RESET);
        } else {
            Veiculo v = vaga.getVeiculo();
            System.out.println();
            System.out.println(BG_VERDE + PRETO + BOLD + "  ✅  Veículo encontrado!  " + RESET);
            System.out.println();
            System.out.println(BOLD + "  ┌─ DADOS DO VEÍCULO ─────────────────────────────┐" + RESET);
            System.out.printf (BOLD + "  │  Vaga     : " + RESET + CIANO_B + BOLD + "%d%n" + RESET, vaga.getNumero());
            System.out.printf (BOLD + "  │  Placa    : " + RESET + "%s%n", v.getPlaca());
            System.out.printf (BOLD + "  │  Modelo   : " + RESET + "%s%n", v.getModelo());
            System.out.printf (BOLD + "  │  Tipo     : " + RESET + "%s%n", v.getTipo());
            System.out.printf (BOLD + "  │  Entrada  : " + RESET + "%s%n", v.getHoraEntrada());
            System.out.println(BOLD + "  └────────────────────────────────────────────────┘" + RESET);
        }
        pausar();
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  UTILITÁRIOS
    // ═══════════════════════════════════════════════════════════════════════

    static void cabecalhoFluxo(String titulo, String cor) {
        System.out.println(BOLD + cor + "  ╔══ " + titulo + " " + "═".repeat(Math.max(0, 48 - titulo.length())) + "╗" + RESET);
        System.out.println();
    }

    static void mensagemErro(String msg) {
        System.out.println();
        System.out.println(BG_VERM + BRANCO + BOLD + "  ✖  " + msg + "  " + RESET);
        pausar();
    }

    static String lerEntrada(String prompt) {
        System.out.print(BOLD + AZUL_B + "  › " + RESET + prompt + ": " + CIANO_B);
        String linha = sc.nextLine().trim();
        System.out.print(RESET);
        return linha;
    }

    static void pausar() {
        System.out.println();
        System.out.print(CINZA + "  [ Pressione ENTER para continuar ] " + RESET);
        sc.nextLine();
    }

    static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void exibirDespedida() {
        System.out.println();
        System.out.println(BOLD + CIANO_B + "  Obrigado por usar o Sistema de Estacionamento!" + RESET);
        System.out.println(CINZA + "  Até logo. 🚗" + RESET);
        System.out.println();
    }
}
