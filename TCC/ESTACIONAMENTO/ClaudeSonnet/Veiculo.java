public class Veiculo {
    private String placa;
    private String modelo;
    private String tipo; // CARRO, MOTO, CAMINHÃO
    private String horaEntrada;

    public Veiculo(String placa, String modelo, String tipo, String horaEntrada) {
        this.placa = placa.toUpperCase();
        this.modelo = modelo;
        this.tipo = tipo.toUpperCase();
        this.horaEntrada = horaEntrada;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getTipo() { return tipo; }
    public String getHoraEntrada() { return horaEntrada; }

    @Override
    public String toString() {
        return String.format("%-10s | %-20s | %-10s | %s", placa, modelo, tipo, horaEntrada);
    }
}
