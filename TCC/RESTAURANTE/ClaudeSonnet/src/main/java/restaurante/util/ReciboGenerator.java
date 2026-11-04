package restaurante.util;

import restaurante.model.ItemPedido;
import restaurante.model.Pedido;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReciboGenerator {

    public static String gerarRecibo(Pedido pedido) {
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String linha = "─".repeat(48);
        String linhaDupla = "═".repeat(48);

        sb.append("\n");
        sb.append(linhaDupla).append("\n");
        sb.append(centralizar("🍴 RESTAURANTE SISTEMA 🍴", 48)).append("\n");
        sb.append(centralizar("CNPJ: 00.000.000/0001-00", 48)).append("\n");
        sb.append(centralizar("Rua das Delícias, 123 - Centro", 48)).append("\n");
        sb.append(centralizar("Tel: (31) 9999-9999", 48)).append("\n");
        sb.append(linhaDupla).append("\n");

        sb.append("\n");
        sb.append(String.format("  Pedido:  %-20s ID: %s\n", pedido.getNumeroPedido(), pedido.getId()));
        sb.append(String.format("  Cliente: %s\n", pedido.getNomeCliente()));
        sb.append(String.format("  Mesa:    %s\n", pedido.getMesa()));
        sb.append(String.format("  Data:    %s\n", pedido.getDataHoraCriacao().format(fmt)));
        sb.append("\n");
        sb.append(linha).append("\n");
        sb.append(String.format("  %-22s %5s  %10s\n", "ITEM", "QTD", "SUBTOTAL"));
        sb.append(linha).append("\n");

        List<ItemPedido> itens = pedido.getItens();
        for (ItemPedido item : itens) {
            sb.append(String.format("  %-22s x%-4d R$ %7.2f\n",
                    truncar(item.getAlimento().getNome(), 22),
                    item.getQuantidade(),
                    item.getSubtotal()));
            if (item.getAlimento().getPreco() != item.getSubtotal() / item.getQuantidade()) {
                // mostrar preço unitário se relevante
            }
            sb.append(String.format("     (R$ %.2f/un.)\n", item.getAlimento().getPreco()));
            if (item.getObservacao() != null && !item.getObservacao().isEmpty()) {
                sb.append(String.format("     Obs: %s\n", item.getObservacao()));
            }
        }

        sb.append(linha).append("\n");
        double total = pedido.calcularTotal();
        sb.append(String.format("  %-28s R$ %7.2f\n", "TOTAL:", total));

        if (pedido.isPago()) {
            sb.append("\n");
            sb.append(linha).append("\n");
            sb.append(String.format("  Forma de Pagamento: %s\n", pedido.getFormaPagamento().getDescricao()));
            sb.append(String.format("  %-28s R$ %7.2f\n", "VALOR PAGO:", pedido.getValorPago()));
            double troco = pedido.calcularTroco(pedido.getValorPago());
            if (troco > 0) {
                sb.append(String.format("  %-28s R$ %7.2f\n", "TROCO:", troco));
            }
            sb.append("\n");
            sb.append(centralizar("✅ PAGAMENTO CONFIRMADO", 48)).append("\n");
        } else {
            sb.append("\n");
            sb.append(centralizar("⏳ AGUARDANDO PAGAMENTO", 48)).append("\n");
        }

        sb.append(linhaDupla).append("\n");
        sb.append(centralizar("Obrigado pela preferência!", 48)).append("\n");
        sb.append(centralizar("Volte sempre! 😊", 48)).append("\n");
        sb.append(linhaDupla).append("\n");

        return sb.toString();
    }

    public static String gerarReciboHistorico(Pedido pedido) {
        StringBuilder sb = new StringBuilder();
        sb.append(gerarRecibo(pedido));
        sb.append("\n  HISTÓRICO DO PEDIDO:\n");
        sb.append("─".repeat(48)).append("\n");
        for (String evento : pedido.getHistorico()) {
            sb.append("  ").append(evento).append("\n");
        }
        sb.append("═".repeat(48)).append("\n");
        return sb.toString();
    }

    private static String centralizar(String texto, int largura) {
        int espacos = Math.max(0, (largura - texto.length()) / 2);
        return " ".repeat(espacos) + texto;
    }

    private static String truncar(String texto, int max) {
        if (texto.length() <= max) return texto;
        return texto.substring(0, max - 3) + "...";
    }
}
