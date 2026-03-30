import java.util.*;
import java.util.stream.*;
import java.time.*;
import java.time.format.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

// ============================================================
//  SISTEMA DE PEDIDOS PARA RESTAURANTE
//  Com Integração de Cozinha e Pagamento
// ============================================================

public class RestauranteSystem {

    // ─────────────────────────────────────────────
    //  ENUMS
    // ─────────────────────────────────────────────

    enum StatusPedido {
        AGUARDANDO("⏳ Aguardando"),
        ENVIADO_COZINHA("📤 Enviado à Cozinha"),
        EM_PREPARO("🔥 Em Preparo"),
        PRONTO("✅ Pronto"),
        ENTREGUE("🍽️ Entregue"),
        CANCELADO("❌ Cancelado");

        private final String descricao;
        StatusPedido(String descricao) { this.descricao = descricao; }
        public String getDescricao() { return descricao; }
    }

    enum FormaPagamento {
        DINHEIRO("💵 Dinheiro"),
        CARTAO_CREDITO("💳 Cartão de Crédito"),
        CARTAO_DEBITO("💳 Cartão de Débito"),
        PIX("📱 PIX");

        private final String descricao;
        FormaPagamento(String descricao) { this.descricao = descricao; }
        public String getDescricao() { return descricao; }
    }

    enum Categoria {
        ENTRADA("🥗 Entrada"),
        PRATO_PRINCIPAL("🍽️ Prato Principal"),
        BEBIDA("🥤 Bebida"),
        SOBREMESA("🍰 Sobremesa"),
        ACOMPANHAMENTO("🍟 Acompanhamento");

        private final String descricao;
        Categoria(String descricao) { this.descricao = descricao; }
        public String getDescricao() { return descricao; }
    }

    // ─────────────────────────────────────────────
    //  MODEL: Alimento
    // ─────────────────────────────────────────────

    static class Alimento {
        private static final AtomicInteger contador = new AtomicInteger(1);
        private final int id;
        private String nome;
        private double preco;
        private Categoria categoria;
        private String descricao;
        private boolean disponivel;

        public Alimento(String nome, double preco, Categoria categoria, String descricao) {
            this.id        = contador.getAndIncrement();
            this.nome      = nome;
            this.preco     = preco;
            this.categoria = categoria;
            this.descricao = descricao;
            this.disponivel = true;
        }

        // Getters & Setters
        public int getId()                    { return id; }
        public String getNome()               { return nome; }
        public void setNome(String n)         { this.nome = n; }
        public double getPreco()              { return preco; }
        public void setPreco(double p)        { this.preco = p; }
        public Categoria getCategoria()       { return categoria; }
        public void setCategoria(Categoria c) { this.categoria = c; }
        public String getDescricao()          { return descricao; }
        public void setDescricao(String d)    { this.descricao = d; }
        public boolean isDisponivel()         { return disponivel; }
        public void setDisponivel(boolean d)  { this.disponivel = d; }

        @Override
        public String toString() {
            return String.format("[#%02d] %-25s %s  R$ %6.2f  %s",
                id, nome, categoria.getDescricao(),
                preco, disponivel ? "✔ Disponível" : "✘ Indisponível");
        }
    }

    // ─────────────────────────────────────────────
    //  MODEL: ItemPedido
    // ─────────────────────────────────────────────

    static class ItemPedido {
        private final Alimento alimento;
        private int quantidade;
        private String observacao;

        public ItemPedido(Alimento alimento, int quantidade, String observacao) {
            this.alimento   = alimento;
            this.quantidade = quantidade;
            this.observacao = observacao;
        }

        public Alimento getAlimento()         { return alimento; }
        public int getQuantidade()            { return quantidade; }
        public void setQuantidade(int q)      { this.quantidade = q; }
        public String getObservacao()         { return observacao; }
        public double getSubtotal()           { return alimento.getPreco() * quantidade; }

        @Override
        public String toString() {
            String obs = (observacao != null && !observacao.isBlank())
                ? "  [Obs: " + observacao + "]" : "";
            return String.format("  %-25s x%d  R$ %6.2f%s",
                alimento.getNome(), quantidade, getSubtotal(), obs);
        }
    }

    // ─────────────────────────────────────────────
    //  MODEL: Pedido
    // ─────────────────────────────────────────────

    static class Pedido {
        private static final AtomicInteger contador = new AtomicInteger(1);
        private final int id;
        private final String cliente;
        private final String mesa;
        private final List<ItemPedido> itens;
        private StatusPedido status;
        private final LocalDateTime criadoEm;
        private LocalDateTime atualizadoEm;
        private String observacaoCozinha;
        private boolean pago;

        public Pedido(String cliente, String mesa) {
            this.id           = contador.getAndIncrement();
            this.cliente      = cliente;
            this.mesa         = mesa;
            this.itens        = new ArrayList<>();
            this.status       = StatusPedido.AGUARDANDO;
            this.criadoEm     = LocalDateTime.now();
            this.atualizadoEm = LocalDateTime.now();
            this.pago         = false;
        }

