import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

// ==================== CLASSE LIVRO ====================
class Livro {
    private String id;
    private String titulo;
    private String autor;
    private String isbn;
    private boolean emprestado;
    private String emprestadoPara;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    
    public Livro(String id, String titulo, String autor, String isbn) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.emprestado = false;
        this.emprestadoPara = null;
    }
    
    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public boolean isEmprestado() { return emprestado; }
    public void setEmprestado(boolean emprestado) { this.emprestado = emprestado; }
    
    public String getEmprestadoPara() { return emprestadoPara; }
    public void setEmprestadoPara(String emprestadoPara) { this.emprestadoPara = emprestadoPara; }
    
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { this.dataDevolucaoPrevista = dataDevolucaoPrevista; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String status = emprestado ? "Emprestado para: " + emprestadoPara : "Disponível";
        String infoEmprestimo = "";
        
        if (emprestado && dataEmprestimo != null && dataDevolucaoPrevista != null) {
            infoEmprestimo = String.format(" | Empréstimo: %s | Devolução prevista: %s", 
                dataEmprestimo.format(formatter), dataDevolucaoPrevista.format(formatter));
        }
        
        return String.format("ID: %s | Título: %s | Autor: %s | ISBN: %s | Status: %s%s", 
            id, titulo, autor, isbn, status, infoEmprestimo);
    }
}

// ==================== CLASSE USUARIO ====================
class Usuario {
    private String id;
    private String nome;
    private String email;
    private String telefone;
    private boolean ativo;
    private int livrosEmprestados;
    
    public Usuario(String id, String nome, String email, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.ativo = true;
        this.livrosEmprestados = 0;
    }
    
    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    
    public int getLivrosEmprestados() { return livrosEmprestados; }
    public void setLivrosEmprestados(int livrosEmprestados) { this.livrosEmprestados = livrosEmprestados; }
    
    public void incrementarLivrosEmprestados() { this.livrosEmprestados++; }
    public void decrementarLivrosEmprestados() { this.livrosEmprestados--; }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Nome: %s | Email: %s | Telefone: %s | Ativo: %s | Livros emprestados: %d", 
            id, nome, email, telefone, ativo ? "Sim" : "Não", livrosEmprestados);
    }
}

// ==================== CLASSE EMPRESTIMO ====================
class Emprestimo {
    private String id;
    private String idLivro;
    private String idUsuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private boolean finalizado;
    private double multa;
    
    static final double MULTA_POR_DIA = 2.0;
    
    public Emprestimo(String id, String idLivro, String idUsuario, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.id = id;
        this.idLivro = idLivro;
        this.idUsuario = idUsuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.finalizado = false;
        this.multa = 0.0;
    }
    
    public double calcularMulta() {
        if (finalizado && dataDevolucaoReal != null) {
            if (dataDevolucaoReal.isAfter(dataDevolucaoPrevista)) {
                long diasAtraso = ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataDevolucaoReal);
                multa = diasAtraso * MULTA_POR_DIA;
            } else {
                multa = 0.0;
            }
        }
        return multa;
    }
    
    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getIdLivro() { return idLivro; }
    public void setIdLivro(String idLivro) { this.idLivro = idLivro; }
    
    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }
    
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    
    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) { this.dataDevolucaoPrevista = dataDevolucaoPrevista; }
    
    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) { this.dataDevolucaoReal = dataDevolucaoReal; }
    
    public boolean isFinalizado() { return finalizado; }
    public void setFinalizado(boolean finalizado) { this.finalizado = finalizado; }
    
    public double getMulta() { return multa; }
    public void setMulta(double multa) { this.multa = multa; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataEmprestimoStr = dataEmprestimo != null ? dataEmprestimo.format(formatter) : "N/A";
        String dataPrevistaStr = dataDevolucaoPrevista != null ? dataDevolucaoPrevista.format(formatter) : "N/A";
        
        return String.format("Empréstimo ID: %s | Livro ID: %s | Usuário ID: %s | Data: %s | Prevista: %s | Finalizado: %s | Multa: R$ %.2f",
            id, idLivro, idUsuario, dataEmprestimoStr, dataPrevistaStr, finalizado ? "Sim" : "Não", multa);
    }
}

