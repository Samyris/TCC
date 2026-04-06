public class Livro {
    private String id;
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " - " + autor + " (Disponível: " + disponivel + ")";
    }
}