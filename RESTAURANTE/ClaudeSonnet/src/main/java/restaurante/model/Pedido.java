package restaurante.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Pedido {
    private String id;
    private String numeroPedido;
    private String nomeCliente;
    private String mesa;
    private List<ItemPedido> itens;
    private StatusPedido status;
    private LocalDateTime dataHoraCriacao;
    private LocalDateTime dataHoraAtualizacao;
    private List<String> historico;
    private String observacaoGeral;
    private FormaPagamento formaPagamento;
    private boolean pago;
    private double valorPago;
    private String mensagemCozinha;

    private static int contadorPedido = 1;

    public Pedido(String nomeCliente, String mesa) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.numeroPedido = String.format("#%04d", contadorPedido++);
        this.nomeCliente = nomeCliente;
        this.mesa = mesa;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.AGUARDANDO_CONFIRMACAO;
        this.dataHoraCriacao = LocalDateTime.now();
        this.dataHoraAtualizacao = LocalDateTime.now();
        this.historico = new ArrayList<>();
        this.pago = false;
        this.historico.add(formatarHistorico("Pedido criado para " + nomeCliente + " - Mesa " + mesa));
    }

    private String formatarHistorico(String evento) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "[" + LocalDateTime.now().format(fmt) + "] " + evento;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
        historico.add(formatarHistorico("Item adicionado: " + item.getAlimento().getNome() + " x" + item.getQuantidade()));
        dataHoraAtualizacao = LocalDateTime.now();
    }

    public void removerItem(int index) {
        if (index >= 0 && index < itens.size()) {
            ItemPedido removido = itens.remove(index);
            historico.add(formatarHistorico("Item removido: " + removido.getAlimento().getNome()));
            dataHoraAtualizacao = LocalDateTime.now();
        }
    }

    public void atualizarStatus(StatusPedido novoStatus) {
        StatusPedido statusAnterior = this.status;
        this.status = novoStatus;
        this.dataHoraAtualizacao = LocalDateTime.now();
        historico.add(formatarHistorico("Status atualizado: " + statusAnterior.getDescricao() + " → " + novoStatus.getDescricao()));
    }

    public void adicionarMensagemCozinha(String mensagem) {
        this.mensagemCozinha = mensagem;
        historico.add(formatarHistorico("🍳 Cozinha: " + mensagem));
        dataHoraAtualizacao = LocalDateTime.now();
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public double calcularTroco(double valorPago) {
        return Math.max(0, valorPago - calcularTotal());
    }

    public void registrarPagamento(FormaPagamento forma, double valorPago) {
        this.formaPagamento = forma;
        this.valorPago = valorPago;
        this.pago = true;
        atualizarStatus(StatusPedido.PAGO);
        historico.add(formatarHistorico("Pagamento registrado: " + forma.getDescricao() + " - R$ " + String.format("%.2f", valorPago)));
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNumeroPedido() { return numeroPedido; }
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
    public String getMesa() { return mesa; }
    public void setMesa(String mesa) { this.mesa = mesa; }
    public List<ItemPedido> getItens() { return itens; }
    public StatusPedido getStatus() { return status; }
    public LocalDateTime getDataHoraCriacao() { return dataHoraCriacao; }
    public LocalDateTime getDataHoraAtualizacao() { return dataHoraAtualizacao; }
    public List<String> getHistorico() { return historico; }
    public String getObservacaoGeral() { return observacaoGeral; }
    public void setObservacaoGeral(String obs) { this.observacaoGeral = obs; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public boolean isPago() { return pago; }
    public double getValorPago() { return valorPago; }
    public String getMensagemCozinha() { return mensagemCozinha; }

    public String getResumo() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("%-6s | %-8s | %-20s | Mesa %-3s | %-30s | R$ %7.2f | %s",
                numeroPedido, id, nomeCliente, mesa, status.getDescricao(),
                calcularTotal(), dataHoraCriacao.format(fmt));
    }
}
