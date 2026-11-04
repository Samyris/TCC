import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        GerenciadorProjetos gerenciador = new GerenciadorProjetos();

        System.out.println("--- 1. CRIANDO QUADRO ---");
        Quadro quadro1 = gerenciador.criarQuadro("Desenvolvimento do App", "App de gestão de tarefas");
        System.out.println("Quadro criado: " + quadro1.getNome());

        System.out.println("\n--- 2. CRIANDO LISTAS NO QUADRO ---");
        ListaTarefas listaBacklog = gerenciador.criarLista(quadro1.getId(), "Backlog");
        ListaTarefas listaFazendo = gerenciador.criarLista(quadro1.getId(), "Em Andamento");
        System.out.println("Listas criadas no quadro: " + gerenciador.listarListas(quadro1.getId()).size());

        System.out.println("\n--- 3. CRIANDO CARTÕES NA LISTA ---");
        Cartao cartao1 = gerenciador.criarCartao(quadro1.getId(), listaBacklog.getId(), 
                "Configurar Banco de Dados", "Configurar PostgreSQL no Docker", LocalDate.of(2026, 5, 10));
        Cartao cartao2 = gerenciador.criarCartao(quadro1.getId(), listaBacklog.getId(), 
                "Criar API REST", "Desenvolver endpoints em Spring Boot", LocalDate.of(2026, 5, 15));
        
        System.out.println("Cartões na lista '" + listaBacklog.getNome() + "':");
        for (Cartao c : gerenciador.listarCartoes(quadro1.getId(), listaBacklog.getId())) {
            System.out.println(" - " + c.getTitulo() + " (Vence em: " + c.getDataVencimento() + ")");
        }

        System.out.println("\n--- 4. ATUALIZANDO UM CARTÃO ---");
        gerenciador.atualizarCartao(quadro1.getId(), listaBacklog.getId(), cartao1.getId(), 
                "Configurar Banco de Dados (Urgente)", "Configurar PostgreSQL no servidor de Produção", LocalDate.of(2026, 4, 20));
        System.out.println("Novo título do cartão: " + cartao1.getTitulo());

        System.out.println("\n--- 5. MOVENDO CARTÃO ENTRE LISTAS ---");
        boolean moveu = gerenciador.moverCartao(quadro1.getId(), cartao1.getId(), listaBacklog.getId(), listaFazendo.getId());
        if (moveu) {
            System.out.println("Cartão movido com sucesso para: " + listaFazendo.getNome());
        }
        
        System.out.println("Cartões no Backlog: " + gerenciador.listarCartoes(quadro1.getId(), listaBacklog.getId()).size());
        System.out.println("Cartões em Andamento: " + gerenciador.listarCartoes(quadro1.getId(), listaFazendo.getId()).size());

        System.out.println("\n--- 6. EXCLUINDO ENTIDADES ---");
        gerenciador.excluirCartao(quadro1.getId(), listaBacklog.getId(), cartao2.getId());
        System.out.println("Cartões no Backlog após exclusão: " + gerenciador.listarCartoes(quadro1.getId(), listaBacklog.getId()).size());
        
        gerenciador.excluirLista(quadro1.getId(), listaBacklog.getId());
        System.out.println("Listas no quadro após exclusão: " + gerenciador.listarListas(quadro1.getId()).size());

        gerenciador.excluirQuadro(quadro1.getId());
        System.out.println("Total de quadros no sistema: " + gerenciador.listarQuadros().size());
    }
}

// --- CLASSES DE DOMÍNIO ---

class Cartao {
    private String id;
    private String titulo;
    private String descricao;
    private LocalDate dataVencimento;

    public Cartao(String titulo, String descricao, LocalDate dataVencimento) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataVencimento = dataVencimento;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public void setDataVencimento(LocalDate dataVencimento) { this.dataVencimento = dataVencimento; }
}

class ListaTarefas {
    private String id;
    private String nome;
    private List<Cartao> cartoes;

    public ListaTarefas(String nome) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.cartoes = new ArrayList<>();
    }

    public void adicionarCartao(Cartao cartao) { cartoes.add(cartao); }
    public void removerCartao(Cartao cartao) { cartoes.remove(cartao); }
    public Optional<Cartao> buscarCartao(String id) {
        return cartoes.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<Cartao> getCartoes() { return cartoes; }
}

class Quadro {
    private String id;
    private String nome;
    private String descricao;
    private List<ListaTarefas> listas;

    public Quadro(String nome, String descricao) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.descricao = descricao;
        this.listas = new ArrayList<>();
    }

    public void adicionarLista(ListaTarefas lista) { listas.add(lista); }
    public void removerLista(ListaTarefas lista) { listas.remove(lista); }
    public Optional<ListaTarefas> buscarLista(String id) {
        return listas.stream().filter(l -> l.getId().equals(id)).findFirst();
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<ListaTarefas> getListas() { return listas; }
}

// --- CLASSE DE SERVIÇO ---

class GerenciadorProjetos {
    private List<Quadro> quadros;

    public GerenciadorProjetos() {
        this.quadros = new ArrayList<>();
    }

    // ==================== OPERAÇÕES DE QUADRO ====================

    public Quadro criarQuadro(String nome, String descricao) {
        Quadro novoQuadro = new Quadro(nome, descricao);
        quadros.add(novoQuadro);
        return novoQuadro;
    }

