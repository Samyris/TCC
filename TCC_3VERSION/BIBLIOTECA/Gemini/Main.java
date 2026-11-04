import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// --- Entidades ---

class Livro {
    private String id;
    private String titulo;
    private boolean disponivel;

    public Livro(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponivel = true;
    }

    // Getters e Setters
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}

class Usuario {
    private String cpf;
    private String nome;

    public Usuario(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
}

class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private static final double VALOR_MULTA_DIARIA = 2.50;

    public Emprestimo(Livro livro, Usuario usuario, int diasPrazo) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(diasPrazo);
    }

    public double calcularMulta(LocalDate dataDevolucaoEfetiva) {
        if (dataDevolucaoEfetiva.isAfter(dataDevolucaoPrevista)) {
            long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataDevolucaoEfetiva);
            return diasAtraso * VALOR_MULTA_DIARIA;
        }
        return 0.0;
    }

    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
}

// --- Sistema de Gerenciamento ---

class GerenciadorBiblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimosAtivos = new ArrayList<>();

    // 1. Cadastrar Livro
    public void cadastrarLivro(String id, String titulo) {
        livros.add(new Livro(id, titulo));
        System.out.println("Livro '" + titulo + "' cadastrado com sucesso.");
    }

    // 2. Deletar Livro
    public void deletarLivro(String id) {
        boolean removido = livros.removeIf(l -> l.getId().equals(id) && l.isDisponivel());
        if (removido) {
            System.out.println("Livro ID " + id + " removido.");
        } else {
            System.out.println("Erro: Livro não encontrado ou está emprestado no momento.");
        }
    }

    // 3. Cadastrar Usuário com Validação
    public void cadastrarUsuario(String cpf, String nome) {
        if (usuarios.stream().anyMatch(u -> u.getCpf().equals(cpf))) {
            System.out.println("Erro: Usuário com CPF " + cpf + " já existe.");
            return;
        }
        usuarios.add(new Usuario(cpf, nome));
        System.out.println("Usuário " + nome + " cadastrado.");
    }

    // 4. Realizar Empréstimo
    public void realizarEmprestimo(String cpf, String idLivro) {
        Optional<Usuario> usuario = usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst();
        Optional<Livro> livro = livros.stream().filter(l -> l.getId().equals(idLivro) && l.isDisponivel()).findFirst();

        if (usuario.isPresent() && livro.isPresent()) {
            livro.get().setDisponivel(false);
            emprestimosAtivos.add(new Emprestimo(livro.get(), usuario.get(), 7)); // Prazo de 7 dias
            System.out.println("Empréstimo realizado: " + livro.get().getTitulo() + " para " + usuario.get().getNome());
        } else {
            System.out.println("Erro: Usuário não encontrado ou livro indisponível.");
        }
    }

    // 5. Finalizar Empréstimo e 6. Cálculo de Multa
    public void finalizarEmprestimo(String idLivro) {
        Emprestimo emp = emprestimosAtivos.stream()
                .filter(e -> e.getLivro().getId().equals(idLivro))
                .findFirst()
                .orElse(null);

        if (emp != null) {
            LocalDate hoje = LocalDate.now(); // Simulação: pode-se passar uma data arbitrária para teste
            double multa = emp.calcularMulta(hoje);
            
            emp.getLivro().setDisponivel(true);
            emprestimosAtivos.remove(emp);

            System.out.println("Livro devolvido.");
            if (multa > 0) {
                System.out.printf("Atenção: Devolução em atraso. Multa total: R$ %.2f\n", multa);
            } else {
                System.out.println("Devolução dentro do prazo. Sem multas.");
            }
        } else {
            System.out.println("Erro: Registro de empréstimo não encontrado.");
        }
    }
}

// --- Teste do Sistema ---

public class Main {
    public static void main(String[] args) {
        GerenciadorBiblioteca biblioteca = new GerenciadorBiblioteca();

        // Operações
        biblioteca.cadastrarLivro("101", "Java: Como Programar");
        biblioteca.cadastrarUsuario("123.456.789-00", "João Silva");
        biblioteca.cadastrarUsuario("123.456.789-00", "João Repetido"); // Deve falhar

        biblioteca.realizarEmprestimo("123.456.789-00", "101");
        
        // Finalizando (No mesmo dia, sem multa)
        biblioteca.finalizarEmprestimo("101");
        
        biblioteca.deletarLivro("101");
    }
}