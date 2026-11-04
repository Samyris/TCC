package biblioteca.model;

public class Livro {
    private String isbn;
    private String titulo;
    private String autor;
    private String categoria;
    private int anoPublicacao;
    private int quantidadeTotal;
    private int quantidadeDisponivel;

    public Livro(String isbn, String titulo, String autor, String categoria, int anoPublicacao, int quantidade) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeTotal = quantidade;
        this.quantidadeDisponivel = quantidade;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCategoria() { return categoria; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public int getQuantidadeTotal() { return quantidadeTotal; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(int qtd) { this.quantidadeDisponivel = qtd; }

    public boolean isDisponivel() {
        return quantidadeDisponivel > 0;
    }

    @Override
    public String toString() {
        return String.format(
            "  ISBN       : %s\n" +
            "  Título     : %s\n" +
            "  Autor      : %s\n" +
            "  Categoria  : %s\n" +
            "  Ano        : %d\n" +
            "  Disponível : %d / %d exemplares",
            isbn, titulo, autor, categoria, anoPublicacao, quantidadeDisponivel, quantidadeTotal
        );
    }
}
