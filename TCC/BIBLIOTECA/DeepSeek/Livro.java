import java.time.LocalDate;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private boolean disponivel;
    private LocalDate dataDevolucaoPrevista;
    private int idUsuarioEmprestimo;
    
    public Livro(int id, String titulo, String autor, String isbn, int anoPublicacao) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
        this.idUsuarioEmprestimo = -1;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }
    
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { 
        this.dataDevolucaoPrevista = dataDevolucaoPrevista; 
    }
    
    public int getIdUsuarioEmprestimo() { return idUsuarioEmprestimo; }
    public void setIdUsuarioEmprestimo(int idUsuarioEmprestimo) { 
        this.idUsuarioEmprestimo = idUsuarioEmprestimo; 
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Título: %s | Autor: %s | ISBN: %s | Ano: %d | %s",
                id, titulo, autor, isbn, anoPublicacao, 
                disponivel ? "Disponível" : "Emprestado");
    }
}