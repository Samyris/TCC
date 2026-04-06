import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

// Classe que representa um veículo
class Veiculo {
    private String placa;
    private String modelo;
    private String cor;
    private LocalDateTime horaEntrada;
    private String idEstacionamento;
    
    public Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.horaEntrada = LocalDateTime.now();
        this.idEstacionamento = UUID.randomUUID().toString().substring(0, 8);
    }
    
    public String getPlaca() {
        return placa;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public String getCor() {
        return cor;
    }
    
    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }
    
    public String getIdEstacionamento() {
        return idEstacionamento;
    }
    
    public long calcularTempoEstacionado() {
        LocalDateTime agora = LocalDateTime.now();
        return java.time.Duration.between(horaEntrada, agora).toMinutes();
    }
    
    public double calcularValor(double valorHora) {
        long minutos = calcularTempoEstacionado();
        long horas = (long) Math.ceil(minutos / 60.0);
        return horas * valorHora;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("ID: %s | Placa: %s | Modelo: %s | Cor: %s | Entrada: %s",
                idEstacionamento, placa, modelo, cor, horaEntrada.format(formatter));
    }
}