        public void adicionarItem(ItemPedido item) { itens.add(item); }

        public double calcularTotal() {
            return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
        }

        public void setStatus(StatusPedido s) {
            this.status = s;
            this.atualizadoEm = LocalDateTime.now();
        }

        // Getters
        public int getId()                          { return id; }
        public String getCliente()                  { return cliente; }
        public String getMesa()                     { return mesa; }
        public List<ItemPedido> getItens()          { return Collections.unmodifiableList(itens); }
        public StatusPedido getStatus()             { return status; }
        public LocalDateTime getCriadoEm()          { return criadoEm; }
        public LocalDateTime getAtualizadoEm()      { return atualizadoEm; }
        public String getObservacaoCozinha()        { return observacaoCozinha; }
        public void setObservacaoCozinha(String o)  { this.observacaoCozinha = o; this.atualizadoEm = LocalDateTime.now(); }
        public boolean isPago()                     { return pago; }
        public void setPago(boolean p)              { this.pago = p; }
    }

    // ─────────────────────────────────────────────
    //  MODEL: Pagamento
    // ─────────────────────────────────────────────

    static class Pagamento {
        private static final AtomicInteger contador = new AtomicInteger(1);
        private final int id;
        private final Pedido pedido;
        private final FormaPagamento forma;
        private final double valorPago;
        private final double troco;
        private final LocalDateTime realizadoEm;

        public Pagamento(Pedido pedido, FormaPagamento forma, double valorPago) {
            this.id          = contador.getAndIncrement();
            this.pedido      = pedido;
            this.forma       = forma;
            this.valorPago   = valorPago;
            this.troco       = Math.max(0, valorPago - pedido.calcularTotal());
            this.realizadoEm = LocalDateTime.now();
        }

        public int getId()                   { return id; }
        public Pedido getPedido()            { return pedido; }
        public FormaPagamento getForma()     { return forma; }
        public double getValorPago()         { return valorPago; }
        public double getTroco()             { return troco; }
        public LocalDateTime getRealizadoEm(){ return realizadoEm; }
    }

    // ─────────────────────────────────────────────
    //  SERVICE: Cardápio
    // ─────────────────────────────────────────────

    static class CardapioService {
        private final Map<Integer, Alimento> cardapio = new LinkedHashMap<>();

        public Alimento cadastrar(String nome, double preco, Categoria cat, String desc) {
            Alimento a = new Alimento(nome, preco, cat, desc);
            cardapio.put(a.getId(), a);
            return a;
        }

        public Optional<Alimento> buscarPorId(int id) {
            return Optional.ofNullable(cardapio.get(id));
        }

        public List<Alimento> listarTodos() {
            return new ArrayList<>(cardapio.values());
        }

        public List<Alimento> listarDisponiveis() {
            return cardapio.values().stream()
                .filter(Alimento::isDisponivel)
                .collect(Collectors.toList());
        }

        public List<Alimento> listarPorCategoria(Categoria cat) {
            return cardapio.values().stream()
                .filter(a -> a.getCategoria() == cat && a.isDisponivel())
                .collect(Collectors.toList());
        }

        public boolean atualizar(int id, String nome, Double preco, Categoria cat, String desc, Boolean disp) {
            Alimento a = cardapio.get(id);
            if (a == null) return false;
            if (nome  != null && !nome.isBlank()) a.setNome(nome);
            if (preco != null && preco > 0)       a.setPreco(preco);
            if (cat   != null)                    a.setCategoria(cat);
            if (desc  != null && !desc.isBlank()) a.setDescricao(desc);
            if (disp  != null)                    a.setDisponivel(disp);
            return true;
        }

        public void popularDadosDemo() {
            cadastrar("Bruschetta",            18.00, Categoria.ENTRADA,         "Pão italiano com tomate e manjericão");
            cadastrar("Carpaccio",             32.00, Categoria.ENTRADA,         "Carne bovina fatiada com alcaparras");
            cadastrar("Filé à Parmegiana",     58.00, Categoria.PRATO_PRINCIPAL, "Filé empanado com molho de tomate e queijo");
            cadastrar("Risoto de Camarão",     72.00, Categoria.PRATO_PRINCIPAL, "Risoto cremoso com camarões grelhados");
            cadastrar("Massa Carbonara",       48.00, Categoria.PRATO_PRINCIPAL, "Espaguete com ovos, queijo e pancetta");
            cadastrar("Salmão Grelhado",       65.00, Categoria.PRATO_PRINCIPAL, "Salmão com legumes salteados");
            cadastrar("Coca-Cola 350ml",        8.00, Categoria.BEBIDA,          "Refrigerante gelado");
            cadastrar("Suco de Laranja",       12.00, Categoria.BEBIDA,          "Suco natural 500ml");
            cadastrar("Água Mineral",           5.00, Categoria.BEBIDA,          "Água sem gás 500ml");
            cadastrar("Vinho Taça",            22.00, Categoria.BEBIDA,          "Vinho tinto ou branco da casa");
            cadastrar("Batata Frita",          22.00, Categoria.ACOMPANHAMENTO,  "Porção de batata frita crocante");
            cadastrar("Arroz e Feijão",        14.00, Categoria.ACOMPANHAMENTO,  "Arroz branco com feijão temperado");
            cadastrar("Petit Gâteau",          24.00, Categoria.SOBREMESA,       "Bolo quente com sorvete de baunilha");
            cadastrar("Tiramisu",              26.00, Categoria.SOBREMESA,       "Sobremesa italiana clássica");
            cadastrar("Pudim de Leite",        18.00, Categoria.SOBREMESA,       "Pudim caseiro com calda de caramelo");
        }
    }

