public class Despesa extends Transacao {
    public Despesa(double valor, java.time.LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
    
    @Override
    public String getTipo() {
        return "DESPESA";
    }
}