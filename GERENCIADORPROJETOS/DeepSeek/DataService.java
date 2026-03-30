import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataService {
    private static final String ARQUIVO_DADOS = "quadros.dat";
    
    @SuppressWarnings("unchecked")
    public List<Quadro> carregarQuadros() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_DADOS))) {
            return (List<Quadro>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar dados: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public void salvarQuadros(List<Quadro> quadros) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(quadros);
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
}