    // ─────────────────────────────────────────────
    //  SERVICE: Pedidos
    // ─────────────────────────────────────────────

    static class PedidoService {
        private final Map<Integer, Pedido>    pedidos    = new LinkedHashMap<>();
        private final List<Pagamento>         pagamentos = new ArrayList<>();
        private final CozinhaService          cozinha;

        public PedidoService(CozinhaService cozinha) { this.cozinha = cozinha; }

        public Pedido criar(String cliente, String mesa) {
            Pedido p = new Pedido(cliente, mesa);
            pedidos.put(p.getId(), p);
            return p;
        }

        public boolean adicionarItem(int pedidoId, Alimento alimento, int qtd, String obs) {
            Pedido p = pedidos.get(pedidoId);
            if (p == null || p.getStatus() == StatusPedido.CANCELADO) return false;
            p.adicionarItem(new ItemPedido(alimento, qtd, obs));
            return true;
        }

        public boolean enviarParaCozinha(int pedidoId) {
            Pedido p = pedidos.get(pedidoId);
            if (p == null || p.getItens().isEmpty()) return false;
            if (p.getStatus() != StatusPedido.AGUARDANDO) return false;
            p.setStatus(StatusPedido.ENVIADO_COZINHA);
            cozinha.receberPedido(p);
            return true;
        }

        public boolean atualizarStatus(int pedidoId, StatusPedido novoStatus) {
            Pedido p = pedidos.get(pedidoId);
            if (p == null) return false;
            p.setStatus(novoStatus);
            return true;
        }

        public Optional<Pedido> buscarPorId(int id) { return Optional.ofNullable(pedidos.get(id)); }

        public List<Pedido> listarTodos() { return new ArrayList<>(pedidos.values()); }

        public List<Pedido> listarPorStatus(StatusPedido status) {
            return pedidos.values().stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
        }

        public Pagamento processarPagamento(int pedidoId, FormaPagamento forma, double valorPago) {
            Pedido p = pedidos.get(pedidoId);
            if (p == null || p.isPago()) return null;
            if (valorPago < p.calcularTotal()) return null;
            Pagamento pg = new Pagamento(p, forma, valorPago);
            pagamentos.add(pg);
            p.setPago(true);
            p.setStatus(StatusPedido.ENTREGUE);
            return pg;
        }

        public List<Pagamento> getPagamentos() { return Collections.unmodifiableList(pagamentos); }

        public double calcularFaturamentoDia() {
            return pagamentos.stream().mapToDouble(pg -> pg.getPedido().calcularTotal()).sum();
        }
    }

    // ─────────────────────────────────────────────
    //  SERVICE: Cozinha
    // ─────────────────────────────────────────────

    static class CozinhaService {
        private final Queue<Pedido> fila = new ConcurrentLinkedQueue<>();

        public void receberPedido(Pedido pedido) {
            fila.offer(pedido);
            System.out.println("\n  🔔 [COZINHA] Novo pedido recebido: Pedido #" + pedido.getId()
                + " - Mesa " + pedido.getMesa());
        }

        public List<Pedido> verFila() {
            return new ArrayList<>(fila);
        }

        public boolean iniciarPreparo(int pedidoId) {
            for (Pedido p : fila) {
                if (p.getId() == pedidoId && p.getStatus() == StatusPedido.ENVIADO_COZINHA) {
                    p.setStatus(StatusPedido.EM_PREPARO);
                    System.out.println("\n  🔥 [COZINHA] Iniciando preparo do Pedido #" + pedidoId);
                    return true;
                }
            }
            return false;
        }

        public boolean marcarPronto(int pedidoId, String observacao) {
            for (Pedido p : fila) {
                if (p.getId() == pedidoId && p.getStatus() == StatusPedido.EM_PREPARO) {
                    p.setStatus(StatusPedido.PRONTO);
                    if (observacao != null && !observacao.isBlank())
                        p.setObservacaoCozinha(observacao);
                    fila.remove(p);
                    System.out.println("\n  ✅ [COZINHA] Pedido #" + pedidoId + " está PRONTO para entrega!");
                    return true;
                }
            }
            return false;
        }
    }

