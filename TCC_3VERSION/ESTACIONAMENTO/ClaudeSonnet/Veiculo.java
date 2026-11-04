import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Veiculo {
    private String placa;
    private String modelo;
    private String proprietario;
    private LocalDateTime horaEntrada;

    private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Veiculo(String placa, String modelo, String proprietario) {
        this.placa = placa.toUpperCase().trim();
        this.modelo = modelo.trim();
        this.proprietario = proprietario.trim();
        this.horaEntrada = LocalDateTime.now();
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getProprietario() { return proprietario; }
    public LocalDateTime getHoraEntrada() { return horaEntrada; }

    @Override
    public String toString() {
        return String.format("Placa: %-10s | Modelo: %-15s | Proprietário: %-20s | Entrada: %s",
            placa, modelo, proprietario, horaEntrada.format(FORMATTER));
    }
}
