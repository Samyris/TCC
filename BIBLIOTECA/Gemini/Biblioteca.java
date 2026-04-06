import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimosAtivos = new ArrayList<>();

    // Gerenciamento de Livros
    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro.getTitulo());
    }

    public void deletarLivro(String id) {
        livros.removeIf(l -> l.getId().equals(id) && l.isDisponivel());
        System.out.println("Livro removido (se estava disponível).");
    }

    // Gerenciamento de Usuários
    public boolean cadastrarUsuario(Usuario novoUsuario) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(novoUsuario.getCpf())) {
                System.out.println("Erro: Usuário com CPF " + u.getCpf() + " já existe.");
                return false;
            }
        }
        usuarios.add(novoUsuario);
        System.out.println("Usuário " + novoUsuario.getNome() + " cadastrado com sucesso.");
        return true;
    }

    // Empréstimos
    public void realizarEmprestimo(String cpf, String idLivro) {
        Optional<Usuario> usuario = usuarios.stream().filter(u -> u.getCpf().equals(cpf)).findFirst();
        Optional<Livro> livro = livros.stream().filter(l -> l.getId().equals(idLivro) && l.isDisponivel()).findFirst();

        if (usuario.isPresent() && livro.isPresent()) {
            emprestimosAtivos.add(new Emprestimo(usuario.get(), livro.get()));
            System.out.println("Empréstimo realizado com sucesso!");
        } else {
            System.out.println("Falha no empréstimo: Usuário não encontrado ou livro indisponível.");
        }
    }

    public void finalizarEmprestimo(String idLivro) {
        Emprestimo emprestimoParaFinalizar = null;
        for (Emprestimo e : emprestimosAtivos) {
            if (e.getLivro().getId().equals(idLivro)) {
                emprestimoParaFinalizar = e;
                break;
            }
        }

        if (emprestimoParaFinalizar != null) {
            double multa = emprestimoParaFinalizar.calcularMulta();
            emprestimoParaFinalizar.getLivro().setDisponivel(true);
            emprestimosAtivos.remove(emprestimoParaFinalizar);
            
            if (multa > 0) {
                System.out.printf("Livro devolvido. ATENÇÃO: Multa de R$ %.2f por atraso.\n", multa);
            } else {
                System.out.println("Livro devolvido no prazo. Sem multas.");
            }
        }
    }
}