// ==================== CLASSE BIBLIOTECA (SISTEMA PRINCIPAL) ====================
class Biblioteca {
    private Map<String, Livro> livros;
    private Map<String, Usuario> usuarios;
    private Map<String, Emprestimo> emprestimos;
    private Scanner scanner;
    private int proximoIdLivro;
    private int proximoIdUsuario;
    private int proximoIdEmprestimo;
    
    public Biblioteca() {
        this.livros = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.emprestimos = new HashMap<>();
        this.scanner = new Scanner(System.in);
        this.proximoIdLivro = 1;
        this.proximoIdUsuario = 1;
        this.proximoIdEmprestimo = 1;
    }
    
    public void executar() {
        int opcao;
        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            
            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    deletarLivro();
                    break;
                case 3:
                    cadastrarUsuario();
                    break;
                case 4:
                    realizarEmprestimo();
                    break;
                case 5:
                    finalizarEmprestimo();
                    break;
                case 6:
                    listarLivros();
                    break;
                case 7:
                    listarUsuarios();
                    break;
                case 8:
                    listarEmprestimos();
                    break;
                case 9:
                    System.out.println("\n=== SISTEMA ENCERRADO ===");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            
        } while (opcao != 9);
    }
    
    private void mostrarMenu() {
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GERENCIAMENTO DE BIBLIOTECA      ║");
        System.out.println("╠═══════════════════════════════════════════════════╣");
        System.out.println("║  1. Cadastrar Livro                              ║");
        System.out.println("║  2. Deletar Livro                                ║");
        System.out.println("║  3. Cadastrar Usuário                            ║");
        System.out.println("║  4. Realizar Empréstimo                          ║");
        System.out.println("║  5. Finalizar Empréstimo                         ║");
        System.out.println("║  6. Listar Livros                                ║");
        System.out.println("║  7. Listar Usuários                              ║");
        System.out.println("║  8. Listar Empréstimos                           ║");
        System.out.println("║  9. Sair                                         ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
    }
    
    private void cadastrarLivro() {
        System.out.println("\n--- CADASTRO DE LIVRO ---");
        
        String id = String.valueOf(proximoIdLivro++);
        
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        
        Livro livro = new Livro(id, titulo, autor, isbn);
        livros.put(id, livro);
        
        System.out.println("✓ Livro cadastrado com sucesso!");
        System.out.println("  ID do livro: " + id);
    }
    
    private void deletarLivro() {
        System.out.println("\n--- DELETAR LIVRO ---");
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado para deletar.");
            return;
        }
        
        listarLivros();
        
        System.out.print("Informe o ID do livro para deletar: ");
        String id = scanner.nextLine();
        
        Livro livro = livros.get(id);
        if (livro == null) {
            System.out.println("✗ Livro não encontrado!");
            return;
        }
        
        if (livro.isEmprestado()) {
            System.out.println("✗ Não é possível deletar um livro emprestado!");
            System.out.println("  O livro está emprestado para: " + livro.getEmprestadoPara());
            return;
        }
        
        livros.remove(id);
        System.out.println("✓ Livro deletado com sucesso!");
    }
    
    private void cadastrarUsuario() {
        System.out.println("\n--- CADASTRO DE USUÁRIO ---");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        // Validar se usuário já existe
        for (Usuario u : usuarios.values()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("✗ Usuário com este email já cadastrado!");
                System.out.println("  ID do usuário existente: " + u.getId());
                return;
            }
        }
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        String id = String.valueOf(proximoIdUsuario++);
        Usuario usuario = new Usuario(id, nome, email, telefone);
        usuarios.put(id, usuario);
        
        System.out.println("✓ Usuário cadastrado com sucesso!");
        System.out.println("  ID do usuário: " + id);
    }
    
    private void realizarEmprestimo() {
        System.out.println("\n--- REALIZAR EMPRÉSTIMO ---");
        
        // Verificar se há usuários cadastrados
        if (usuarios.isEmpty()) {
            System.out.println("✗ Não há usuários cadastrados. Cadastre um usuário primeiro.");
            return;
        }
        
        // Verificar se há livros disponíveis
        boolean temLivroDisponivel = false;
        for (Livro livro : livros.values()) {
            if (!livro.isEmprestado()) {
                temLivroDisponivel = true;
                break;
            }
        }
        
        if (!temLivroDisponivel) {
            System.out.println("✗ Não há livros disponíveis para empréstimo.");
            return;
        }
        
        // Listar usuários
        System.out.println("\n--- USUÁRIOS CADASTRADOS ---");
        listarUsuarios();
        
        System.out.print("\nID do usuário: ");
        String idUsuario = scanner.nextLine();
        
        Usuario usuario = usuarios.get(idUsuario);
        if (usuario == null) {
            System.out.println("✗ Usuário não encontrado!");
            return;
        }
        
        if (!usuario.isAtivo()) {
            System.out.println("✗ Usuário inativo! Não pode realizar empréstimos.");
            return;
        }
        
        // Listar livros disponíveis
        System.out.println("\n--- LIVROS DISPONÍVEIS ---");
        boolean temDisponivel = false;
        for (Livro livro : livros.values()) {
            if (!livro.isEmprestado()) {
                System.out.println(livro);
                temDisponivel = true;
            }
        }
        
        if (!temDisponivel) {
            System.out.println("Nenhum livro disponível no momento.");
            return;
        }
        
        System.out.print("\nID do livro: ");
        String idLivro = scanner.nextLine();
        
        Livro livro = livros.get(idLivro);
        if (livro == null) {
            System.out.println("✗ Livro não encontrado!");
            return;
        }
        
        if (livro.isEmprestado()) {
            System.out.println("✗ Livro já está emprestado!");
            return;
        }
        
        // Data do empréstimo
        LocalDate dataEmprestimo = LocalDate.now();
        
        // Data de devolução prevista (30 dias após)
        LocalDate dataDevolucaoPrevista = dataEmprestimo.plusDays(30);
        
        String idEmprestimo = String.valueOf(proximoIdEmprestimo++);
        Emprestimo emprestimo = new Emprestimo(idEmprestimo, idLivro, idUsuario, dataEmprestimo, dataDevolucaoPrevista);
        
        // Atualizar status do livro
        livro.setEmprestado(true);
        livro.setEmprestadoPara(usuario.getNome());
        livro.setDataEmprestimo(dataEmprestimo);
        livro.setDataDevolucaoPrevista(dataDevolucaoPrevista);
        
        // Atualizar contagem de livros do usuário
        usuario.incrementarLivrosEmprestados();
        
        // Registrar empréstimo
        emprestimos.put(idEmprestimo, emprestimo);
        
        System.out.println("\n✓ EMPRÉSTIMO REALIZADO COM SUCESSO!");
        System.out.println("  ID do empréstimo: " + idEmprestimo);
        System.out.println("  Livro: " + livro.getTitulo());
        System.out.println("  Usuário: " + usuario.getNome());
        System.out.println("  Data do empréstimo: " + dataEmprestimo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("  Data de devolução prevista: " + dataDevolucaoPrevista.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }
    
    private void finalizarEmprestimo() {
        System.out.println("\n--- FINALIZAR EMPRÉSTIMO ---");
        
        // Listar empréstimos ativos
        boolean temEmprestimoAtivo = false;
        System.out.println("\n--- EMPRÉSTIMOS ATIVOS ---");
        for (Emprestimo emp : emprestimos.values()) {
            if (!emp.isFinalizado()) {
                Livro livro = livros.get(emp.getIdLivro());
                Usuario usuario = usuarios.get(emp.getIdUsuario());
                System.out.println(emp);
                if (livro != null && usuario != null) {
                    System.out.println("  └─ Livro: " + livro.getTitulo() + " | Usuário: " + usuario.getNome());
                }
                temEmprestimoAtivo = true;
            }
        }
        
        if (!temEmprestimoAtivo) {
            System.out.println("Nenhum empréstimo ativo encontrado.");
            return;
        }
        
        System.out.print("\nID do empréstimo para finalizar: ");
        String idEmprestimo = scanner.nextLine();
        
        Emprestimo emprestimo = emprestimos.get(idEmprestimo);
        if (emprestimo == null) {
            System.out.println("✗ Empréstimo não encontrado!");
            return;
        }
        
        if (emprestimo.isFinalizado()) {
            System.out.println("✗ Este empréstimo já foi finalizado!");
            return;
        }
        
        // Data de devolução real
        LocalDate dataDevolucaoReal = LocalDate.now();
        emprestimo.setDataDevolucaoReal(dataDevolucaoReal);
        emprestimo.setFinalizado(true);
        
        // Calcular multa
        double multa = emprestimo.calcularMulta();
        emprestimo.setMulta(multa);
        
        // Atualizar status do livro
        Livro livro = livros.get(emprestimo.getIdLivro());
        if (livro != null) {
            livro.setEmprestado(false);
            livro.setEmprestadoPara(null);
            livro.setDataEmprestimo(null);
            livro.setDataDevolucaoPrevista(null);
        }
        
        // Atualizar contagem de livros do usuário
        Usuario usuario = usuarios.get(emprestimo.getIdUsuario());
        if (usuario != null) {
            usuario.decrementarLivrosEmprestados();
        }
        
        System.out.println("\n✓ EMPRÉSTIMO FINALIZADO COM SUCESSO!");
        System.out.println("  Livro: " + (livro != null ? livro.getTitulo() : "N/A"));
        System.out.println("  Usuário: " + (usuario != null ? usuario.getNome() : "N/A"));
        System.out.println("  Data de devolução: " + dataDevolucaoReal.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        
        if (multa > 0) {
            long diasAtraso = ChronoUnit.DAYS.between(emprestimo.getDataDevolucaoPrevista(), dataDevolucaoReal);
            System.out.println("\n  ⚠ MULTA POR ATRASO APLICADA!");
            System.out.printf("  Dias de atraso: %d%n", diasAtraso);
            System.out.printf("  Valor da multa: R$ %.2f (R$ %.2f por dia)%n", multa, Emprestimo.MULTA_POR_DIA);
        } else {
            System.out.println("\n  ✓ Devolução dentro do prazo! Sem multa aplicada.");
        }
    }
    
    private void listarLivros() {
        System.out.println("\n--- LISTA DE LIVROS ---");
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        
        System.out.println("Total de livros: " + livros.size());
        System.out.println("----------------------------------------");
        for (Livro livro : livros.values()) {
            System.out.println(livro);
        }
    }
    
    private void listarUsuarios() {
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        
        System.out.println("Total de usuários: " + usuarios.size());
        System.out.println("----------------------------------------");
        for (Usuario usuario : usuarios.values()) {
            System.out.println(usuario);
        }
    }
    
    private void listarEmprestimos() {
        System.out.println("\n--- LISTA DE EMPRÉSTIMOS ---");
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
            return;
        }
        
        System.out.println("Total de empréstimos: " + emprestimos.size());
        System.out.println("----------------------------------------");
        for (Emprestimo emp : emprestimos.values()) {
            Livro livro = livros.get(emp.getIdLivro());
            Usuario usuario = usuarios.get(emp.getIdUsuario());
            System.out.println(emp);
            if (livro != null && usuario != null) {
                System.out.println("  ├─ Livro: " + livro.getTitulo());
                System.out.println("  └─ Usuário: " + usuario.getNome());
            }
            if (emp.isFinalizado() && emp.getDataDevolucaoReal() != null) {
                System.out.println("  └─ Data devolução real: " + emp.getDataDevolucaoReal().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            System.out.println();
        }
    }
    
    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, digite um número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpar o buffer
        return valor;
    }
}

// ==================== CLASSE PRINCIPAL ====================
public class SistemaBiblioteca {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║     BEM-VINDO AO SISTEMA DE BIBLIOTECA          ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
        
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.executar();
    }
}