    // ─────────────────────────────────────────────
    //  UTIL: Impressão / Recibo
    // ─────────────────────────────────────────────

    static class Impressora {
        private static final String SEP   = "═".repeat(55);
        private static final String SEP_M = "─".repeat(55);
        private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        static void cabecalho(String titulo) {
            System.out.println("\n" + SEP);
            System.out.printf("  %s%n", titulo.toUpperCase());
            System.out.println(SEP);
        }

        static void imprimirCardapio(List<Alimento> alimentos) {
            cabecalho("📋 Cardápio");
            Categoria atual = null;
            for (Alimento a : alimentos) {
                if (a.getCategoria() != atual) {
                    atual = a.getCategoria();
                    System.out.println("\n  " + atual.getDescricao());
                    System.out.println("  " + SEP_M);
                }
                System.out.println("  " + a);
            }
            System.out.println(SEP);
        }

        static void imprimirPedido(Pedido p) {
            cabecalho("🧾 Pedido #" + p.getId());
            System.out.printf("  Cliente : %s%n", p.getCliente());
            System.out.printf("  Mesa    : %s%n", p.getMesa());
            System.out.printf("  Status  : %s%n", p.getStatus().getDescricao());
            System.out.printf("  Criado  : %s%n", p.getCriadoEm().format(FMT));
            System.out.printf("  Atualiz.: %s%n", p.getAtualizadoEm().format(FMT));
            if (p.getObservacaoCozinha() != null)
                System.out.printf("  Cozinha : %s%n", p.getObservacaoCozinha());
            System.out.println("  " + SEP_M);
            System.out.println("  ITENS:");
            p.getItens().forEach(i -> System.out.println(i));
            System.out.println("  " + SEP_M);
            System.out.printf("  TOTAL   :                        R$ %6.2f%n", p.calcularTotal());
            System.out.printf("  Pago    : %s%n", p.isPago() ? "✅ Sim" : "❌ Não");
            System.out.println(SEP);
        }

        static void imprimirRecibo(Pagamento pg) {
            Pedido p = pg.getPedido();
            System.out.println("\n");
            System.out.println("  " + SEP);
            System.out.println("       🍴  RESTAURANTE BELLA VITA  🍴");
            System.out.println("  " + SEP_M);
            System.out.printf("  Recibo Nº  : #%04d%n", pg.getId());
            System.out.printf("  Pedido Nº  : #%04d%n", p.getId());
            System.out.printf("  Data/Hora  : %s%n", pg.getRealizadoEm().format(FMT));
            System.out.printf("  Cliente    : %s%n", p.getCliente());
            System.out.printf("  Mesa       : %s%n", p.getMesa());
            System.out.println("  " + SEP_M);
            System.out.println("  ITENS:");
            p.getItens().forEach(i -> System.out.println(i));
            System.out.println("  " + SEP_M);
            System.out.printf("  SUBTOTAL   :                    R$ %7.2f%n", p.calcularTotal());
            System.out.printf("  FORMA PAG. : %s%n", pg.getForma().getDescricao());
            System.out.printf("  VALOR PAGO :                    R$ %7.2f%n", pg.getValorPago());
            if (pg.getTroco() > 0)
                System.out.printf("  TROCO      :                    R$ %7.2f%n", pg.getTroco());
            System.out.println("  " + SEP_M);
            System.out.println("       Obrigado pela preferência! 😊");
            System.out.println("  " + SEP);
        }

        static void imprimirFilaCozinha(List<Pedido> fila) {
            cabecalho("👨‍🍳 Fila da Cozinha");
            if (fila.isEmpty()) {
                System.out.println("  Nenhum pedido na fila.\n");
                return;
            }
            for (Pedido p : fila) {
                System.out.printf("  Pedido #%d | Mesa %-5s | %s%n",
                    p.getId(), p.getMesa(), p.getStatus().getDescricao());
                p.getItens().forEach(i ->
                    System.out.printf("    - %-25s x%d%n", i.getAlimento().getNome(), i.getQuantidade()));
                System.out.println("  " + SEP_M);
            }
            System.out.println(SEP);
        }

        static void imprimirListaPedidos(List<Pedido> pedidos) {
            cabecalho("📦 Todos os Pedidos");
            if (pedidos.isEmpty()) {
                System.out.println("  Nenhum pedido cadastrado.\n");
                return;
            }
            System.out.printf("  %-5s %-18s %-8s %-28s %-8s%n",
                "#", "Cliente", "Mesa", "Status", "Total");
            System.out.println("  " + SEP_M);
            for (Pedido p : pedidos) {
                System.out.printf("  %-5d %-18s %-8s %-28s R$%6.2f%s%n",
                    p.getId(), p.getCliente(), p.getMesa(),
                    p.getStatus().getDescricao(), p.calcularTotal(),
                    p.isPago() ? " ✅" : "");
            }
            System.out.println(SEP);
        }
    }

