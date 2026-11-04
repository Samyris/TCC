import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pagamento {

    public static String gerarRecibo(Pedido pedido) {
        if (pedido.getStatus() != Pedido.Status.PRONTO) {
            return "Pedido #" + pedido.getId() + " ainda não está pronto para pagamento.";
        }

        StringBuilder sb = new StringBuilder();
        String linha = "================================\n";
        sb.append(linha);
        sb.append("         RECIBO DE PAGAMENTO\n");
        sb.append(linha);
        sb.append(String.format("Pedido : #%d\n", pedido.getId()));
        sb.append(String.format("Cliente: %s\n", pedido.getCliente()));
        sb.append(String.format("Data   : %s\n",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));
        sb.append(linha);
        pedido.getItens().forEach(i -> sb.append(i).append("\n"));
        sb.append(linha);
        sb.append(String.format("TOTAL  : R$ %.2f\n", pedido.getTotal()));
        sb.append(linha);

        pedido.setStatus(Pedido.Status.PAGO);
        return sb.toString();
    }
}
