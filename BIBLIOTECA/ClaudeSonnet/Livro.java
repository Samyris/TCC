

public class Livro {
    private String isbn;
    private String titulo;
    private String autor;
    private String genero;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(String isbn, String titulo, String autor, String genero, int anoPublicacao) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getGenero() { return genero; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return String.format("┌─────────────────────────────────────────\n" +
                "│ ISBN    : %s\n" +
                "│ Título  : %s\n" +
                "│ Autor   : %s\n" +
                "│ Gênero  : %s\n" +
                "│ Ano     : %d\n" +
                "│ Status  : %s\n" +
                "└─────────────────────────────────────────",
                isbn, titulo, autor, genero, anoPublicacao,
                disponivel ? "✔ Disponível" : "✘ Emprestado");
    }
}