    // ─────────────────────────────────────────────
    //  MENU INTERATIVO (Console)
    // ─────────────────────────────────────────────

    static class MenuConsole {
        private final Scanner          sc      = new Scanner(System.in);
        private final CardapioService  cardapio;
        private final CozinhaService   cozinha;
        private final PedidoService    pedidos;

        MenuConsole(CardapioService cardapio, CozinhaService cozinha, PedidoService pedidos) {
            this.cardapio = cardapio;
            this.cozinha  = cozinha;
            this.pedidos  = pedidos;
        }

        void iniciar() {
            System.out.println("\n  🍴 Bem-vindo ao Sistema do Restaurante Bella Vita 🍴");
            boolean rodando = true;
            while (rodando) {
                rodando = exibirMenuPrincipal();
            }
            System.out.println("\n  Até logo! 👋\n");
        }

        private boolean exibirMenuPrincipal() {
            System.out.println("\n══════════════════════════════════════");
            System.out.println("  MENU PRINCIPAL");
            System.out.println("══════════════════════════════════════");
            System.out.println("  [1] Gerenciar Cardápio");
            System.out.println("  [2] Gerenciar Pedidos");
            System.out.println("  [3] Painel da Cozinha");
            System.out.println("  [4] Pagamentos e Recibos");
            System.out.println("  [5] Relatório do Dia");
            System.out.println("  [0] Sair");
            System.out.print("  Opção: ");
            switch (lerInt()) {
                case 1 -> menuCardapio();
                case 2 -> menuPedidos();
                case 3 -> menuCozinha();
                case 4 -> menuPagamentos();
                case 5 -> menuRelatorio();
                case 0 -> { return false; }
                default -> System.out.println("  ❌ Opção inválida.");
            }
            return true;
        }

        // ── Cardápio ──────────────────────────────

        private void menuCardapio() {
            System.out.println("\n── CARDÁPIO ────────────────────────────");
            System.out.println("  [1] Ver cardápio completo");
            System.out.println("  [2] Ver por categoria");
            System.out.println("  [3] Cadastrar alimento");
            System.out.println("  [4] Editar alimento");
            System.out.println("  [0] Voltar");
            System.out.print("  Opção: ");
            switch (lerInt()) {
                case 1 -> Impressora.imprimirCardapio(cardapio.listarTodos());
                case 2 -> menuCardapioCategoria();
                case 3 -> cadastrarAlimento();
                case 4 -> editarAlimento();
                case 0 -> {}
                default -> System.out.println("  ❌ Opção inválida.");
            }
        }

        private void menuCardapioCategoria() {
            System.out.println("\n  Categorias:");
            Categoria[] cats = Categoria.values();
            for (int i = 0; i < cats.length; i++)
                System.out.printf("  [%d] %s%n", i + 1, cats[i].getDescricao());
            System.out.print("  Categoria: ");
            int op = lerInt();
            if (op >= 1 && op <= cats.length)
                Impressora.imprimirCardapio(cardapio.listarPorCategoria(cats[op - 1]));
        }

        private void cadastrarAlimento() {
            System.out.print("\n  Nome do alimento: ");
            String nome = sc.nextLine().trim();
            System.out.print("  Preço (R$): ");
            double preco = lerDouble();
            System.out.println("  Categoria:");
            Categoria[] cats = Categoria.values();
            for (int i = 0; i < cats.length; i++)
                System.out.printf("  [%d] %s%n", i + 1, cats[i].getDescricao());
            System.out.print("  Escolha: ");
            int ci = lerInt();
            Categoria cat = (ci >= 1 && ci <= cats.length) ? cats[ci - 1] : Categoria.PRATO_PRINCIPAL;
            System.out.print("  Descrição: ");
            String desc = sc.nextLine().trim();
            Alimento a = cardapio.cadastrar(nome, preco, cat, desc);
            System.out.println("  ✅ Alimento cadastrado: " + a);
        }

        private void editarAlimento() {
            Impressora.imprimirCardapio(cardapio.listarTodos());
            System.out.print("  ID do alimento a editar: ");
            int id = lerInt();
            cardapio.buscarPorId(id).ifPresentOrElse(a -> {
                System.out.println("  Editando: " + a);
                System.out.print("  Novo nome (Enter para manter): ");
                String nome = sc.nextLine().trim();
                System.out.print("  Novo preço (0 para manter): ");
                double preco = lerDouble();
                System.out.print("  Disponível? (s/n, Enter para manter): ");
                String disp = sc.nextLine().trim().toLowerCase();
                Boolean dispBool = disp.equals("s") ? true : disp.equals("n") ? false : null;
                cardapio.atualizar(id,
                    nome.isBlank() ? null : nome,
                    preco > 0 ? preco : null, null, null, dispBool);
                System.out.println("  ✅ Alimento atualizado.");
            }, () -> System.out.println("  ❌ Alimento não encontrado."));
        }

