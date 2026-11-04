import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

// --- Enums ---
enum StatusPedido {
    CRIADO, NA_COZINHA, PRONTO, PAGO
}

// --- Classes de Domínio ---
class ItemMenu {
    private String nome;
    private double preco;

    public ItemMenu(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return nome + " - R$ " + String.format("%.2f", preco);
    }
}

class Pedido {
    private static int contadorId = 1;
    private int id;
    private List<ItemMenu> itens;
    private StatusPedido status;

    public Pedido() {
        this.id = contadorId++;
        this.itens = new ArrayList<>();
        this.status = StatusPedido.CRIADO;
    }

    public void adicionarItem(ItemMenu item) {
        itens.add(item);
    }

    public int getId() { return id; }
    public List<ItemMenu> getItens() { return itens; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }

    public double calcularTotal() {
        double total = 0;
        for (ItemMenu item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Pedido #" + id + " | Status: " + status + " | Itens: " + itens.size() + " | Total: R$ " + String.format("%.2f", calcularTotal());
    }
}

// --- Classes de Gerenciamento ---
class Cardapio {
    private List<ItemMenu> itens = new ArrayList<>();

    public void cadastrarItem(String nome, double preco) {
        itens.add(new ItemMenu(nome, preco));
        System.out.println("✅ Item cadastrado com sucesso!");
    }

    public void exibirCardapio() {
        if (itens.isEmpty()) {
            System.out.println("O cardápio está vazio.");
            return;
        }
        System.out.println("\n--- CARDÁPIO ---");
        for (int i = 0; i < itens.size(); i++) {
            System.out.println((i + 1) + ". " + itens.get(i));
        }
    }

    public ItemMenu getItem(int index) {
        if (index >= 0 && index < itens.size()) {
            return itens.get(index);
        }
        return null;
    }
    
    public boolean isVazio() {
        return itens.isEmpty();
    }
}

class Cozinha {
    private Queue<Pedido> pedidosPendentes = new LinkedList<>();

    public void receberPedido(Pedido pedido) {
        pedido.setStatus(StatusPedido.NA_COZINHA);
        pedidosPendentes.add(pedido);
        System.out.println("🍳 Pedido #" + pedido.getId() + " enviado para a cozinha e está em preparo!");
    }

    public void exibirPedidosNaCozinha() {
        if (pedidosPendentes.isEmpty()) {
            System.out.println("Nenhum pedido na cozinha no momento.");
            return;
        }
        System.out.println("\n--- PEDIDOS NA COZINHA ---");
        for (Pedido p : pedidosPendentes) {
            System.out.println("Pedido #" + p.getId() + " - Itens: " + p.getItens().size());
        }
    }

    public void marcarComoPronto() {
        Pedido pedido = pedidosPendentes.poll();
        if (pedido != null) {
            pedido.setStatus(StatusPedido.PRONTO);
            System.out.println("🔔 ATENÇÃO: O Pedido #" + pedido.getId() + " está PRONTO para ser servido!");
        } else {
            System.out.println("A cozinha não tem pedidos pendentes.");
        }
    }
}

class Caixa {
    public void gerarReciboEPagar(Pedido pedido) {
        if (pedido.getStatus() == StatusPedido.PAGO) {
            System.out.println("Este pedido já foi pago.");
            return;
        }

        System.out.println("\n==================================");
        System.out.println("          RECIBO DE PAGAMENTO       ");
        System.out.println("==================================");
        System.out.println("Pedido #" + pedido.getId());
        System.out.println("----------------------------------");
        
        for (ItemMenu item : pedido.getItens()) {
            System.out.printf("%-20s R$ %.2f\n", item.getNome(), item.getPreco());
        }
        
        System.out.println("----------------------------------");
        System.out.printf("TOTAL A PAGAR:       R$ %.2f\n", pedido.calcularTotal());
        System.out.println("==================================");
        
        pedido.setStatus(StatusPedido.PAGO);
        System.out.println("💵 Pagamento processado com sucesso! Status atualizado para PAGO.");
    }
}

// --- Classe Principal (App) ---
public class SistemaRestaurante {
    private static List<Pedido> todosPedidos = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cardapio cardapio = new Cardapio();
        Cozinha cozinha = new Cozinha();
        Caixa caixa = new Caixa();

