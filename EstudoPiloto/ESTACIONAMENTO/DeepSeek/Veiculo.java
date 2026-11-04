import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Veiculo {
    private String placa;
    private String modelo;
    private String cor;
    private LocalDateTime horaEntrada;
    private int numeroVaga;

    public Veiculo(String placa, String modelo, String cor, int numeroVaga) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.horaEntrada = LocalDateTime.now();
        this.numeroVaga = numeroVaga;
    }

    // Getters e Setters
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public int getNumeroVaga() {
        return numeroVaga;
    }

    public void setNumeroVaga(int numeroVaga) {
        this.numeroVaga = numeroVaga;
    }

    public String getHoraEntradaFormatada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return horaEntrada.format(formatter);
    }

    @Override
    public String toString() {
        return String.format("Placa: %s | Modelo: %s | Cor: %s | Vaga: %d | Entrada: %s",
                placa, modelo, cor, numeroVaga, getHoraEntradaFormatada());
    }
}