import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorService {
    private List<Quadro> quadros;
    private static final String ARQUIVO_DADOS = "projetos.dat";
    
    public GerenciadorService() {
        carregarDados();
    }
    
    // Operações com Quadros
    public void criarQuadro(String nome, String descricao) {
        Quadro novoQuadro = new Quadro(nome, descricao);
        quadros.add(novoQuadro);
        salvarDados();
        System.out.println("✅ Quadro criado com sucesso!");
    }
    
    public List<Quadro> listarQuadros() {
        return new ArrayList<>(quadros);
    }
    
    public void exibirQuadros() {
        if (quadros.isEmpty()) {
            System.out.println("📭 Nenhum quadro cadastrado.");
        } else {
            System.out.println("\n📋 LISTA DE QUADROS:");
            for (int i = 0; i < quadros.size(); i++) {
                System.out.printf("[%d] %s\n", i + 1, quadros.get(i).toString());
            }
        }
    }
    
    public Quadro getQuadro(int indice) {
        if (indice >= 0 && indice < quadros.size()) {
            return quadros.get(indice);
        }
        return null;
    }
    
    public boolean atualizarQuadro(int indice, String novoNome, String novaDescricao) {
        Quadro quadro = getQuadro(indice);
        if (quadro != null) {
            quadro.setNome(novoNome);
            quadro.setDescricao(novaDescricao);
            salvarDados();
            System.out.println("✅ Quadro atualizado com sucesso!");
            return true;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public boolean excluirQuadro(int indice) {
        if (indice >= 0 && indice < quadros.size()) {
            quadros.remove(indice);
            salvarDados();
            System.out.println("✅ Quadro excluído com sucesso!");
            return true;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    // Operações com Listas
    public boolean criarLista(int indiceQuadro, String nome, String descricao) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            Lista novaLista = new Lista(nome, descricao);
            quadro.adicionarLista(novaLista);
            salvarDados();
            System.out.println("✅ Lista criada com sucesso!");
            return true;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public boolean atualizarLista(int indiceQuadro, int indiceLista, String novoNome, String novaDescricao) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            Lista lista = quadro.getLista(indiceLista);
            if (lista != null) {
                lista.setNome(novoNome);
                lista.setDescricao(novaDescricao);
                salvarDados();
                System.out.println("✅ Lista atualizada com sucesso!");
                return true;
            }
            System.out.println("❌ Lista não encontrada!");
            return false;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public boolean excluirLista(int indiceQuadro, int indiceLista) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            if (quadro.removerLista(indiceLista)) {
                salvarDados();
                System.out.println("✅ Lista excluída com sucesso!");
                return true;
            }
            System.out.println("❌ Lista não encontrada!");
            return false;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    // Operações com Cartões
    public boolean criarCartao(int indiceQuadro, int indiceLista, String titulo, String descricao, java.time.LocalDate dataVencimento) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            Lista lista = quadro.getLista(indiceLista);
            if (lista != null) {
                Cartao novoCartao = new Cartao(titulo, descricao, dataVencimento);
                lista.adicionarCartao(novoCartao);
                salvarDados();
                System.out.println("✅ Cartão criado com sucesso!");
                return true;
            }
            System.out.println("❌ Lista não encontrada!");
            return false;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public boolean atualizarCartao(int indiceQuadro, int indiceLista, int indiceCartao, 
                                   String novoTitulo, String novaDescricao, java.time.LocalDate novaDataVencimento) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            Lista lista = quadro.getLista(indiceLista);
            if (lista != null) {
                Cartao cartao = lista.getCartao(indiceCartao);
                if (cartao != null) {
                    cartao.setTitulo(novoTitulo);
                    cartao.setDescricao(novaDescricao);
                    cartao.setDataVencimento(novaDataVencimento);
                    salvarDados();
                    System.out.println("✅ Cartão atualizado com sucesso!");
                    return true;
                }
                System.out.println("❌ Cartão não encontrado!");
                return false;
            }
            System.out.println("❌ Lista não encontrada!");
            return false;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public boolean excluirCartao(int indiceQuadro, int indiceLista, int indiceCartao) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            Lista lista = quadro.getLista(indiceLista);
            if (lista != null) {
                if (lista.removerCartao(indiceCartao)) {
                    salvarDados();
                    System.out.println("✅ Cartão excluído com sucesso!");
                    return true;
                }
                System.out.println("❌ Cartão não encontrado!");
                return false;
            }
            System.out.println("❌ Lista não encontrada!");
            return false;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public boolean moverCartao(int indiceQuadro, int indiceListaOrigem, int indiceCartao, int indiceListaDestino) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            Lista listaOrigem = quadro.getLista(indiceListaOrigem);
            Lista listaDestino = quadro.getLista(indiceListaDestino);
            
            if (listaOrigem != null && listaDestino != null) {
                Cartao cartao = listaOrigem.getCartao(indiceCartao);
                if (cartao != null) {
                    listaOrigem.moverCartaoPara(indiceCartao, listaDestino);
                    salvarDados();
                    System.out.println("✅ Cartão movido com sucesso!");
                    return true;
                }
                System.out.println("❌ Cartão não encontrado!");
                return false;
            }
            System.out.println("❌ Lista de origem ou destino não encontrada!");
            return false;
        }
        System.out.println("❌ Quadro não encontrado!");
        return false;
    }
    
    public void exibirQuadroCompleto(int indiceQuadro) {
        Quadro quadro = getQuadro(indiceQuadro);
        if (quadro != null) {
            quadro.exibirQuadroCompleto();
        } else {
            System.out.println("❌ Quadro não encontrado!");
        }
    }
    
    // Persistência de dados
    @SuppressWarnings("unchecked")
    private void carregarDados() {
        File arquivo = new File(ARQUIVO_DADOS);
        if (arquivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                quadros = (List<Quadro>) ois.readObject();
                System.out.println("📂 Dados carregados com sucesso!");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Erro ao carregar dados. Criando novo arquivo.");
                quadros = new ArrayList<>();
            }
        } else {
            quadros = new ArrayList<>();
        }
    }
    
    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(quadros);
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar dados: " + e.getMessage());
        }
    }
}