    public List<Quadro> listarQuadros() {
        return quadros;
    }

    public Optional<Quadro> buscarQuadro(String id) {
        return quadros.stream().filter(q -> q.getId().equals(id)).findFirst();
    }

    public boolean atualizarQuadro(String id, String novoNome, String novaDescricao) {
        Optional<Quadro> quadroOpt = buscarQuadro(id);
        if (quadroOpt.isPresent()) {
            Quadro quadro = quadroOpt.get();
            quadro.setNome(novoNome);
            quadro.setDescricao(novaDescricao);
            return true;
        }
        return false;
    }

    public boolean excluirQuadro(String id) {
        return quadros.removeIf(q -> q.getId().equals(id));
    }

    // ==================== OPERAÇÕES DE LISTA ====================

    public ListaTarefas criarLista(String quadroId, String nome) {
        Optional<Quadro> quadroOpt = buscarQuadro(quadroId);
        if (quadroOpt.isPresent()) {
            ListaTarefas novaLista = new ListaTarefas(nome);
            quadroOpt.get().adicionarLista(novaLista);
            return novaLista;
        }
        throw new IllegalArgumentException("Quadro não encontrado.");
    }

    public List<ListaTarefas> listarListas(String quadroId) {
        return buscarQuadro(quadroId).map(Quadro::getListas).orElse(new ArrayList<>());
    }

    public boolean atualizarLista(String quadroId, String listaId, String novoNome) {
        Optional<ListaTarefas> listaOpt = buscarQuadro(quadroId).flatMap(q -> q.buscarLista(listaId));
        if (listaOpt.isPresent()) {
            listaOpt.get().setNome(novoNome);
            return true;
        }
        return false;
    }

    public boolean excluirLista(String quadroId, String listaId) {
        Optional<Quadro> quadroOpt = buscarQuadro(quadroId);
        if (quadroOpt.isPresent()) {
            Quadro quadro = quadroOpt.get();
            Optional<ListaTarefas> listaOpt = quadro.buscarLista(listaId);
            listaOpt.ifPresent(quadro::removerLista);
            return listaOpt.isPresent();
        }
        return false;
    }

    // ==================== OPERAÇÕES DE CARTÃO ====================

    public Cartao criarCartao(String quadroId, String listaId, String titulo, String descricao, LocalDate dataVencimento) {
        Optional<ListaTarefas> listaOpt = buscarQuadro(quadroId).flatMap(q -> q.buscarLista(listaId));
        if (listaOpt.isPresent()) {
            Cartao novoCartao = new Cartao(titulo, descricao, dataVencimento);
            listaOpt.get().adicionarCartao(novoCartao);
            return novoCartao;
        }
        throw new IllegalArgumentException("Quadro ou Lista não encontrados.");
    }

    public List<Cartao> listarCartoes(String quadroId, String listaId) {
        return buscarQuadro(quadroId)
                .flatMap(q -> q.buscarLista(listaId))
                .map(ListaTarefas::getCartoes)
                .orElse(new ArrayList<>());
    }

    public boolean atualizarCartao(String quadroId, String listaId, String cartaoId, String novoTitulo, String novaDescricao, LocalDate novaData) {
        Optional<Cartao> cartaoOpt = buscarQuadro(quadroId)
                .flatMap(q -> q.buscarLista(listaId))
                .flatMap(l -> l.buscarCartao(cartaoId));

        if (cartaoOpt.isPresent()) {
            Cartao cartao = cartaoOpt.get();
            cartao.setTitulo(novoTitulo);
            cartao.setDescricao(novaDescricao);
            cartao.setDataVencimento(novaData);
            return true;
        }
        return false;
    }

    public boolean excluirCartao(String quadroId, String listaId, String cartaoId) {
        Optional<ListaTarefas> listaOpt = buscarQuadro(quadroId).flatMap(q -> q.buscarLista(listaId));
        if (listaOpt.isPresent()) {
            ListaTarefas lista = listaOpt.get();
            Optional<Cartao> cartaoOpt = lista.buscarCartao(cartaoId);
            cartaoOpt.ifPresent(lista::removerCartao);
            return cartaoOpt.isPresent();
        }
        return false;
    }

    // ==================== MOVER CARTÃO ====================

    public boolean moverCartao(String quadroId, String cartaoId, String listaOrigemId, String listaDestinoId) {
        Optional<Quadro> quadroOpt = buscarQuadro(quadroId);
        if (quadroOpt.isPresent()) {
            Quadro quadro = quadroOpt.get();
            Optional<ListaTarefas> origemOpt = quadro.buscarLista(listaOrigemId);
            Optional<ListaTarefas> destinoOpt = quadro.buscarLista(listaDestinoId);

            if (origemOpt.isPresent() && destinoOpt.isPresent()) {
                ListaTarefas origem = origemOpt.get();
                ListaTarefas destino = destinoOpt.get();
                Optional<Cartao> cartaoOpt = origem.buscarCartao(cartaoId);

                if (cartaoOpt.isPresent()) {
                    Cartao cartao = cartaoOpt.get();
                    origem.removerCartao(cartao);
                    destino.adicionarCartao(cartao);
                    return true;
                }
            }
        }
        return false;
    }
}