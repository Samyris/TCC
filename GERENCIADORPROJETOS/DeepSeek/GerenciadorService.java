import java.time.LocalDate;
import java.util.List;

public class GerenciadorService {
    private List<Quadro> quadros;
    private DataService dataService;
    
    public GerenciadorService() {
        this.dataService = new DataService();
        this.quadros = dataService.carregarQuadros();
    }
    
    // Métodos para Quadros
    public void criarQuadro(String nome, String descricao) {
        Quadro novoQuadro = new Quadro(nome, descricao);
        quadros.add(novoQuadro);
        salvarDados();
        System.out.println("✓ Quadro criado com sucesso!");
    }
    
    public void listarQuadros() {
        if (quadros.isEmpty()) {
            System.out.println("Nenhum quadro cadastrado.");
            return;
        }
        
        System.out.println("\n=== QUADROS EXISTENTES ===");
        for (int i = 0; i < quadros.size(); i++) {
            System.out.printf("%d - %s\n", i + 1, quadros.get(i));
        }
    }
    
    public Quadro getQuadro(int indice) {
        if (indice >= 0 && indice < quadros.size()) {
            return quadros.get(indice);
        }
        return null;
    }
    
    public void atualizarQuadro(int indice, String novoNome, String novaDescricao) {
        Quadro quadro = getQuadro(indice);
        if (quadro != null) {
            quadro.setNome(novoNome);
            quadro.setDescricao(novaDescricao);
            salvarDados();
            System.out.println("✓ Quadro atualizado com sucesso!");
        } else {
            System.out.println("✗ Quadro não encontrado!");
        }
    }
    
    public void excluirQuadro(int indice) {
        if (indice >= 0 && indice < quadros.size()) {
            quadros.remove(indice);
            salvarDados();
            System.out.println("✓ Quadro excluído com sucesso!");
        } else {
            System.out.println("✗ Quadro não encontrado!");
        }
    }
    
    // Métodos para Listas
    public void criarLista(Quadro quadro, String nome) {
        Lista novaLista = new Lista(nome);
        quadro.adicionarLista(novaLista);
        salvarDados();
        System.out.println("✓ Lista criada com sucesso!");
    }
    
    public void listarListas(Quadro quadro) {
        List<Lista> listas = quadro.getListas();
        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista neste quadro.");
            return;
        }
        
        System.out.println("\n=== LISTAS DO QUADRO ===");
        for (int i = 0; i < listas.size(); i++) {
            System.out.printf("%d - %s\n", i + 1, listas.get(i));
        }
    }
    
    public void atualizarLista(Quadro quadro, int indice, String novoNome) {
        Lista lista = quadro.getLista(indice);
        if (lista != null) {
            lista.setNome(novoNome);
            salvarDados();
            System.out.println("✓ Lista atualizada com sucesso!");
        } else {
            System.out.println("✗ Lista não encontrada!");
        }
    }
    
    public void excluirLista(Quadro quadro, int indice) {
        if (quadro.removerLista(indice)) {
            salvarDados();
            System.out.println("✓ Lista excluída com sucesso!");
        } else {
            System.out.println("✗ Lista não encontrada!");
        }
    }
    
    // Métodos para Cartões
    public void criarCartao(Lista lista, String titulo, String descricao, LocalDate dataVencimento) {
        Cartao novoCartao = new Cartao(titulo, descricao, dataVencimento);
        lista.adicionarCartao(novoCartao);
        salvarDados();
        System.out.println("✓ Cartão criado com sucesso!");
    }
    
    public void listarCartoes(Lista lista) {
        List<Cartao> cartoes = lista.getCartoes();
        if (cartoes.isEmpty()) {
            System.out.println("Nenhum cartão nesta lista.");
            return;
        }
        
        System.out.println("\n=== CARTÕES DA LISTA ===");
        for (int i = 0; i < cartoes.size(); i++) {
            System.out.printf("\n%d - %s\n", i + 1, cartoes.get(i));
            System.out.println("---");
        }
    }
    
    public void atualizarCartao(Lista lista, int indice, String novoTitulo, 
                                String novaDescricao, LocalDate novaData) {
        Cartao cartao = lista.getCartao(indice);
        if (cartao != null) {
            cartao.setTitulo(novoTitulo);
            cartao.setDescricao(novaDescricao);
            cartao.setDataVencimento(novaData);
            salvarDados();
            System.out.println("✓ Cartão atualizado com sucesso!");
        } else {
            System.out.println("✗ Cartão não encontrado!");
        }
    }
    
    public void excluirCartao(Lista lista, int indice) {
        if (lista.removerCartao(indice)) {
            salvarDados();
            System.out.println("✓ Cartão excluído com sucesso!");
        } else {
            System.out.println("✗ Cartão não encontrado!");
        }
    }
    
    public void moverCartao(Quadro quadro, int listaOrigemIdx, int cartaoIdx, int listaDestinoIdx) {
        quadro.moverCartaoEntreListas(listaOrigemIdx, cartaoIdx, listaDestinoIdx);
        salvarDados();
        System.out.println("✓ Cartão movido com sucesso!");
    }
    
    private void salvarDados() {
        dataService.salvarQuadros(quadros);
    }
}