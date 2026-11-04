import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// --- MODELOS ---

class Livro {
    private String id; // Pode ser o ISBN
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return titulo + " (" + autor + ") - " + (disponivel ? "Disponível" : "Emprestado");
    }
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

    public Emprestimo(Livro livro, Usuario usuario, int diasParaDevolucao) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = this.dataEmprestimo.plusDays(diasParaDevolucao);
    }

    public Livro getLivro() { return livro; }
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public Usuario getUsuario() { return usuario; }
}

// --- SERVIÇO (REGRAS DE NEGÓCIO) ---

class Biblioteca {
    private List<Livro> acervo = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimosAtivos = new ArrayList<>();
    private static final double VALOR_MULTA_POR_DIA = 2.50; // R$ 2,50 por dia de atraso
    private static final int DIAS_PADRAO_EMPRESTIMO = 7;

    // 1. Cadastrar um livro
    public void cadastrarLivro(Livro livro) {
        if (buscarLivroPorId(livro.getId()).isPresent()) {
            System.out.println("Erro: Livro com ID " + livro.getId() + " já cadastrado.");
            return;
        }
        acervo.add(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' cadastrado com sucesso.");
    }

    // 2. Deletar um livro
    public void deletarLivro(String idLivro) {
        Optional<Livro> livroOpt = buscarLivroPorId(idLivro);
        
        if (livroOpt.isEmpty()) {
            System.out.println("Erro: Livro não encontrado.");
            return;
        }
        
        Livro livro = livroOpt.get();
        if (!livro.isDisponivel()) {
            System.out.println("Erro: Não é possível deletar um livro que está emprestado.");
            return;
        }
        
        acervo.remove(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' removido do acervo.");
    }

    // 3. Cadastro de usuários com validação
    public void cadastrarUsuario(Usuario novoUsuario) {
        boolean usuarioExiste = usuarios.stream()
                .anyMatch(u -> u.getCpf().equals(novoUsuario.getCpf()));

        if (usuarioExiste) {
            System.out.println("Erro: Usuário com CPF " + novoUsuario.getCpf() + " já está cadastrado.");
        } else {
            usuarios.add(novoUsuario);
            System.out.println("Usuário '" + novoUsuario.getNome() + "' cadastrado com sucesso.");
        }
    }

    // 4. Realizar empréstimo
    public void realizarEmprestimo(String idLivro, String cpfUsuario) {
        Optional<Livro> livroOpt = buscarLivroPorId(idLivro);
        Optional<Usuario> usuarioOpt = buscarUsuarioPorCpf(cpfUsuario);

        if (livroOpt.isEmpty() || usuarioOpt.isEmpty()) {
            System.out.println("Erro: Livro ou Usuário não encontrado.");
            return;
        }

        Livro livro = livroOpt.get();
        if (!livro.isDisponivel()) {
            System.out.println("Erro: O livro '" + livro.getTitulo() + "' já está emprestado.");
            return;
        }

        Emprestimo emprestimo = new Emprestimo(livro, usuarioOpt.get(), DIAS_PADRAO_EMPRESTIMO);
        livro.setDisponivel(false);
        emprestimosAtivos.add(emprestimo);
        
        System.out.println("Empréstimo realizado: '" + livro.getTitulo() + "' para " + usuarioOpt.get().getNome());
        System.out.println("Data de devolução prevista: " + emprestimo.getDataDevolucaoPrevista());
    }

    // 5 & 6. Finalizar empréstimo e calcular multa
    public void finalizarEmprestimo(String idLivro, LocalDate dataDevolucaoReal) {
        Optional<Emprestimo> emprestimoOpt = emprestimosAtivos.stream()
                .filter(e -> e.getLivro().getId().equals(idLivro))
                .findFirst();

        if (emprestimoOpt.isEmpty()) {
            System.out.println("Erro: Não há empréstimo ativo para este livro.");
            return;
        }

        Emprestimo emprestimo = emprestimoOpt.get();
        Livro livro = emprestimo.getLivro();
        
        // Cálculo da multa
        long diasAtraso = ChronoUnit.DAYS.between(emprestimo.getDataDevolucaoPrevista(), dataDevolucaoReal);
        double valorMulta = 0.0;

        if (diasAtraso > 0) {
            valorMulta = diasAtraso * VALOR_MULTA_POR_DIA;
            System.out.printf("Atenção: Devolução atrasada em %d dia(s). Multa de R$ %.2f gerada para %s.\n", 
                              diasAtraso, valorMulta, emprestimo.getUsuario().getNome());
        } else {
            System.out.println("Devolução realizada no prazo. Nenhuma multa gerada.");
        }

        // Finaliza o processo
        livro.setDisponivel(true);
        emprestimosAtivos.remove(emprestimo);
        System.out.println("Livro '" + livro.getTitulo() + "' devolvido com sucesso.");
    }

    // Métodos utilitários de busca
    private Optional<Livro> buscarLivroPorId(String id) {
        return acervo.stream().filter(l -> l.getId().equals(id)).findFirst();
    }

    private Optional<Usuario> buscarUsuarioPorCpf(String cpf) {
        return usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst();
    }
}

// --- CLASSE PRINCIPAL (TESTE DA LÓGICA) ---

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        System.out.println("--- CADASTRANDO USUÁRIOS ---");
        biblioteca.cadastrarUsuario(new Usuario("111.111.111-11", "Alice"));
        biblioteca.cadastrarUsuario(new Usuario("222.222.222-22", "Bob"));
        // Tentando cadastrar usuário duplicado
        biblioteca.cadastrarUsuario(new Usuario("111.111.111-11", "Alice Clone")); 

        System.out.println("\n--- CADASTRANDO LIVROS ---");
        biblioteca.cadastrarLivro(new Livro("ISBN-001", "Clean Code", "Robert C. Martin"));
        biblioteca.cadastrarLivro(new Livro("ISBN-002", "Arquitetura Limpa", "Robert C. Martin"));

        System.out.println("\n--- REALIZANDO EMPRÉSTIMO ---");
        biblioteca.realizarEmprestimo("ISBN-001", "111.111.111-11");
        
        // Tentando emprestar um livro que já está emprestado
        biblioteca.realizarEmprestimo("ISBN-001", "222.222.222-22");

        System.out.println("\n--- TENTANDO DELETAR LIVRO EMPRESTADO ---");
        biblioteca.deletarLivro("ISBN-001");

        System.out.println("\n--- FINALIZANDO EMPRÉSTIMO (NO PRAZO) ---");
        // Simulando devolução hoje (dentro do prazo de 7 dias)
        biblioteca.finalizarEmprestimo("ISBN-001", LocalDate.now().plusDays(2));

        System.out.println("\n--- REALIZANDO NOVO EMPRÉSTIMO E SIMULANDO ATRASO ---");
        biblioteca.realizarEmprestimo("ISBN-002", "222.222.222-22");
        // Simulando devolução 10 dias depois (3 dias de atraso)
        biblioteca.finalizarEmprestimo("ISBN-002", LocalDate.now().plusDays(10));

        System.out.println("\n--- DELETANDO LIVRO COM SUCESSO ---");
        biblioteca.deletarLivro("ISBN-002");
    }
}