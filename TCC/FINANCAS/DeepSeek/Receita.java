public class Receita extends Transacao {
    public Receita(double valor, java.time.LocalDate data, String categoria) {
        super(valor, data, categoria);
    }
    
    @Override
    public String getTipo() {
        return "RECEITA";
    }
}