        // ── Pedidos ───────────────────────────────

        private void menuPedidos() {
            System.out.println("\n── PEDIDOS ──────────────────────────────");
            System.out.println("  [1] Criar novo pedido");
            System.out.println("  [2] Ver todos os pedidos");
            System.out.println("  [3] Ver detalhes de um pedido");
            System.out.println("  [4] Atualizar status de pedido");
            System.out.println("  [5] Enviar pedido para cozinha");
            System.out.println("  [6] Ver pedidos por status");
            System.out.println("  [0] Voltar");
            System.out.print("  Opção: ");
            switch (lerInt()) {
                case 1 -> criarPedido();
                case 2 -> Impressora.imprimirListaPedidos(pedidos.listarTodos());
                case 3 -> verDetalhesPedido();
                case 4 -> atualizarStatusPedido();
                case 5 -> enviarParaCozinha();
                case 6 -> filtrarPedidosPorStatus();
                case 0 -> {}
                default -> System.out.println("  ❌ Opção inválida.");
            }
        }

        private void criarPedido() {
            System.out.print("\n  Nome do cliente: ");
            String cliente = sc.nextLine().trim();
            System.out.print("  Mesa: ");
            String mesa = sc.nextLine().trim();
            Pedido pedido = pedidos.criar(cliente, mesa);
            System.out.println("  ✅ Pedido #" + pedido.getId() + " criado.");

            boolean adicionando = true;
            while (adicionando) {
                Impressora.imprimirCardapio(cardapio.listarDisponiveis());
                System.out.print("  ID do alimento (0 para finalizar): ");
                int aid = lerInt();
                if (aid == 0) { adicionando = false; continue; }
                cardapio.buscarPorId(aid).ifPresentOrElse(a -> {
                    System.out.print("  Quantidade: ");
                    int qtd = lerInt();
                    System.out.print("  Observação (Enter para pular): ");
                    String obs = sc.nextLine().trim();
                    pedidos.adicionarItem(pedido.getId(), a, qtd, obs);
                    System.out.println("  ✅ Item adicionado: " + a.getNome() + " x" + qtd);
                }, () -> System.out.println("  ❌ Alimento não encontrado."));
            }
            Impressora.imprimirPedido(pedido);

            System.out.print("  Enviar para cozinha agora? (s/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                if (pedidos.enviarParaCozinha(pedido.getId()))
                    System.out.println("  ✅ Pedido enviado para a cozinha!");
                else System.out.println("  ❌ Não foi possível enviar (pedido vazio?).");
            }
        }

        private void verDetalhesPedido() {
            System.out.print("\n  ID do pedido: ");
            int id = lerInt();
            pedidos.buscarPorId(id)
                .ifPresentOrElse(Impressora::imprimirPedido,
                    () -> System.out.println("  ❌ Pedido não encontrado."));
        }

        private void atualizarStatusPedido() {
            System.out.print("\n  ID do pedido: ");
            int id = lerInt();
            pedidos.buscarPorId(id).ifPresentOrElse(p -> {
                System.out.println("  Status atual: " + p.getStatus().getDescricao());
                System.out.println("  Novo status:");
                StatusPedido[] statuses = StatusPedido.values();
                for (int i = 0; i < statuses.length; i++)
                    System.out.printf("  [%d] %s%n", i + 1, statuses[i].getDescricao());
                System.out.print("  Escolha: ");
                int op = lerInt();
                if (op >= 1 && op <= statuses.length) {
                    pedidos.atualizarStatus(id, statuses[op - 1]);
                    System.out.println("  ✅ Status atualizado.");
                }
            }, () -> System.out.println("  ❌ Pedido não encontrado."));
        }

        private void enviarParaCozinha() {
            System.out.print("\n  ID do pedido para enviar: ");
            int id = lerInt();
            if (pedidos.enviarParaCozinha(id))
                System.out.println("  ✅ Pedido enviado para a cozinha!");
            else System.out.println("  ❌ Não foi possível enviar. Verifique se o pedido existe, tem itens e está em 'Aguardando'.");
        }

        private void filtrarPedidosPorStatus() {
            System.out.println("\n  Status:");
            StatusPedido[] statuses = StatusPedido.values();
            for (int i = 0; i < statuses.length; i++)
                System.out.printf("  [%d] %s%n", i + 1, statuses[i].getDescricao());
            System.out.print("  Escolha: ");
            int op = lerInt();
            if (op >= 1 && op <= statuses.length)
                Impressora.imprimirListaPedidos(pedidos.listarPorStatus(statuses[op - 1]));
        }

        // ── Cozinha ───────────────────────────────

