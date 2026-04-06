class Livro {
    private String isbn; // Identificador único do livro
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String isbn, String titulo, String autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true; // Todo livro recém-cadastrado entra como disponível
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }

    public void emprestar() {
        if (!disponivel) throw new IllegalStateException("O livro já está emprestado.");
        this.disponivel = false;
    }

    public void devolver() {
        this.disponivel = true;
    }
}