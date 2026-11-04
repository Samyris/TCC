import java.io.*;
import java.util.*;

public class ArmazemService {
    private Map<Integer, Armazem> armazens;
    private int proximoId;
    private static final String ARQUIVO_DADOS = "armazens.dat";
    
    public ArmazemService() {
        armazens = new HashMap<>();
        proximoId = 1;
        carregarDados();
    }
    
    @SuppressWarnings("unchecked")
    private void carregarDados() {
        File arquivo = new File(ARQUIVO_DADOS);
        if (arquivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                armazens = (Map<Integer, Armazem>) ois.readObject();
                proximoId = armazens.keySet().stream().max(Integer::compareTo).orElse(0) + 1;
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Erro ao carregar dados: " + e.getMessage());
            }
        }
    }
    
    private void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(armazens);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    public Armazem criarArmazem(String nome, String localizacao) {
        Armazem armazem = new Armazem(proximoId++, nome, localizacao);
        armazens.put(armazem.getId(), armazem);
        salvarDados();
        return armazem;
    }
    
    public List<Armazem> listarArmazens() {
        return new ArrayList<>(armazens.values());
    }
    
    public Armazem buscarArmazem(int id) {
        return armazens.get(id);
    }
    
    public boolean atualizarArmazem(int id, String novoNome, String novaLocalizacao) {
        Armazem armazem = armazens.get(id);
        if (armazem != null) {
            armazem.setNome(novoNome);
            armazem.setLocalizacao(novaLocalizacao);
            salvarDados();
            return true;
        }
        return false;
    }
    
    public boolean excluirArmazem(int id) {
        Armazem removido = armazens.remove(id);
        if (removido != null) {
            salvarDados();
            return true;
        }
        return false;
    }
    
    public void exibirArmazens() {
        if (armazens.isEmpty()) {
            System.out.println("Nenhum armazém cadastrado.");
        } else {
            System.out.println("\n=== LISTA DE ARMAZÉNS ===");
            armazens.values().forEach(System.out::println);
        }
    }
}