        private void menuCozinha() {
            System.out.println("\n── COZINHA ──────────────────────────────");
            System.out.println("  [1] Ver fila da cozinha");
            System.out.println("  [2] Iniciar preparo de pedido");
            System.out.println("  [3] Marcar pedido como pronto");
            System.out.println("  [0] Voltar");
            System.out.print("  Opção: ");
            switch (lerInt()) {
                case 1 -> Impressora.imprimirFilaCozinha(cozinha.verFila());
                case 2 -> {
                    Impressora.imprimirFilaCozinha(cozinha.verFila());
                    System.out.print("  ID do pedido: ");
                    int id = lerInt();
                    System.out.println(cozinha.iniciarPreparo(id)
                        ? "  ✅ Preparo iniciado."
                        : "  ❌ Não foi possível iniciar preparo.");
                }
                case 3 -> {
                    Impressora.imprimirFilaCozinha(cozinha.verFila());
                    System.out.print("  ID do pedido pronto: ");
                    int id = lerInt();
                    System.out.print("  Observação para o salão (Enter para pular): ");
                    String obs = sc.nextLine().trim();
                    System.out.println(cozinha.marcarPronto(id, obs)
                        ? "  ✅ Pedido marcado como pronto!"
                        : "  ❌ Não foi possível marcar. Pedido em preparo?");
                }
                case 0 -> {}
                default -> System.out.println("  ❌ Opção inválida.");
            }
        }

        // ── Pagamentos ────────────────────────────

        private void menuPagamentos() {
            System.out.println("\n── PAGAMENTOS ───────────────────────────");
            System.out.println("  [1] Processar pagamento");
            System.out.println("  [2] Ver histórico de pagamentos");
            System.out.println("  [0] Voltar");
            System.out.print("  Opção: ");
            switch (lerInt()) {
                case 1 -> processarPagamento();
                case 2 -> verHistoricoPagamentos();
                case 0 -> {}
                default -> System.out.println("  ❌ Opção inválida.");
            }
        }

        private void processarPagamento() {
            System.out.print("\n  ID do pedido: ");
            int id = lerInt();
            pedidos.buscarPorId(id).ifPresentOrElse(p -> {
                if (p.isPago()) { System.out.println("  ❌ Pedido já pago."); return; }
                if (p.getItens().isEmpty()) { System.out.println("  ❌ Pedido sem itens."); return; }
                Impressora.imprimirPedido(p);
                System.out.printf("  Total a pagar: R$ %.2f%n", p.calcularTotal());
                System.out.println("  Forma de pagamento:");
                FormaPagamento[] formas = FormaPagamento.values();
                for (int i = 0; i < formas.length; i++)
                    System.out.printf("  [%d] %s%n", i + 1, formas[i].getDescricao());
                System.out.print("  Escolha: ");
                int fi = lerInt();
                FormaPagamento forma = (fi >= 1 && fi <= formas.length)
                    ? formas[fi - 1] : FormaPagamento.DINHEIRO;
                double valorPago = p.calcularTotal();
                if (forma == FormaPagamento.DINHEIRO) {
                    System.out.print("  Valor recebido: R$ ");
                    valorPago = lerDouble();
                    if (valorPago < p.calcularTotal()) {
                        System.out.printf("  ❌ Valor insuficiente. Total: R$ %.2f%n", p.calcularTotal());
                        return;
                    }
                }
                Pagamento pg = pedidos.processarPagamento(id, forma, valorPago);
                if (pg != null) Impressora.imprimirRecibo(pg);
                else System.out.println("  ❌ Erro ao processar pagamento.");
            }, () -> System.out.println("  ❌ Pedido não encontrado."));
        }

        private void verHistoricoPagamentos() {
            List<Pagamento> lista = pedidos.getPagamentos();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            Impressora.cabecalho("💰 Histórico de Pagamentos");
            if (lista.isEmpty()) { System.out.println("  Nenhum pagamento registrado.\n"); return; }
            System.out.printf("  %-6s %-6s %-18s %-20s %s%n",
                "Rec#", "Ped#", "Data/Hora", "Forma", "Valor");
            System.out.println("  " + "─".repeat(55));
            for (Pagamento pg : lista) {
                System.out.printf("  %-6d %-6d %-18s %-20s R$ %6.2f%n",
                    pg.getId(), pg.getPedido().getId(),
                    pg.getRealizadoEm().format(fmt),
                    pg.getForma().getDescricao(),
                    pg.getPedido().calcularTotal());
            }
            System.out.println("═".repeat(55));
        }

        // ── Relatório ─────────────────────────────

