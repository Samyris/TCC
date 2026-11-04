import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaService {
    private static final String ARQUIVO = "quadros.dat";

    @SuppressWarnings("unchecked")
    public List<Quadro> carregarQuadros() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (List<Quadro>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void salvarQuadros(List<Quadro> quadros) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(quadros);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
}