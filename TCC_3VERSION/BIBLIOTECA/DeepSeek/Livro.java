import java.time.LocalDate;
import java.util.UUID;

public class Livro {
    private String id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private boolean disponivel;
    private String usuarioEmprestimoId;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;

    public Livro(String titulo, String autor, String isbn, int anoPublicacao) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    // Getters e Setters
    public String getId() { return id; }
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
    public String getUsuarioEmprestimoId() { return usuarioEmprestimoId; }
    public void setUsuarioEmprestimoId(String usuarioEmprestimoId) { this.usuarioEmprestimoId = usuarioEmprestimoId; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { this.dataDevolucaoPrevista = dataDevolucaoPrevista; }

    @Override
    public String toString() {
        return String.format("ID: %s | Título: %s | Autor: %s | ISBN: %s | Ano: %d | Disponível: %s",
                id.substring(0, 8), titulo, autor, isbn, anoPublicacao, disponivel ? "Sim" : "Não");
    }
}