        // Adicionando itens iniciais para facilitar o teste
        cardapio.cadastrarItem("Hambúrguer Clássico", 25.50);
        cardapio.cadastrarItem("Batata Frita Média", 12.00);
        cardapio.cadastrarItem("Refrigerante Lata", 6.00);

        boolean executando = true;

        while (executando) {
            System.out.println("\n🍔 --- SISTEMA DE RESTAURANTE --- 🍔");
            System.out.println("1. Cadastrar novo alimento");
            System.out.println("2. Criar novo pedido");
            System.out.println("3. Visualizar todos os pedidos");
            System.out.println("4. Enviar pedido para a Cozinha");
            System.out.println("5. Cozinha: Informar que pedido está Pronto");
            System.out.println("6. Pagar pedido (Gerar Recibo)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Nome do alimento: ");
                    String nome = scanner.nextLine();
                    System.out.print("Preço (ex: 15,50): ");
                    double preco = scanner.nextDouble();
                    cardapio.cadastrarItem(nome, preco);
                    break;

                case 2:
                    if (cardapio.isVazio()) {
                        System.out.println("Cadastre itens no cardápio primeiro!");
                        break;
                    }
                    Pedido novoPedido = new Pedido();
                    boolean adicionando = true;
                    while (adicionando) {
                        cardapio.exibirCardapio();
                        System.out.print("Digite o número do item para adicionar (ou 0 para finalizar): ");
                        int itemIndex = scanner.nextInt() - 1;
                        
                        if (itemIndex == -1) {
                            adicionando = false;
                        } else {
                            ItemMenu item = cardapio.getItem(itemIndex);
                            if (item != null) {
                                novoPedido.adicionarItem(item);
                                System.out.println(item.getNome() + " adicionado ao pedido.");
                            } else {
                                System.out.println("Item inválido.");
                            }
                        }
                    }
                    if (!novoPedido.getItens().isEmpty()) {
                        todosPedidos.add(novoPedido);
                        System.out.println("✅ Pedido #" + novoPedido.getId() + " criado com sucesso!");
                    } else {
                        System.out.println("Pedido cancelado (nenhum item adicionado).");
                    }
                    break;

                case 3:
                    System.out.println("\n--- LISTA DE PEDIDOS ---");
                    if (todosPedidos.isEmpty()) System.out.println("Nenhum pedido registrado.");
                    for (Pedido p : todosPedidos) {
                        System.out.println(p);
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID do pedido para enviar à cozinha: ");
                    int idEnvio = scanner.nextInt();
                    Pedido pedidoEnviar = buscarPedido(idEnvio);
                    if (pedidoEnviar != null && pedidoEnviar.getStatus() == StatusPedido.CRIADO) {
                        cozinha.receberPedido(pedidoEnviar);
                    } else {
                        System.out.println("Pedido não encontrado ou já foi enviado para a cozinha.");
                    }
                    break;

                case 5:
                    cozinha.exibirPedidosNaCozinha();
                    cozinha.marcarComoPronto();
                    break;

                case 6:
                    System.out.print("Digite o ID do pedido para pagamento: ");
                    int idPagar = scanner.nextInt();
                    Pedido pedidoPagar = buscarPedido(idPagar);
                    if (pedidoPagar != null) {
                        if (pedidoPagar.getStatus() == StatusPedido.PRONTO || pedidoPagar.getStatus() == StatusPedido.CRIADO) {
                            caixa.gerarReciboEPagar(pedidoPagar);
                        } else {
                            System.out.println("O pedido precisa estar PRONTO ou CRIADO para ser pago. Status atual: " + pedidoPagar.getStatus());
                        }
                    } else {
                        System.out.println("Pedido não encontrado.");
                    }
                    break;

                case 0:
                    executando = false;
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }

    private static Pedido buscarPedido(int id) {
        for (Pedido p : todosPedidos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}