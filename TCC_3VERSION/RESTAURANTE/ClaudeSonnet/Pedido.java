import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contadorId = 1;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private int id;
    private String nomeCliente;
    private int numeraMesa;
    private List<ItemPedido> itens;
    private StatusPedido status;
    private LocalDateTime horaCriacao;
    private LocalDateTime horaAtualizacao;
    private String observacaoGeral;
    private boolean pago;
    private String formaPagamento;

    public Pedido(String nomeCliente, int numeraMesa, String observacaoGeral) {
        this.id = contadorId++;
        this.nomeCliente = nomeCliente;
        this.numeraMesa = numeraMesa;
        this.observacaoGeral = observacaoGeral;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.AGUARDANDO_CONFIRMACAO;
        this.horaCriacao = LocalDateTime.now();
        this.horaAtualizacao = LocalDateTime.now();
        this.pago = false;
        this.formaPagamento = null;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
        horaAtualizacao = LocalDateTime.now();
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
        this.horaAtualizacao = LocalDateTime.now();
    }

    public void registrarPagamento(String formaPagamento) {
        this.pago = true;
        this.formaPagamento = formaPagamento;
        this.horaAtualizacao = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getNomeCliente() { return nomeCliente; }
    public int getNumeraMesa() { return numeraMesa; }
    public List<ItemPedido> getItens() { return itens; }
    public StatusPedido getStatus() { return status; }
    public LocalDateTime getHoraCriacao() { return horaCriacao; }
    public LocalDateTime getHoraAtualizacao() { return horaAtualizacao; }
    public String getObservacaoGeral() { return observacaoGeral; }
    public boolean isPago() { return pago; }
    public String getFormaPagamento() { return formaPagamento; }

    public String resumo() {
        return String.format("Pedido #%03d | Mesa: %2d | Cliente: %-20s | Status: %-25s | Total: R$ %6.2f | %s",
                id, numeraMesa, nomeCliente, status.getDescricao(),
                calcularTotal(), pago ? "✓ PAGO (" + formaPagamento + ")" : "✗ Pendente");
    }

    public String gerarRecibo() {
        StringBuilder sb = new StringBuilder();
        String linha = "=".repeat(60);
        String linhaMeia = "-".repeat(60);

        sb.append("\n").append(linha).append("\n");
        sb.append("           🍽️  RESTAURANTE SISTEMA  🍽️\n");
        sb.append(linha).append("\n");
        sb.append(String.format("  Pedido Nº:   #%03d\n", id));
        sb.append(String.format("  Mesa:        %d\n", numeraMesa));
        sb.append(String.format("  Cliente:     %s\n", nomeCliente));
        sb.append(String.format("  Aberto em:   %s\n", horaCriacao.format(FORMATTER)));
        sb.append(String.format("  Fechado em:  %s\n", horaAtualizacao.format(FORMATTER)));
        if (observacaoGeral != null && !observacaoGeral.isBlank()) {
            sb.append(String.format("  Obs:         %s\n", observacaoGeral));
        }
        sb.append(linhaMeia).append("\n");
        sb.append(String.format("  %-25s %5s  %10s\n", "ITEM", "QTD", "SUBTOTAL"));
        sb.append(linhaMeia).append("\n");

        for (ItemPedido item : itens) {
            sb.append(String.format("  %-25s x%3d  R$ %6.2f\n",
                    item.getAlimento().getNome(),
                    item.getQuantidade(),
                    item.getSubtotal()));
            if (item.getObservacao() != null && !item.getObservacao().isBlank()) {
                sb.append(String.format("    └─ Obs: %s\n", item.getObservacao()));
            }
        }

        sb.append(linhaMeia).append("\n");
        sb.append(String.format("  %-32s R$ %6.2f\n", "TOTAL:", calcularTotal()));

        if (pago) {
            sb.append(linhaMeia).append("\n");
            sb.append(String.format("  Forma de Pagamento: %s\n", formaPagamento));
            sb.append("  Status: ✓ PAGO\n");
        } else {
            sb.append("  Status: ✗ PAGAMENTO PENDENTE\n");
        }

        sb.append(linha).append("\n");
        sb.append("        Obrigado pela preferência! ❤️\n");
        sb.append(linha).append("\n");

        return sb.toString();
    }
}
