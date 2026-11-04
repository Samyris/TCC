import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaBiblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimosAtivos = new ArrayList<>();
    private static final double VALOR_MULTA_DIARIA = 2.50;

    public void cadastrarLivro(String id, String titulo) {
        livros.add(new Livro(id, titulo));
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void deletarLivro(String id) {
        livros.removeIf(l -> l.getId().equals(id) && !l.isEmprestado());
    }

    public boolean cadastrarUsuario(String cpf, String nome) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(cpf)) {
                System.out.println("Erro: Usuário já cadastrado.");
                return false;
            }
        }
        usuarios.add(new Usuario(cpf, nome));
        System.out.println("Usuário cadastrado com sucesso!");
        return true;
    }

    public void realizarEmprestimo(String idLivro, String cpfUsuario) {
        Livro livro = livros.stream().filter(l -> l.getId().equals(idLivro) && !l.isEmprestado()).findFirst().orElse(null);
        Usuario usuario = usuarios.stream().filter(u -> u.getCpf().equals(cpfUsuario)).findFirst().orElse(null);

        if (livro != null && usuario != null) {
            livro.setEmprestado(true);
            emprestimosAtivos.add(new Emprestimo(livro, usuario));
            System.out.println("Empréstimo realizado para: " + usuario.getNome());
        } else {
            System.out.println("Falha no empréstimo: Livro indisponível ou Usuário não encontrado.");
        }
    }

    public void finalizarEmprestimo(String idLivro) {
        Emprestimo emp = emprestimosAtivos.stream()
                .filter(e -> e.getLivro().getId().equals(idLivro))
                .findFirst().orElse(null);

        if (emp != null) {
            LocalDate hoje = LocalDate.now();
            long diasAtraso = ChronoUnit.DAYS.between(emp.getDataDevolucaoPrevista(), hoje);
            
            if (diasAtraso > 0) {
                double multa = diasAtraso * VALOR_MULTA_DIARIA;
                System.out.printf("Devolução com atraso! Multa: R$ %.2f%n", multa);
            } else {
                System.out.println("Livro devolvido no prazo.");
            }

            emp.getLivro().setEmprestado(false);
            emprestimosAtivos.remove(emp);
        }
    }

    // Método Main para execução
    public static void main(String[] args) {
        SistemaBiblioteca biblioteca = new SistemaBiblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- SISTEMA DE BIBLIOTECA ---");
            System.out.println("1. Cadastrar Livro\n2. Cadastrar Usuário\n3. Empréstimo\n4. Devolução\n5. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("ID: "); String id = scanner.nextLine();
                    System.out.print("Título: "); String titulo = scanner.nextLine();
                    biblioteca.cadastrarLivro(id, titulo);
                    break;
                case 2:
                    System.out.print("CPF: "); String cpf = scanner.nextLine();
                    System.out.print("Nome: "); String nome = scanner.nextLine();
                    biblioteca.cadastrarUsuario(cpf, nome);
                    break;
                case 3:
                    System.out.print("ID do Livro: "); String idL = scanner.nextLine();
                    System.out.print("CPF do Usuário: "); String cpfU = scanner.nextLine();
                    biblioteca.realizarEmprestimo(idL, cpfU);
                    break;
                case 4:
                    System.out.print("ID do Livro para Devolução: "); String idD = scanner.nextLine();
                    biblioteca.finalizarEmprestimo(idD);
                    break;
            }
        } while (opcao != 5);
        scanner.close();
    }
}