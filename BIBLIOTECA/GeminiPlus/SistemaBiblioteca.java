import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaBiblioteca {

    // --- SUBCLASSE LIVRO ---
    static class Livro {
        private String isbn;
        private String titulo;
        private boolean disponivel;

        public Livro(String isbn, String titulo) {
            this.isbn = isbn;
            this.titulo = titulo;
            this.disponivel = true;
        }

        public String getIsbn() { return isbn; }
        public String getTitulo() { return titulo; }
        public boolean isDisponivel() { return disponivel; }
        public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

        @Override
        public String toString() {
            return "[ISBN: " + isbn + " | Título: " + titulo + " | Status: " + (disponivel ? "Livre" : "Emprestado") + "]";
        }
    }

    // --- SUBCLASSE USUARIO ---
    static class Usuario {
        private String id;
        private String nome;

        public Usuario(String id, String nome) {
            this.id = id;
            this.nome = nome;
        }

        public String getId() { return id; }
        public String getNome() { return nome; }
    }

    // --- SUBCLASSE EMPRESTIMO ---
    static class Emprestimo {
        private Livro livro;
        private Usuario usuario;
        private LocalDate dataPrevista;
        private static final double MULTA_DIARIA = 2.50;

        public Emprestimo(Livro livro, Usuario usuario) {
            this.livro = livro;
            this.usuario = usuario;
            this.dataPrevista = LocalDate.now().plusDays(7); // Prazo padrão de 7 dias
            this.livro.setDisponivel(false);
        }

        public double calcularMulta(LocalDate dataEntrega) {
            if (dataEntrega.isAfter(dataPrevista)) {
                long dias = ChronoUnit.DAYS.between(dataPrevista, dataEntrega);
                return dias * MULTA_DIARIA;
            }
            return 0.0;
        }

        public Livro getLivro() { return livro; }
    }

    // --- LÓGICA PRINCIPAL (MÉTODOS DO SISTEMA) ---
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(String isbn, String titulo) {
        livros.add(new Livro(isbn, titulo));
        System.out.println("Livro cadastrado!");
    }

    public void deletarLivro(String isbn) {
        boolean removido = livros.removeIf(l -> l.getIsbn().equals(isbn) && l.isDisponivel());
        if (removido) System.out.println("Livro removido.");
        else System.out.println("Erro: Livro não encontrado ou está emprestado.");
    }

    public void cadastrarUsuario(String id, String nome) {
        boolean existe = usuarios.stream().anyMatch(u -> u.getId().equals(id));
        if (existe) {
            System.out.println("Erro: Usuário com ID " + id + " já cadastrado.");
        } else {
            usuarios.add(new Usuario(id, nome));
            System.out.println("Usuário " + nome + " cadastrado.");
        }
    }

    public void realizarEmprestimo(String isbn, String idUsuario) {
        Livro livro = livros.stream().filter(l -> l.getIsbn().equals(isbn) && l.isDisponivel()).findFirst().orElse(null);
        Usuario usuario = usuarios.stream().filter(u -> u.getId().equals(idUsuario)).findFirst().orElse(null);

        if (livro != null && usuario != null) {
            emprestimos.add(new Emprestimo(livro, usuario));
            System.out.println("Sucesso: '" + livro.getTitulo() + "' emprestado para " + usuario.getNome());
        } else {
            System.out.println("Erro: Verifique se o livro está disponível ou se o usuário existe.");
        }
    }

    public void finalizarEmprestimo(String isbn, int diasAdicionaisSimulados) {
        Emprestimo emp = emprestimos.stream().filter(e -> e.getLivro().getIsbn().equals(isbn)).findFirst().orElse(null);

        if (emp != null) {
            // Simulando uma data de entrega (Hoje + dias extras para testar multa)
            LocalDate dataEntrega = LocalDate.now().plusDays(diasAdicionaisSimulados);
            double multa = emp.calcularMulta(dataEntrega);
            
            emp.getLivro().setDisponivel(true);
            emprestimos.remove(emp);
            
            System.out.println("Devolução concluída.");
            if (multa > 0) System.out.printf("MULTA POR ATRASO: R$ %.2f%n", multa);
            else System.out.println("Sem multas. No prazo!");
        } else {
            System.out.println("Empréstimo não localizado.");
        }
    }

    // --- MÉTODO MAIN PARA TESTE ---
    public static void main(String[] args) {
        SistemaBiblioteca biblioteca = new SistemaBiblioteca();

        System.out.println("--- TESTANDO SISTEMA ---");
        
        // 1. Cadastros
        biblioteca.cadastrarLivro("101", "Engenharia de Software");
        biblioteca.cadastrarUsuario("U1", "Samyris");
        biblioteca.cadastrarUsuario("U1", "Duplicado"); // Validação de existência

        // 2. Empréstimo
        biblioteca.realizarEmprestimo("101", "U1");

        // 3. Devolução com simulação de 10 dias após hoje (gera 3 dias de atraso, pois o prazo é 7)
        System.out.println("\n--- Simulando Devolução com Atraso ---");
        biblioteca.finalizarEmprestimo("101", 10);

        // 4. Deletar
        biblioteca.deletarLivro("101");
    }
}