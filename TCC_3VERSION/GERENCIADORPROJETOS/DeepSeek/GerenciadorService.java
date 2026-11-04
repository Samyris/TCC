import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class GerenciadorService {
    private List<Quadro> quadros;
    private PersistenciaService persistencia;
    private Scanner scanner;

    public GerenciadorService(Scanner scanner) {
        this.scanner = scanner;
        this.persistencia = new PersistenciaService();
        this.quadros = persistencia.carregarQuadros();
    }

    public void salvarDados() {
        persistencia.salvarQuadros(quadros);
    }

    // --- Quadros ---
    public void criarQuadro() {
        System.out.print("Nome do quadro: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();
        quadros.add(new Quadro(nome, desc));
        System.out.println("✅ Quadro criado!");
    }

    public void listarQuadros() {
        if (quadros.isEmpty()) {
            System.out.println("Nenhum quadro cadastrado.");
            return;
        }
        for (int i = 0; i < quadros.size(); i++) {
            Quadro q = quadros.get(i);
            System.out.printf("%d - %s: %s\n", i, q.getNome(), q.getDescricao());
        }
    }

    public void atualizarQuadro() {
        listarQuadros();
        if (quadros.isEmpty()) return;
        System.out.print("Índice do quadro: ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (idx >= 0 && idx < quadros.size()) {
            Quadro q = quadros.get(idx);
            System.out.print("Novo nome (" + q.getNome() + "): ");
            String nome = scanner.nextLine();
            if (!nome.isBlank()) q.setNome(nome);
            System.out.print("Nova descrição (" + q.getDescricao() + "): ");
            String desc = scanner.nextLine();
            if (!desc.isBlank()) q.setDescricao(desc);
            System.out.println("✅ Quadro atualizado!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void excluirQuadro() {
        listarQuadros();
        if (quadros.isEmpty()) return;
        System.out.print("Índice do quadro a excluir: ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (idx >= 0 && idx < quadros.size()) {
            quadros.remove(idx);
            System.out.println("✅ Quadro excluído!");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    // --- Listas ---
    private Quadro selecionarQuadro() {
        listarQuadros();
        if (quadros.isEmpty()) return null;
        System.out.print("Índice do quadro: ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (idx >= 0 && idx < quadros.size()) return quadros.get(idx);
        System.out.println("Índice inválido.");
        return null;
    }

    public void criarLista() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        System.out.print("Nome da lista: ");
        String nome = scanner.nextLine();
        q.adicionarLista(new Lista(nome));
        System.out.println("✅ Lista criada!");
    }

    public void listarListas() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        List<Lista> listas = q.getListas();
        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista neste quadro.");
            return;
        }
        for (int i = 0; i < listas.size(); i++) {
            System.out.println(i + " - " + listas.get(i).getNome());
        }
    }

    public void atualizarLista() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        listarListasDoQuadro(q);
        if (q.getListas().isEmpty()) return;
        System.out.print("Índice da lista: ");
        int idx = Integer.parseInt(scanner.nextLine());
        Lista l = q.getLista(idx);
        if (l != null) {
            System.out.print("Novo nome (" + l.getNome() + "): ");
            String novo = scanner.nextLine();
            if (!novo.isBlank()) l.setNome(novo);
            System.out.println("✅ Lista atualizada!");
        }
    }

    public void excluirLista() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        listarListasDoQuadro(q);
        if (q.getListas().isEmpty()) return;
        System.out.print("Índice da lista: ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (q.removerLista(idx))
            System.out.println("✅ Lista excluída!");
        else
            System.out.println("Falha ao excluir.");
    }

    private void listarListasDoQuadro(Quadro q) {
        List<Lista> listas = q.getListas();
        for (int i = 0; i < listas.size(); i++) {
            System.out.println(i + " - " + listas.get(i).getNome());
        }
    }

    // --- Cartões ---
    private Lista selecionarLista(Quadro q) {
        listarListasDoQuadro(q);
        if (q.getListas().isEmpty()) return null;
        System.out.print("Índice da lista: ");
        int idx = Integer.parseInt(scanner.nextLine());
        return q.getLista(idx);
    }

    public void criarCartao() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        Lista l = selecionarLista(q);
        if (l == null) return;

        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();
        System.out.print("Data vencimento (AAAA-MM-DD): ");
        LocalDate data = LocalDate.parse(scanner.nextLine());

        l.adicionarCartao(new Cartao(titulo, desc, data));
        System.out.println("✅ Cartão criado!");
    }

    public void listarCartoes() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        Lista l = selecionarLista(q);
        if (l == null) return;

        List<Cartao> cartoes = l.getCartoes();
        if (cartoes.isEmpty()) {
            System.out.println("Nenhum cartão nesta lista.");
            return;
        }
        for (int i = 0; i < cartoes.size(); i++) {
            System.out.println(i + " - " + cartoes.get(i));
        }
    }

    public void atualizarCartao() {
        var q = selecionarQuadro();
        if (q == null) return;
        Lista l = selecionarLista(q);
        if (l == null) return;

        listarCartoesDaLista(l);
        if (l.getCartoes().isEmpty()) return;
        System.out.print("Índice do cartão: ");
        int idx = Integer.parseInt(scanner.nextLine());
        Cartao c = l.getCartao(idx);
        if (c != null) {
            System.out.print("Novo título (" + c.getTitulo() + "): ");
            String tit = scanner.nextLine();
            if (!tit.isBlank()) c.setTitulo(tit);
            System.out.print("Nova descrição (" + c.getDescricao() + "): ");
            String desc = scanner.nextLine();
            if (!desc.isBlank()) c.setDescricao(desc);
            System.out.print("Nova data (" + c.getDataVencimento() + "): ");
            String dataStr = scanner.nextLine();
            if (!dataStr.isBlank()) c.setDataVencimento(LocalDate.parse(dataStr));
            System.out.println("✅ Cartão atualizado!");
        }
    }

    public void excluirCartao() {
        Quadro q = selecionarQuadro();
        if (q == null) return;
        Lista l = selecionarLista(q);
        if (l == null) return;

        listarCartoesDaLista(l);
        if (l.getCartoes().isEmpty()) return;
        System.out.print("Índice do cartão: ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (l.removerCartao(idx))
            System.out.println("✅ Cartão excluído!");
    }

    public void moverCartao() {
        Quadro q = selecionarQuadro();
        if (q == null) return;

        System.out.println("--- Lista de origem ---");
        Lista origem = selecionarLista(q);
        if (origem == null || origem.getCartoes().isEmpty()) {
            System.out.println("Lista de origem vazia ou inválida.");
            return;
        }

        listarCartoesDaLista(origem);
        System.out.print("Índice do cartão a mover: ");
        int idxCartao = Integer.parseInt(scanner.nextLine());
        Cartao cartao = origem.getCartao(idxCartao);
        if (cartao == null) {
            System.out.println("Cartão inválido.");
            return;
        }

        System.out.println("--- Lista de destino ---");
        Lista destino = selecionarLista(q);
        if (destino == null) return;

        origem.removerCartao(idxCartao);
        destino.adicionarCartao(cartao);
        System.out.println("✅ Cartão movido!");
    }

    private void listarCartoesDaLista(Lista l) {
        List<Cartao> cartoes = l.getCartoes();
        for (int i = 0; i < cartoes.size(); i++) {
            System.out.println(i + " - " + cartoes.get(i).getTitulo());
        }
    }
}