        private void menuRelatorio() {
            Impressora.cabecalho("📊 Relatório do Dia");
            List<Pedido> todos = pedidos.listarTodos();
            long totalPedidos  = todos.size();
            long pagos         = todos.stream().filter(Pedido::isPago).count();
            long pendentes     = todos.stream().filter(p -> !p.isPago()).count();
            double faturamento = pedidos.calcularFaturamentoDia();

            System.out.printf("  Total de pedidos    : %d%n", totalPedidos);
            System.out.printf("  Pedidos pagos       : %d%n", pagos);
            System.out.printf("  Pedidos pendentes   : %d%n", pendentes);
            System.out.printf("  Faturamento total   : R$ %.2f%n", faturamento);
            System.out.println("─".repeat(55));
            System.out.println("  Por status:");
            for (StatusPedido s : StatusPedido.values()) {
                long c = todos.stream().filter(p -> p.getStatus() == s).count();
                if (c > 0) System.out.printf("    %s: %d%n", s.getDescricao(), c);
            }
            System.out.println("═".repeat(55));
        }

        // ── Helpers de leitura ────────────────────

        private int lerInt() {
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) { return -1; }
        }

        private double lerDouble() {
            try {
                String line = sc.nextLine().trim().replace(",", ".");
                return Double.parseDouble(line);
            } catch (NumberFormatException e) { return 0; }
        }
    }

    // ─────────────────────────────────────────────
    //  DEMO automático (sem Scanner)
    // ─────────────────────────────────────────────

    static void executarDemo(CardapioService cardapio, CozinhaService cozinha, PedidoService pedidos) {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║   🍴  DEMO AUTOMÁTICO — RESTAURANTE BELLA VITA  🍴   ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        // 1) Cardápio
        Impressora.imprimirCardapio(cardapio.listarTodos());

        // 2) Pedido 1 — Mesa 5
        Pedido p1 = pedidos.criar("João Silva", "5");
        cardapio.buscarPorId(3).ifPresent(a -> pedidos.adicionarItem(p1.getId(), a, 2, "Sem cebola"));
        cardapio.buscarPorId(9).ifPresent(a -> pedidos.adicionarItem(p1.getId(), a, 2, ""));
        cardapio.buscarPorId(13).ifPresent(a -> pedidos.adicionarItem(p1.getId(), a, 1, "Bem quente"));
        System.out.println("\n✅ Pedido #" + p1.getId() + " criado.");
        Impressora.imprimirPedido(p1);

        // 3) Pedido 2 — Mesa 3
        Pedido p2 = pedidos.criar("Maria Oliveira", "3");
        cardapio.buscarPorId(4).ifPresent(a -> pedidos.adicionarItem(p2.getId(), a, 1, ""));
        cardapio.buscarPorId(10).ifPresent(a -> pedidos.adicionarItem(p2.getId(), a, 2, "Vinho tinto"));
        cardapio.buscarPorId(14).ifPresent(a -> pedidos.adicionarItem(p2.getId(), a, 2, ""));
        Impressora.imprimirPedido(p2);

        // 4) Enviar para cozinha
        pedidos.enviarParaCozinha(p1.getId());
        pedidos.enviarParaCozinha(p2.getId());
        Impressora.imprimirFilaCozinha(cozinha.verFila());

        // 5) Cozinha processa
        cozinha.iniciarPreparo(p1.getId());
        cozinha.iniciarPreparo(p2.getId());
        cozinha.marcarPronto(p1.getId(), "Filé no ponto, muito bom!");
        cozinha.marcarPronto(p2.getId(), "Risoto cremoso conforme solicitado.");

        // 6) Pagamentos
        System.out.println("\n");
        Pagamento pg1 = pedidos.processarPagamento(p1.getId(), FormaPagamento.CARTAO_CREDITO, p1.calcularTotal());
        if (pg1 != null) Impressora.imprimirRecibo(pg1);

        Pagamento pg2 = pedidos.processarPagamento(p2.getId(), FormaPagamento.DINHEIRO, 200.00);
        if (pg2 != null) Impressora.imprimirRecibo(pg2);

        // 7) Listagem final
        Impressora.imprimirListaPedidos(pedidos.listarTodos());

        // 8) Relatório
        Impressora.cabecalho("📊 Relatório Final do Demo");
        List<Pedido> todos = pedidos.listarTodos();
        System.out.printf("  Pedidos criados   : %d%n", todos.size());
        System.out.printf("  Pedidos pagos     : %d%n", todos.stream().filter(Pedido::isPago).count());
        System.out.printf("  Faturamento total : R$ %.2f%n", pedidos.calcularFaturamentoDia());
        System.out.println("═".repeat(55));
    }

    // ─────────────────────────────────────────────
    //  MAIN
    // ─────────────────────────────────────────────

    public static void main(String[] args) {
        CardapioService cardapio = new CardapioService();
        CozinhaService  cozinha  = new CozinhaService();
        PedidoService   pedidos  = new PedidoService(cozinha);

        cardapio.popularDadosDemo();

        // Verifica se deve rodar demo ou modo interativo
        boolean modoDemo = args.length > 0 && args[0].equalsIgnoreCase("--demo");

        if (modoDemo) {
            executarDemo(cardapio, cozinha, pedidos);
        } else {
            new MenuConsole(cardapio, cozinha, pedidos).iniciar();
        }
    }
}
